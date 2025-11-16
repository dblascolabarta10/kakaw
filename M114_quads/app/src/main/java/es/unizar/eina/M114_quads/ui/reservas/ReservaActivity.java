package es.unizar.eina.M114_quads.ui.reservas;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import es.unizar.eina.M114_quads.database.Reserva;
import es.unizar.eina.M114_quads.R;

/**
 * Pantalla principal para la gestión de Reservas.
 * Muestra una lista de reservas y permite crearlas, editarlas y borrarlas.
 */
public class ReservaActivity extends AppCompatActivity {

    // IDs para el menú contextual
    static final int DELETE_ID = Menu.FIRST;
    static final int EDIT_ID = Menu.FIRST + 1;

    private ReservaViewModel mReservaViewModel;
    private RecyclerView mRecyclerView;
    private ReservaListAdapter mAdapter;

    // Botones de ordenación
    private Button btnSortNombre;
    private Button btnSortFecha;
    private Button btnSortPrecioAsc;
    private Button btnSortPrecioDesc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reserva);

        // --- RecyclerView ---
        mRecyclerView = findViewById(R.id.recyclerview);
        mAdapter = new ReservaListAdapter(new ReservaListAdapter.ReservaDiff());
        mRecyclerView.setAdapter(mAdapter);
        mRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // --- ViewModel ---
        mReservaViewModel = new ViewModelProvider(this).get(ReservaViewModel.class);

        // --- Botones de ordenación ---
        btnSortNombre = findViewById(R.id.btn_sort_nombre);
        btnSortFecha = findViewById(R.id.btn_sort_fecha);
        btnSortPrecioAsc = findViewById(R.id.btn_sort_precio_asc);
        btnSortPrecioDesc = findViewById(R.id.btn_sort_precio_desc);

        // Por defecto: Ordenar por fecha (más recientes primero = devolución DESC)
        sortByFecha();

        // Listeners de los botones
        btnSortNombre.setOnClickListener(v -> sortByNombre());
        btnSortFecha.setOnClickListener(v -> sortByFecha());
        btnSortPrecioAsc.setOnClickListener(v -> sortByPrecioAsc());
        btnSortPrecioDesc.setOnClickListener(v -> sortByPrecioDesc());

        // --- FAB ---
        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(view -> createReserva());

        // --- Menú contextual ---
        registerForContextMenu(mRecyclerView);
    }

    // --- MÉTODOS DE ORDENACIÓN ---

    /** Ordena por Nombre del Cliente (A-Z) */
    private void sortByNombre() {
        mReservaViewModel.getReservasSortedByNombre().observe(this, reservas -> {
            mAdapter.submitList(reservas);
        });
        highlightButton(btnSortNombre);
        Toast.makeText(this, "Ordenado por Nombre", Toast.LENGTH_SHORT).show();
    }

    /** Ordena por Fecha de Devolución (más recientes primero = DESC) */
    private void sortByFecha() {
        mReservaViewModel.getReservasSortedByDevolucion().observe(this, reservas -> {
            mAdapter.submitList(reservas);
        });
        highlightButton(btnSortFecha);
        Toast.makeText(this, "Ordenado por Fecha (Recientes primero)", Toast.LENGTH_SHORT).show();
    }

    /** Ordena por Precio Total (Ascendente: menor a mayor) */
    private void sortByPrecioAsc() {
        mReservaViewModel.getReservasSortedByPrecioAsc().observe(this, reservas -> {
            mAdapter.submitList(reservas);
        });
        highlightButton(btnSortPrecioAsc);
        Toast.makeText(this, "Ordenado por Precio (Menor a Mayor)", Toast.LENGTH_SHORT).show();
    }

    /** Ordena por Precio Total (Descendente: mayor a menor) */
    private void sortByPrecioDesc() {
        mReservaViewModel.getReservasSortedByPrecioDesc().observe(this, reservas -> {
            mAdapter.submitList(reservas);
        });
        highlightButton(btnSortPrecioDesc);
        Toast.makeText(this, "Ordenado por Precio (Mayor a Menor)", Toast.LENGTH_SHORT).show();
    }

    /** Resalta el botón activo y desactiva los demás */
    private void highlightButton(Button activeButton) {
        // Resetea todos los botones
        btnSortNombre.setBackgroundColor(getResources().getColor(android.R.color.transparent));
        btnSortFecha.setBackgroundColor(getResources().getColor(android.R.color.transparent));
        btnSortPrecioAsc.setBackgroundColor(getResources().getColor(android.R.color.transparent));
        btnSortPrecioDesc.setBackgroundColor(getResources().getColor(android.R.color.transparent));

        // Resalta el botón activo
        activeButton.setBackgroundColor(getResources().getColor(android.R.color.holo_blue_light));
    }

    // --- Menú Contextual (Pulsación larga en un item) ---

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        Reserva current = mAdapter.getCurrent();

        if (current == null) {
            return super.onContextItemSelected(item);
        }

        switch (item.getItemId()) {
            case DELETE_ID:
                Toast.makeText(
                        getApplicationContext(),
                        "Borrando reserva de " + current.getNombreCliente(),
                        Toast.LENGTH_LONG).show();
                mReservaViewModel.delete(current);
                return true;
            case EDIT_ID:
                editReserva(current);
                return true;
        }
        return super.onContextItemSelected(item);
    }

    // --- Lógica de Actividades (Crear y Editar) ---

    private void createReserva() {
        Intent intent = new Intent(this, ReservaEdit.class);
        mStartCreateReserva.launch(intent);
    }

    private void editReserva(Reserva current) {
        Intent intent = new Intent(this, ReservaEdit.class);
        intent.putExtra(ReservaEdit.RESERVA_ID, current.getIdReserva());
        intent.putExtra(ReservaEdit.RESERVA_NOMBRE_CLIENTE, current.getNombreCliente());
        intent.putExtra(ReservaEdit.RESERVA_TELF_CLIENTE, current.getTelfCliente());
        intent.putExtra(ReservaEdit.RESERVA_FECHA_RECOGIDA, current.getFechaDeRecogida());
        intent.putExtra(ReservaEdit.RESERVA_FECHA_DEVOLUCION, current.getFechaDeDevolucion());
        intent.putExtra(ReservaEdit.RESERVA_PRECIO_TOTAL, current.getPrecioTotal());
        mStartUpdateReserva.launch(intent);
    }

    ActivityResultLauncher<Intent> mStartCreateReserva = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK) {
                    Bundle extras = result.getData().getExtras();
                    if (extras != null) {
                        String nombreCliente = extras.getString(ReservaEdit.RESERVA_NOMBRE_CLIENTE);
                        int telfCliente = extras.getInt(ReservaEdit.RESERVA_TELF_CLIENTE);
                        String fechaRecogida = extras.getString(ReservaEdit.RESERVA_FECHA_RECOGIDA);
                        String fechaDevolucion = extras.getString(ReservaEdit.RESERVA_FECHA_DEVOLUCION);
                        double precioTotal = extras.getDouble(ReservaEdit.RESERVA_PRECIO_TOTAL);

                        Reserva reserva = new Reserva(nombreCliente, telfCliente, fechaRecogida, fechaDevolucion, precioTotal);
                        mReservaViewModel.insert(reserva);
                    }
                } else {
                    Toast.makeText(getApplicationContext(), "Creación cancelada", Toast.LENGTH_LONG).show();
                }
            });

    ActivityResultLauncher<Intent> mStartUpdateReserva = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK) {
                    Bundle extras = result.getData().getExtras();
                    if (extras != null) {
                        int id = extras.getInt(ReservaEdit.RESERVA_ID);
                        String nombreCliente = extras.getString(ReservaEdit.RESERVA_NOMBRE_CLIENTE);
                        int telfCliente = extras.getInt(ReservaEdit.RESERVA_TELF_CLIENTE);
                        String fechaRecogida = extras.getString(ReservaEdit.RESERVA_FECHA_RECOGIDA);
                        String fechaDevolucion = extras.getString(ReservaEdit.RESERVA_FECHA_DEVOLUCION);
                        double precioTotal = extras.getDouble(ReservaEdit.RESERVA_PRECIO_TOTAL);

                        Reserva reserva = new Reserva(nombreCliente, telfCliente, fechaRecogida, fechaDevolucion, precioTotal);
                        reserva.setIdReserva(id);
                        mReservaViewModel.update(reserva);
                    }
                } else {
                    Toast.makeText(getApplicationContext(), "Edición cancelada", Toast.LENGTH_LONG).show();
                }
            });
}