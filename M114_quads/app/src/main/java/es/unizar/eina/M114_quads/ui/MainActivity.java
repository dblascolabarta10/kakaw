package es.unizar.eina.M114_quads.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import es.unizar.eina.M114_quads.R;
import es.unizar.eina.M114_quads.ui.quads.QuadActivity;
import es.unizar.eina.M114_quads.ui.reservas.ReservaActivity;

public class MainActivity extends AppCompatActivity {
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        setupButtons();
    }
    
    private void setupButtons() {
        Button btnQuads = findViewById(R.id.btn_quads);
        Button btnReservas = findViewById(R.id.btn_reservas);
        
        btnQuads.setOnClickListener(v -> openQuadsActivity());
        btnReservas.setOnClickListener(v -> openReservasActivity());
    }
    
    private void openQuadsActivity() {
        Intent intent = new Intent(this, QuadActivity.class);
        startActivity(intent);
    }
    
    private void openReservasActivity() {
        Intent intent = new Intent(this, ReservaActivity.class);
        startActivity(intent);
    }
}