package es.unizar.eina.M114_quads.ui.quads;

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

import es.unizar.eina.M114_quads.database.Quad;
import es.unizar.eina.M114_quads.R;

/**
 * Pantalla principal para la gestión de Quads.
 * Muestra una lista de quads y permite crearlos, editarlos y borrarlos.
 */
public class QuadActivity extends AppCompatActivity {

    // IDs para el menú contextual
    static final int DELETE_ID = Menu.FIRST;
    static final int EDIT_ID = Menu.FIRST + 1;

    private QuadViewModel mQuadViewModel;
    private RecyclerView mRecyclerView;
    private QuadListAdapter mAdapter;

    // Botones de ordenación
    private Button btnSortMatricula;
    private Button btnSortTipo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quad);

        // --- RecyclerView ---
        mRecyclerView = findViewById(R.id.recyclerview);
        mAdapter = new QuadListAdapter(new QuadListAdapter.QuadDiff());
        mRecyclerView.setAdapter(mAdapter);
        mRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // --- ViewModel ---
        mQuadViewModel = new ViewModelProvider(this).get(QuadViewModel.class);

        // --- Botones de ordenación ---
        btnSortMatricula = findViewById(R.id.btn_sort_matricula);
        btnSortTipo = findViewById(R.id.btn_sort_tipo);

        // Por defecto: Ordenar por Matrícula
        sortByMatricula();

        // Listeners de los botones
        btnSortMatricula.setOnClickListener(v -> sortByMatricula());
        btnSortTipo.setOnClickListener(v -> sortByTipo());

        // --- FAB ---
        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(view -> createQuad());

        // --- Menú contextual ---
        registerForContextMenu(mRecyclerView);
    }

    // --- MÉTODOS DE ORDENACIÓN ---

    /** Ordena por Matrícula (A-Z) */
    private void sortByMatricula() {
        mQuadViewModel.getQuadsSortedByMatricula().observe(this, quads -> {
            mAdapter.submitList(quads);
        });
        highlightButton(btnSortMatricula);
        Toast.makeText(this, "Ordenado por Matrícula", Toast.LENGTH_SHORT).show();
    }

    /** Ordena por Tipo (A-Z) */
    private void sortByTipo() {
        mQuadViewModel.getQuadsSortedByTipo().observe(this, quads -> {
            mAdapter.submitList(quads);
        });
        highlightButton(btnSortTipo);
        Toast.makeText(this, "Ordenado por Tipo", Toast.LENGTH_SHORT).show();
    }

    /** Resalta el botón activo y desactiva el otro */
    private void highlightButton(Button activeButton) {
        // Resetea ambos botones
        btnSortMatricula.setBackgroundColor(getResources().getColor(android.R.color.transparent));
        btnSortTipo.setBackgroundColor(getResources().getColor(android.R.color.transparent));

        // Resalta el botón activo
        activeButton.setBackgroundColor(getResources().getColor(android.R.color.holo_blue_light));
    }

    // --- Menú de Opciones (Barra superior) ---
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        return super.onOptionsItemSelected(item);
    }

    // --- Menú Contextual (Pulsación larga en un item) ---

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        Quad current = mAdapter.getCurrent();

        if (current == null) {
            return super.onContextItemSelected(item);
        }

        switch (item.getItemId()) {
            case DELETE_ID:
                Toast.makeText(
                        getApplicationContext(),
                        "Borrando " + current.getMatriQuad(),
                        Toast.LENGTH_LONG).show();
                mQuadViewModel.delete(current);
                return true;
            case EDIT_ID:
                editQuad(current);
                return true;
        }
        return super.onContextItemSelected(item);
    }

    // --- Lógica de Actividades (Crear y Editar) ---

    /** Lanza la actividad QuadEdit para crear un nuevo quad. */
    private void createQuad() {
        Intent intent = new Intent(this, QuadEdit.class);
        mStartCreateQuad.launch(intent);
    }

    /** Lanza la actividad QuadEdit para modificar un quad existente. */
    private void editQuad(Quad current) {
        Intent intent = new Intent(this, QuadEdit.class);
        intent.putExtra(QuadEdit.QUAD_MATRICULA, current.getMatriQuad());
        intent.putExtra(QuadEdit.QUAD_TIPO, current.getTipo());
        intent.putExtra(QuadEdit.QUAD_DESCRIPCION, current.getDescripcion());
        mStartUpdateQuad.launch(intent);
    }

    /**
     * Launcher para CREAR un quad.
     * Se activa cuando QuadEdit devuelve RESULT_OK.
     */
    ActivityResultLauncher<Intent> mStartCreateQuad = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK) {
                    Bundle extras = result.getData().getExtras();
                    if (extras != null) {
                        String matricula = extras.getString(QuadEdit.QUAD_MATRICULA);
                        String tipo = extras.getString(QuadEdit.QUAD_TIPO);
                        String descripcion = extras.getString(QuadEdit.QUAD_DESCRIPCION);

                        Quad quad = new Quad(matricula, tipo, descripcion);
                        mQuadViewModel.insert(quad);
                    }
                } else {
                    Toast.makeText(getApplicationContext(), "Creación cancelada", Toast.LENGTH_LONG).show();
                }
            });

    /**
     * Launcher para ACTUALIZAR un quad.
     * Se activa cuando QuadEdit devuelve RESULT_OK.
     */
    ActivityResultLauncher<Intent> mStartUpdateQuad = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK) {
                    Bundle extras = result.getData().getExtras();
                    if (extras != null) {
                        String matricula = extras.getString(QuadEdit.QUAD_MATRICULA);
                        String tipo = extras.getString(QuadEdit.QUAD_TIPO);
                        String descripcion = extras.getString(QuadEdit.QUAD_DESCRIPCION);

                        Quad quad = new Quad(matricula, tipo, descripcion);
                        mQuadViewModel.update(quad);
                    }
                } else {
                    Toast.makeText(getApplicationContext(), "Edición cancelada", Toast.LENGTH_LONG).show();
                }
            });
}