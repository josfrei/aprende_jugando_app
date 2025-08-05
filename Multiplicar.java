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

import com.example.aprendejugando.paquete_multiplicacion.MultiplicarDificil;
import com.example.aprendejugando.paquete_multiplicacion.MultiplicarFacil;
import com.example.aprendejugando.paquete_multiplicacion.MultiplicarMedio;
import com.example.aprendejugando.paquete_resta.RestarDificil;
import com.example.aprendejugando.paquete_resta.RestarFacil;
import com.example.aprendejugando.paquete_resta.RestarMedio;
import com.example.aprendejugando.paquete_suma.SumarDificil;
import com.example.aprendejugando.paquete_suma.SumarFacil;

public class Multiplicar extends AppCompatActivity {

    Button btnMultiplcarFacil;
    Button btnMultiplcarMedio;
    Button btnMultiplcarDificil;
    ImageView btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_multiplicar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnMultiplcarFacil=findViewById(R.id.btnMultiplicarFacil);
        btnMultiplcarMedio=findViewById(R.id.btnMultiplicarMedio);
        btnMultiplcarDificil=findViewById(R.id.btnMultiplicarDificil);
        btnVolver=findViewById(R.id.btnVolverMain);

        //---------------------------- ACCIÓN DE LOS BOTONES ----------------------------//

        btnMultiplcarFacil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(), MultiplicarFacil.class);
                startActivity(intent);
            }
        });

        btnMultiplcarMedio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(), MultiplicarMedio.class);
                startActivity(intent);
            }
        });

        btnMultiplcarDificil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(), MultiplicarDificil.class);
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