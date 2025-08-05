package com.example.aprendejugando;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.ui.PlayerView;

public class MainActivity extends AppCompatActivity {
    ImageView btnSumarMain;
    ImageView btnRestarMain;
    public static String nombreUsuario = "IRIA";
    private ExoPlayer reproductor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        btnSumarMain = findViewById(R.id.btnSumarMain);
        btnRestarMain = findViewById(R.id.btnRestarMain);

        //-------------------------------------------------------------------//
        // ******************* ACCIONES DE LOS BOTONES **********************//
        //-------------------------------------------------------------------//
        btnSumarMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(), Sumar.class);
                startActivity(intent);
            }
        });

        btnRestarMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(), Restar.class);
                startActivity(intent);
            }
        });

        //-------------------------------------------------------------------//
        // ************************* PREGUNTA NOMBRE ************************//
        //-------------------------------------------------------------------//
      /*  if (nombreUsuario == null) {
            preguntarNombre();
        }*/
        //-------------------------------------------------------------------//
        // ************************* REPRODUCCIÓN MÚSICA ********************//
        //-------------------------------------------------------------------//
        reproductor = new ExoPlayer.Builder(this).build();
        MediaItem mediaItem = MediaItem.fromUri("android.resource://" + getPackageName() + "/raw/intro_main");
        reproductor.setMediaItem(mediaItem);
        reproductor.setRepeatMode(ExoPlayer.REPEAT_MODE_ONE); // repite la pista en bucle

        reproductor.prepare();
        reproductor.setVolume(0.1f);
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

    //-------------------------------------------------------------------//
    // *********************** MÉTODOS AUXILIARES ***********************//
    //-------------------------------------------------------------------//


    /**
     * Método que cuando abre la app se le pide el nombre
     * Si vuelve al menú inicial ya no se le pregunta
     * No guardo el nmbre para la siguiente vez que se abra porque igual lo usan varios niños.
     */
    private void preguntarNombre() {
        // Similar al ejemplo anterior, puedes crear un diálogo para preguntar el nombre
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Bienvenido");
        builder.setMessage("Por favor, ingresa tu nombre:");

        final EditText input = new EditText(this);
        builder.setView(input);

        builder.setPositiveButton("OK", (dialog, which) -> {
            nombreUsuario = input.getText().toString().toUpperCase();
        });

        builder.setCancelable(false);
        builder.show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Pausamos la música cuando la actividad se va a segundo plano
        reproductor.pause();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Liberamos los recursos del reproductor cuando la actividad se destruye
        reproductor.release();
    }
}