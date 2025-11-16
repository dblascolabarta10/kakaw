package es.unizar.eina.M114_quads.ui.quads;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import es.unizar.eina.M114_quads.R;

/** Pantalla utilizada para la creación o edición de un Quad */
public class QuadEdit extends AppCompatActivity {

    // Constantes para pasar datos en el Intent
    public static final String QUAD_MATRICULA = "matricula";
    public static final String QUAD_TIPO = "tipo";
    public static final String QUAD_DESCRIPCION = "descripcion";

    private EditText mMatriculaText;
    private EditText mTipoText;
    private EditText mDescripcionText;

    private Button mSaveButton;

    // Guarda la matrícula original en modo edición
    private String mOriginalMatricula;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Asegúrate de que este es el nombre de tu layout XML
        setContentView(R.layout.activity_quad_edit);

        // Asigna las vistas (asegúrate de que los IDs coincidan en tu XML)
        mMatriculaText = findViewById(R.id.edit_matricula);
        mTipoText = findViewById(R.id.edit_tipo);
        mDescripcionText = findViewById(R.id.edit_descripcion);

        mSaveButton = findViewById(R.id.button_save);
        mSaveButton.setOnClickListener(view -> {
            Intent replyIntent = new Intent();
            // La matrícula es obligatoria
            if (TextUtils.isEmpty(mMatriculaText.getText())) {
                setResult(RESULT_CANCELED, replyIntent);
                Toast.makeText(getApplicationContext(), R.string.empty_not_saved, Toast.LENGTH_LONG).show();
            } else {
                // Devuelve los datos nuevos
                replyIntent.putExtra(QUAD_MATRICULA, mMatriculaText.getText().toString());
                replyIntent.putExtra(QUAD_TIPO, mTipoText.getText().toString());
                replyIntent.putExtra(QUAD_DESCRIPCION, mDescripcionText.getText().toString());

                setResult(RESULT_OK, replyIntent);
            }
            finish();
        });

        populateFields();
    }

    /**
     * Rellena los campos con los datos del Intent (si estamos editando)
     */
    private void populateFields () {
        Bundle extras = getIntent().getExtras();

        // Si 'extras' no es null, estamos editando
        if (extras != null && extras.containsKey(QUAD_MATRICULA)) {
            mOriginalMatricula = extras.getString(QUAD_MATRICULA);
            mMatriculaText.setText(mOriginalMatricula);
            mTipoText.setText(extras.getString(QUAD_TIPO));
            mDescripcionText.setText(extras.getString(QUAD_DESCRIPCION));

            // IMPORTANTE: No permitas editar la Clave Primaria (Matrícula)
            mMatriculaText.setEnabled(false);
            setTitle("Editar Quad");
        } else {
            setTitle("Crear Quad");
        }
    }
}