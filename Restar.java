package com.example.aprendejugando;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aprendejugando.paquete_resta.RestarDificil;
import com.example.aprendejugando.paquete_resta.RestarFacil;
import com.example.aprendejugando.paquete_resta.RestarMedio;
import com.example.aprendejugando.paquete_suma.SumarDificil;
import com.example.aprendejugando.paquete_suma.SumarFacil;

public class Restar extends AppCompatActivity {

    ImageView btnRestarFacil;
    ImageView btnRestarMedio;
    ImageView btnRestarDificil;
    ImageView btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_restar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnRestarFacil=findViewById(R.id.btnRestarFacil);
        btnRestarMedio=findViewById(R.id.btnRestarMedio);
        btnRestarDificil=findViewById(R.id.btnRestarDificil);
        btnVolver=findViewById(R.id.btnVolverRestar);

        //---------------------------- ACCIÓN DE LOS BOTONES ----------------------------//

        btnRestarFacil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(), RestarFacil.class);
                startActivity(intent);
            }
        });

        btnRestarMedio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(), RestarMedio.class);
                startActivity(intent);
            }
        });

        btnRestarDificil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(), RestarDificil.class);
                startActivity(intent);
            }
        });

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(), MainActivity.class);
                startActivity(intent);
            }
        });

        //---------------------------- FIN ACCIÓN DE LOS BOTONES ----------------------------//

    }
}