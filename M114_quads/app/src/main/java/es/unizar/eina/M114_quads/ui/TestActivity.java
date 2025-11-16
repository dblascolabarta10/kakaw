package es.unizar.eina.M114_quads.ui; // Asegúrate de que este sea el paquete correcto

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import es.unizar.eina.M114_quads.R;
import es.unizar.eina.M114_quads.database.TiendaQuadsRepository;
import es.unizar.eina.M114_quads.database.Quad;
import es.unizar.eina.M114_quads.database.Reserva;

public class TestActivity extends AppCompatActivity {

    // Declaración del repositorio para los test
    TiendaQuadsRepository mTiendaQuadsRepository;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // !! IMPORTANTE: Necesitas un layout 'activity_test.xml' con estos botones !!
        setContentView(R.layout.activity_test);

        mTiendaQuadsRepository = new TiendaQuadsRepository(getApplication());

        // Botón Caja Negra
        Button btnCajaNegra = findViewById(R.id.btnCajaNegra);
        btnCajaNegra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "Realizando test de Caja Negra...", Toast.LENGTH_SHORT).show();
                if(testCajaNegra()){
                    Toast.makeText(getApplicationContext(), "Test Caja Negra: CORRECTO", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getApplicationContext(), "Test Caja Negra: INCORRECTO (Revisar Logcat)", Toast.LENGTH_LONG).show();
                }
            }
        });

        // Botón Volumen
        Button btnVolumen = findViewById(R.id.btnVolumen);
        btnVolumen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "Realizando test de Volumen...", Toast.LENGTH_SHORT).show();
                if(testVolumen()){
                    Toast.makeText(getApplicationContext(), "Test Volumen: CORRECTO", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getApplicationContext(), "Test Volumen: INCORRECTO (Revisar Logcat)", Toast.LENGTH_LONG).show();
                }
            }
        });

        // Botón Sobrecarga
        Button btnTestSobrecarga = findViewById(R.id.btnTestSobrecarga);
        btnTestSobrecarga.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "Realizando test de Sobrecarga...", Toast.LENGTH_SHORT).show();
                if(testSobrecarga()){
                    Toast.makeText(getApplicationContext(), "Test Sobrecarga: CORRECTO", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getApplicationContext(), "Test Sobrecarga: INCORRECTO (Revisar Logcat)", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    /**
     * Prueba los constructores con valores nulos donde se espera @NonNull.
     */
    boolean testCajaNegra(){

        // --- Testeo de la entidad Quad ---
        try{
            new Quad(null, "monoplaza", "descripción");
            Log.e("TestCajaNegra", "Fallo: Quad(null,...) no lanzó excepción");
            return false;
        } catch(Exception e){} // OK
        try{
            new Quad("MATRICULA", null, "descripción");
            Log.e("TestCajaNegra", "Fallo: Quad(...,null,...) no lanzó excepción");
            return false;
        } catch(Exception e){} // OK
        try{
            new Quad("MATRICULA", "monoplaza", null);
            Log.e("TestCajaNegra", "Fallo: Quad(...,...,null) no lanzó excepción");
            return false;
        } catch(Exception e){} // <- CORREGIDO

        // --- Testeo de la entidad Reserva ---
        try{
            new Reserva(null, 976123456, "2025-10-20", "2025-10-25", 150.0);
            Log.e("TestCajaNegra", "Fallo: Reserva(null,...) no lanzó excepción");
            return false;
        } catch(Exception e){} // OK
        try{
            new Reserva("Cliente", 976123456, null, "2025-10-25", 150.0);
            Log.e("TestCajaNegra", "Fallo: Reserva(...,null,...) no lanzó excepción");
            return false;
        } catch(Exception e){} // <- CORREGIDO
        try{
            new Reserva("Cliente", 976123456, "2025-10-20", null, 150.0);
            Log.e("TestCajaNegra", "Fallo: Reserva(...,...,null,...) no lanzó excepción");
            return false;
        } catch(Exception e){} // <- CORREGIDO

        // Si todas las pruebas de @NonNull fallaron como se esperaba, el test es correcto
        return true;
    }
    /** Función que realiza los test de volumen (inserción masiva) */
    boolean testVolumen(){
        try {
            // Inserta 100 quads
            for(Integer i = 0; i<100; i++){
                Quad quad = new Quad("VOL"+i, "monoplaza", "Test de volumen " + i);
                mTiendaQuadsRepository.insert(quad);
            }

            // Inserta 1000 reservas
            for (Integer i = 0; i < 1000; i++){
                Reserva reserva = new Reserva("Cliente" + i, 600000000 + i, "2026-01-05", "2026-01-10", 100.0 + i);
                mTiendaQuadsRepository.insert(reserva);
            }
        } catch (Exception e) {
            Log.e("TestVolumen", "Error durante la inserción masiva: " + e.getMessage());
            return false;
        }
        return true;
    }

    /** Función que realiza los test de sobrecarga (strings muy largos) */
    boolean testSobrecarga(){
        String Descripcion = "a";
        try {
            // Insertamos y borramos 100 veces, aumentando el tamaño de la descripción
            for(Integer i = 0; i<100; i++) {
                Descripcion = Descripcion + "a".repeat(100); // Añade 100 'a's
                Quad quad = new Quad("SOBRECARGA" + i, "biplaza", Descripcion);
                mTiendaQuadsRepository.insert(quad);
                mTiendaQuadsRepository.delete(quad);
            }
        } catch (Exception e){
            Log.e("TestSobrecarga", "Error en insert/delete con descripción larga: " + e.getMessage());
            return false;
        }
        return true;
    }
}