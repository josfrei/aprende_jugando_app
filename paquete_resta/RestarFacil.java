package com.example.aprendejugando.paquete_resta;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aprendejugando.GeneradorNumeros;
import com.example.aprendejugando.MainActivity;
import com.example.aprendejugando.R;
import com.example.aprendejugando.Sumar;
import com.example.aprendejugando.paquete_operaciones.OperacionResta;
import com.example.aprendejugando.paquete_operaciones.OperacionSuma;

public class RestarFacil extends AppCompatActivity {
    String nombUsu = MainActivity.nombreUsuario;

    TextView txtAyuda;
    TextView txtNumSup;
    TextView txtNumInf;
    TextView txtResultado1;
    TextView txtResultado2;
    ImageView imgMano1;
    ImageView imgMano2;
    Button btnAceptar;
    ImageView btnBorrar;
    ImageView btnVolver;
    TextView textViewActivo;
    TextView txtMensaje;
    private int numeroSuperior;
    private int numeroInferior;
    private int resultadoResta;
    private PopupWindow popupWindow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_restar_facil);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //-----------------------------------------------------------------------------------------//
        //*******************************   CREACIÓN ELEMENTOS ************************************//
        //-----------------------------------------------------------------------------------------//

        txtAyuda = findViewById(R.id.txtAyuda1);
        txtNumSup = findViewById(R.id.txtNumSup1);
        txtNumInf = findViewById(R.id.txtNumInf1);
        txtResultado1 = findViewById(R.id.txtResultado1);
        txtResultado2 = findViewById(R.id.txtResultado2);
        txtMensaje = findViewById(R.id.txtMensaje);
        imgMano1 = findViewById(R.id.imgMano1);
        imgMano2 = findViewById(R.id.imgMano2);
        btnAceptar = findViewById(R.id.btnInsertarFacil);
        btnBorrar = findViewById(R.id.btnBorrarFacil);
        btnVolver = findViewById(R.id.btnVolverMain);

        int[] buttonIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};

        for (int id : buttonIds) {
            Button button = findViewById(id);
            button.setOnClickListener(this::pulsarBotonNumero);
        }

        empezarOperacion();

        txtResultado1.setText("");
        txtResultado2.setText("");

        // Definimos como editable inicial el txtResultado
        textViewActivo = txtResultado1;
        //Cambiamos el txtActivo según pulsemos en el txt que queremos
        txtAyuda.setOnClickListener(v -> cambiarFondoTextView(txtAyuda));
        txtResultado1.setOnClickListener(v -> cambiarFondoTextView(txtResultado1));
        txtResultado2.setOnClickListener(v -> cambiarFondoTextView(txtResultado2));


        //------------------ ACCIÓN DE LOS BOTONES ------------------//

        btnAceptar.setOnClickListener(v -> {
            // Obtener el texto del resultado introducido y el real
            String resultadoIntroducido = txtResultado2.getText().toString() + txtResultado1.getText().toString();
            comprobarResultado(resultadoResta, resultadoIntroducido);
        });

        btnBorrar.setOnClickListener(view -> {
            limpiarTxtBtn();
        });

        btnVolver.setOnClickListener(view -> {
            Intent intent = new Intent(getBaseContext(), Sumar.class);
            startActivity(intent);
        });

        //------------------ FIN ACCIÓN DE LOS BOTONES ------------------//

    }
    //*******************************   FIN CREACIÓN ELEMENTOS ************************************//

    //-----------------------------------------------------------------------------------------//
    //*******************************    INSERCCION ELEMENTOS ********************************//
    //-----------------------------------------------------------------------------------------//

    /**
     * Método para poner las imágenes de las manos.
     */
    private void ponerManos(int numero, ImageView imgMano) {

        int imageResId;

        switch (numero) {
            case 0:
                imageResId = R.drawable.cero;
                break;
            case 1:
                imageResId = R.drawable.uno;
                break;
            case 2:
                imageResId = R.drawable.dos;
                break;
            case 3:
                imageResId = R.drawable.tres;
                break;
            case 4:
                imageResId = R.drawable.cuatro;
                break;
            case 5:
                imageResId = R.drawable.cinco;
                break;
            case 6:
                imageResId = R.drawable.seis;
                break;
            case 7:
                imageResId = R.drawable.siete;
                break;
            case 8:
                imageResId = R.drawable.ocho;
                break;
            default:
                imageResId = R.drawable.nueve;
                break;
        }

        imgMano.setImageResource(imageResId);
    }

    /**
     * Método para obtener el valor numérico del botón que pulsamos limitando solo a un número.
     *
     * @param view
     */
    private void pulsarBotonNumero(View view) {
        Button button = (Button) view;
        String textoBoton = button.getText().toString();
        textViewActivo.setText("");
        if (textViewActivo != null) {
            String textoActual = textViewActivo.getText().toString();
            if (textoActual.length() < 1) {
                textViewActivo.setText(textoBoton);
            }
        }
    }
    //*******************************   FIN INSERCCION ELEMENTOS ************************************//

    //-----------------------------------------------------------------------------------------//
    //**************************************   OPERACIONES ************************************//
    //-----------------------------------------------------------------------------------------//

    /**
     * Método para comprobar si el resultado es correcto o no y actuar en consecuencia.
     *
     * @param resultadoReal
     * @param resultadoIntroducido
     */
    private void comprobarResultado(int resultadoReal, String resultadoIntroducido) {
        try {
            // Descomponemos el resultado real en dos partes para indicarle cuál es el número que está mal
            int numA = (int) resultadoReal % 10; // Unidades
            int numB = (int) resultadoReal / 10; // Decenas

            // Obtenemos los números introducidos para comparar
            int resultadoA = Integer.parseInt(resultadoIntroducido) % 10;// Unidades
            int resultadoB = Integer.parseInt(resultadoIntroducido) / 10;// Decenas

            System.out.println("Resultado real: " + resultadoReal);
            System.out.println("NumA: " + numA);
            System.out.println("NumB: " + numB);
            System.out.println("--------------");
            System.out.println("Resultado introducido: " + resultadoIntroducido);
            System.out.println("resultado intr A: " + resultadoA);
            System.out.println("resultado intr B: " + resultadoB);
//               System.out.println("Intenta de nuevo");

            if (numA == resultadoA && numB == resultadoB) {
                //               System.out.println("Bien");
                mostrarPopupIvEstado(true);
            } else {
                if (numA != resultadoA) {
                    txtResultado1.setBackgroundColor(ContextCompat.getColor(this, R.color.color_rojo));
                }
                if (numB != resultadoB && numB != 0) {
                    txtResultado2.setBackgroundColor(ContextCompat.getColor(this, R.color.color_rojo));
                }
                mostrarPopupIvEstado(false);
                txtMensaje.setText("REVISA DE NUEVO " + nombUsu);
            }
        } catch (NumberFormatException e) {
            // Si no es un número válido (por ejemplo, si el usuario no ha ingresado nada)
            System.out.println("Ingresa un número válido");
            txtMensaje.setText("PULSA UN NÚMERO " + nombUsu);

        }
    }
    //*******************************   FIN OPERACIONES ************************************//


    //-----------------------------------------------------------------------------------------//
    //**********************************   FORMATO COLORES ************************************//
    //-----------------------------------------------------------------------------------------//

    /**
     * Cambio fondo del txt seleccionado.
     *
     * @param txtSeleccionado
     */
    private void cambiarFondoTextView(TextView txtSeleccionado) {
        resetearColor();
        txtSeleccionado.setBackgroundResource(R.drawable.borde_fondo_num_introd);
        textViewActivo = txtSeleccionado;
    }

    /**
     * Método para volver al color original de los textfields al seleccionar otro.
     */
    private void resetearColor() {
        txtAyuda.setBackgroundResource(R.drawable.borde_fondo_txt_ayuda);
        txtResultado1.setBackgroundResource(R.drawable.borde_fondo_num_intr_gris);
        txtResultado2.setBackgroundResource(R.drawable.borde_fondo_num_intr_gris);

    }
    //*******************************  FIN FORMATO COLORES ************************************//

    //-----------------------------------------------------------------------------------------//
    //*********************************  VENTANA EMERGENTE ************************************//
    //-----------------------------------------------------------------------------------------//

    /**
     * Método para mostrar el popup que indica si acertó o falló.
     * Le pasamos true o false dependiendo de si acertó o no para poner una imagen u otra.
     * También para iniciar una nueva resta o bien indicarle en dónde se equivocó.
     *
     * @param mostrarImagenCorrecta
     */
    private void mostrarPopupIvEstado(boolean mostrarImagenCorrecta) {
        View popupView = getLayoutInflater().inflate(R.layout.popup_iv_estado, null);

        popupWindow = new PopupWindow(popupView,
                WindowManager.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.MATCH_PARENT);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);

        ImageView ivEstadoPopup = popupView.findViewById(R.id.ivEstadoPopup);
        Button btnCerrarPopup = popupView.findViewById(R.id.btnCerrarPopup);
        TextView txtMensajeFlotante = popupView.findViewById(R.id.txtMensajeFlotante);
        TextView txtMensajeFlotanteNombre = popupView.findViewById(R.id.txtMensajeFlotNombre);
        if (mostrarImagenCorrecta) {
            ivEstadoPopup.setImageResource(R.drawable.resultado_bien_bocadillo); // Imagen cuando es correcto
            txtMensajeFlotanteNombre.setText(nombUsu);
            txtMensajeFlotante.setText(numeroSuperior + " - " + numeroInferior + " = " + resultadoResta);
            reseteo();
        } else {
            ivEstadoPopup.setImageResource(R.drawable.resultado_mal_bocadillo); // Imagen cuando es incorrecto
        }
        btnCerrarPopup.setOnClickListener(v -> popupWindow.dismiss());

        popupWindow.showAtLocation(findViewById(R.id.main), Gravity.CENTER, 0, 0);
    }
    //*******************************  FIN VENTANA EMERGENTE ************************************//

    //-----------------------------------------------------------------------------------------//
    //***************************************  LIMPIEZA ***************************************//
    //-----------------------------------------------------------------------------------------//

    /**
     * Este método resetea todos los txt y btns.
     */
    private void reseteo() {
        limpiarTxtBtn();
        // Empezamos de nuevo
        empezarOperacion();
    }

    /**
     * Método que se usa para el botón de limpiar y a mayores a la hora de iniciar una nueva operación.
     */
    private void limpiarTxtBtn() {
        txtAyuda.setText("");

        txtResultado1.setText("");
        txtResultado2.setText("");
        textViewActivo = txtResultado1;
        txtAyuda.setBackgroundResource(R.drawable.borde_fondo_txt_ayuda);
        txtResultado1.setBackgroundResource(R.drawable.borde_fondo_num_introd);
        txtResultado2.setBackgroundResource(R.drawable.borde_fondo_num_intr_gris);
    }

    /**
     * Método para bucar números aleatorios, asignarlos a los txt correspondientes y realizar la operación.
     * Se asigna cada valor a su variable.
     */
    private void empezarOperacion() {
        numeroSuperior = 0;
        numeroInferior = 0;
        resultadoResta = 0;
        txtNumSup.setText("");
        txtNumInf.setText("");

        do {
            numeroSuperior = GeneradorNumeros.generadorNumeroAleatorio();
            numeroInferior = GeneradorNumeros.generadorNumeroAleatorio();
        } while (numeroSuperior <= numeroInferior);


        ponerManos(numeroSuperior, imgMano1);
        ponerManos(numeroInferior, imgMano2);

        txtNumSup.setText(String.valueOf(numeroSuperior));
        txtNumInf.setText(String.valueOf(numeroInferior));
        txtMensaje.setText(nombUsu + "\n¿CUÁNTO RESTA " + numeroSuperior + " - " + numeroInferior + " ?");
        resultadoResta = OperacionResta.restar(numeroSuperior, numeroInferior);
    }

    //******************************* FIN LIMPIEZA ************************************//
}