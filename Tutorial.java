package com.example.aprendejugando;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.VideoView;

import androidx.core.view.WindowInsetsCompat;


public class Tutorial extends AppCompatActivity {

    private VideoView videoView;
    private Button playButton;
    private ImageView btnVolver;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tutorial);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        videoView = findViewById(R.id.videoTutorial);
        playButton = findViewById(R.id.btnPlay);
        btnVolver = findViewById(R.id.btnVolverMain);

        // Ruta del video (puede ser local o remoto)
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.ap_su_tutotial);
        videoView.setVideoURI(videoUri);

        playButton.setOnClickListener(v -> {
            accionBotonReproducir();
        });

        // Acción botón volver
        btnVolver.setOnClickListener(view -> {
            accionBotonVolver();
        });
    }

    /**
     * Método para la acción del reproducir
     * Activa el vídeo  y desaparece.
     */
    private void accionBotonReproducir() {
        videoView.start();
        // Hago el botón invisible
        playButton.setVisibility(View.GONE);
    }

    /**
     * Método para la acción del botón volver.
     * Vuelve a la pantalla de menú.
     */
    private void accionBotonVolver() {
        Intent intent = new Intent(getBaseContext(), Sumar.class);
        startActivity(intent);
    }
}