package com.example.aprendejugando;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aprendejugando.paquete_resta.RestarFacil;
import com.example.aprendejugando.paquete_suma.SumarDificil;
import com.example.aprendejugando.paquete_suma.SumarFacil;
import com.example.aprendejugando.paquete_suma.SumarMedio;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;

public class Sumar extends AppCompatActivity {
    ImageView btnSumarFacil;
    ImageView btnSumarMedio;
    ImageView btnSumarDificil;
    ImageView btnTutotial;
    ImageView btnVolverSumar;
    private ExoPlayer reproductor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sumar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnSumarFacil = findViewById(R.id.btnSumarFacil);
        btnSumarMedio = findViewById(R.id.btnSumarMedio);
        btnSumarDificil = findViewById(R.id.btnSumarDificil);
        btnTutotial = findViewById(R.id.btnTutorial);
        btnVolverSumar = findViewById(R.id.btnVolverSumar);


        //---------------------------- ACCIÓN DE LOS BOTONES ----------------------------//

        btnSumarFacil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(), SumarFacil.class);
                startActivity(intent);
            }
        });

        btnSumarMedio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(), SumarMedio.class);
                startActivity(intent);
            }
        });

        btnSumarDificil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(), SumarDificil.class);
                startActivity(intent);
            }
        });

        btnTutotial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(), Tutorial.class);
                startActivity(intent);
            }
        });

        btnVolverSumar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(), MainActivity.class);
                startActivity(intent);
            }
        });

        //-------------------------------------------------------------------//
        // ************************* REPRODUCCIÓN MÚSICA ********************//
        //-------------------------------------------------------------------//
        reproductor = new ExoPlayer.Builder(this).build();
        MediaItem mediaItem = MediaItem.fromUri("android.resource://" + getPackageName() + "/raw/intro");
        reproductor.setMediaItem(mediaItem);
        reproductor.setRepeatMode(ExoPlayer.REPEAT_MODE_ONE); //repite la pista en bucle

        reproductor.prepare();
        reproductor.setVolume(0.2f);
        reproductor.play();

        //-------------------------------------------------------------------//
        // ************************* BOTÓN ATRÁS ********************//
        //-------------------------------------------------------------------//
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Dejamos vacío para que no funcione el botón de volver atrás del móvil
                // y se tenga que volver pulsando la tecla desarrollada en la aplicación
            }
        });


    }


    /**
     * Pausamos la música cuando la actividad se va a segundo plano
     */
    @Override
    protected void onPause() {
        super.onPause();
        reproductor.pause();
    }

    /**
     * Liberamos los recursos del reproductor cuando la actividad se destruye
     */
    @Override
    protected void onDestroy() {
        super.onDestroy();
        reproductor.release();
    }
}