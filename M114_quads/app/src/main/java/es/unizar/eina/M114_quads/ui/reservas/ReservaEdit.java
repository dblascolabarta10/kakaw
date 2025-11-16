package es.unizar.eina.M114_quads.ui.reservas;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import es.unizar.eina.M114_quads.R;

/** Pantalla utilizada para la creación o edición de una Reserva */
public class ReservaEdit extends AppCompatActivity {

    // Constantes para pasar datos en el Intent
    public static final String RESERVA_ID = "idReserva";
    public static final String RESERVA_NOMBRE_CLIENTE = "nombreCliente";
    public static final String RESERVA_TELF_CLIENTE = "telfCliente";
    public static final String RESERVA_FECHA_RECOGIDA = "fechaDeRecogida";
    public static final String RESERVA_FECHA_DEVOLUCION = "fechaDeDevolucion";
    public static final String RESERVA_PRECIO_TOTAL = "precioTotal";

    private EditText mNombreClienteText;
    private EditText mTelfClienteText;
    private EditText mFechaRecogidaText;
    private EditText mFechaDevolucionText;
    private EditText mPrecioTotalText;

    private Button mSaveButton;

    // Guarda el ID original en modo edición (-1 si es nueva)
    private int mOriginalId = -1;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reserva_edit);

        // Asigna las vistas
        mNombreClienteText = findViewById(R.id.edit_nombre_cliente);
        mTelfClienteText = findViewById(R.id.edit_telf_cliente);
        mFechaRecogidaText = findViewById(R.id.edit_fecha_recogida);
        mFechaDevolucionText = findViewById(R.id.edit_fecha_devolucion);
        mPrecioTotalText = findViewById(R.id.edit_precio_total);

        mSaveButton = findViewById(R.id.button_save);
        mSaveButton.setOnClickListener(view -> {
            Intent replyIntent = new Intent();

            // --- VALIDACIONES ---

            // 1. Validar Teléfono (OBLIGATORIO, 9 dígitos)
            if (!validarTelefono()) {
                setResult(RESULT_CANCELED, replyIntent);
                return; // No continuar si falla
            }

            // 2. Validar Fechas (Formato, Recogida < Devolución, Recogida >= Hoy)
            if (!validarFechas()) {
                setResult(RESULT_CANCELED, replyIntent);
                return;
            }

            // 3. Validar Precio (> 0)
            if (!validarPrecio()) {
                setResult(RESULT_CANCELED, replyIntent);
                return;
            }

            // --- SI TODAS LAS VALIDACIONES PASAN, GUARDAR ---

            if (mOriginalId != -1) {
                replyIntent.putExtra(RESERVA_ID, mOriginalId);
            }

            // Nombre del cliente (sin validación especial)
            String nombreCliente = mNombreClienteText.getText().toString().trim();
            if (nombreCliente.isEmpty()) {
                nombreCliente = "Sin nombre"; // Valor por defecto
            }
            replyIntent.putExtra(RESERVA_NOMBRE_CLIENTE, nombreCliente);

            // Teléfono (ya validado)
            int telefono = Integer.parseInt(mTelfClienteText.getText().toString());
            replyIntent.putExtra(RESERVA_TELF_CLIENTE, telefono);

            // Fechas (ya validadas)
            replyIntent.putExtra(RESERVA_FECHA_RECOGIDA, mFechaRecogidaText.getText().toString());
            replyIntent.putExtra(RESERVA_FECHA_DEVOLUCION, mFechaDevolucionText.getText().toString());

            // Precio (ya validado)
            double precio = Double.parseDouble(mPrecioTotalText.getText().toString());
            replyIntent.putExtra(RESERVA_PRECIO_TOTAL, precio);

            setResult(RESULT_OK, replyIntent);
            finish();
        });

        populateFields();
    }

    // --- MÉTODOS DE VALIDACIÓN ---

    /**
     * Valida que el teléfono sea obligatorio y tenga exactamente 9 dígitos.
     */
    private boolean validarTelefono() {
        String telf = mTelfClienteText.getText().toString().trim();

        if (telf.isEmpty()) {
            mostrarError("El teléfono es obligatorio");
            return false;
        }

        if (telf.length() != 9) {
            mostrarError("El teléfono debe tener exactamente 9 dígitos");
            return false;
        }

        if (!telf.matches("\\d{9}")) {
            mostrarError("El teléfono solo puede contener números");
            return false;
        }

        return true;
    }

    /**
     * Valida:
     * - Formato YYYY-MM-DD
     * - Fecha de recogida >= hoy
     * - Fecha de devolución > fecha de recogida
     */
    private boolean validarFechas() {
        String fechaRecogidaStr = mFechaRecogidaText.getText().toString().trim();
        String fechaDevolucionStr = mFechaDevolucionText.getText().toString().trim();

        // 1. Validar formato YYYY-MM-DD con regex
        if (!fechaRecogidaStr.matches("\\d{4}/\\d{2}/\\d{2}")) {
            mostrarError("Formato de fecha de recogida incorrecto. Use YYYY/MM/DD");
            return false;
        }

        if (!fechaDevolucionStr.matches("\\d{4}/\\d{2}/\\d{2}")) {
            mostrarError("Formato de fecha de devolución incorrecto. Use YYYY/MM/DD");
            return false;
        }

        // 2. Parsear fechas y validar que sean válidas
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd", Locale.getDefault());
        sdf.setLenient(false); // No permite fechas inválidas como 2024-02-30

        try {
            Date fechaRecogida = sdf.parse(fechaRecogidaStr);
            Date fechaDevolucion = sdf.parse(fechaDevolucionStr);

            // Obtener fecha de hoy (sin hora, solo fecha)
            SimpleDateFormat sdfDia = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            Date hoy = sdfDia.parse(sdfDia.format(new Date()));

            // 3. Validar que fecha de recogida no sea anterior a hoy
            if (fechaRecogida.before(hoy)) {
                mostrarError("La fecha de recogida no puede ser anterior a hoy");
                return false;
            }

            // 4. Validar que fecha de devolución sea posterior a fecha de recogida
            if (!fechaDevolucion.after(fechaRecogida)) {
                mostrarError("La fecha de devolución debe ser posterior a la de recogida");
                return false;
            }

        } catch (ParseException e) {
            mostrarError("Fecha inválida. Verifique el formato YYYY-MM-DD");
            return false;
        }

        return true;
    }

    /**
     * Valida que el precio sea mayor que 0.
     */
    private boolean validarPrecio() {
        String precioStr = mPrecioTotalText.getText().toString().trim();

        if (precioStr.isEmpty()) {
            mostrarError("El precio es obligatorio");
            return false;
        }

        try {
            double precio = Double.parseDouble(precioStr);

            if (precio <= 0) {
                mostrarError("El precio debe ser mayor que 0");
                return false;
            }

        } catch (NumberFormatException e) {
            mostrarError("Precio inválido");
            return false;
        }

        return true;
    }

    /**
     * Muestra un mensaje de error al usuario.
     */
    private void mostrarError(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
    }

    /**
     * Rellena los campos con los datos del Intent (si estamos editando)
     */
    private void populateFields() {
        Bundle extras = getIntent().getExtras();

        if (extras != null && extras.containsKey(RESERVA_ID)) {
            // Modo EDICIÓN
            mOriginalId = extras.getInt(RESERVA_ID);
            mNombreClienteText.setText(extras.getString(RESERVA_NOMBRE_CLIENTE));
            mTelfClienteText.setText(String.valueOf(extras.getInt(RESERVA_TELF_CLIENTE)));
            mFechaRecogidaText.setText(extras.getString(RESERVA_FECHA_RECOGIDA));
            mFechaDevolucionText.setText(extras.getString(RESERVA_FECHA_DEVOLUCION));
            mPrecioTotalText.setText(String.valueOf(extras.getDouble(RESERVA_PRECIO_TOTAL)));

            setTitle("Editar Reserva");
        } else {
            // Modo CREACIÓN
            setTitle("Crear Reserva");
        }
    }
}