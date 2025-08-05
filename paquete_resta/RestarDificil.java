package com.example.aprendejugando.paquete_resta;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aprendejugando.GeneradorNumeros;
import com.example.aprendejugando.MainActivity;
import com.example.aprendejugando.R;
import com.example.aprendejugando.Restar;
import com.example.aprendejugando.paquete_operaciones.OperacionResta;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;

public class RestarDificil extends AppCompatActivity {


    String nombUsu = MainActivity.nombreUsuario;

    TextView txtAyuda;
    TextView txtAyuda2;
    TextView txtAyuda3;
    TextView txtAyuda4;
    TextView txtNumSup;
    TextView txtNumSup2;
    TextView txtNumSup3;
    TextView txtNumSup4;
    TextView txtNumInf;
    TextView txtNumInf2;
    TextView txtNumInf3;
    TextView txtNumInf4;
    TextView txtResultado1;
    TextView txtResultado2;
    TextView txtResultado3;
    TextView txtResultado4;
    TextView txtResultado5;
    Button btnAceptar;
    ImageView btnBorrar;
    ImageView btnVolver;
    TextView textViewActivo;
    TextView txtMensaje;
    private int numeroSuperior;
    private int numeroSuperior2;
    private int numeroSuperior3;
    private int numeroSuperior4;
    private int numeroInferior;
    private int numeroInferior2;
    private int numeroInferior3;
    private int numeroInferior4;
    private int resultadoResta;
    private int numSuperiorResta;
    private int numinferiorResta;
    private PopupWindow ventanaPopUp;
    private ExoPlayer reproductor;
    private ExoPlayer efectoSonoro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_restar_dificil);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //-----------------------------------------------------------------------------------------//
        //*******************************   CREACIÓN ELEMENTOS ************************************//
        //-----------------------------------------------------------------------------------------//

        txtAyuda = findViewById(R.id.txtAyuda1);
        txtAyuda2 = findViewById(R.id.txtAyuda2);
        txtAyuda3 = findViewById(R.id.txtAyuda3);
        txtAyuda4 = findViewById(R.id.txtAyuda4);

        txtNumSup = findViewById(R.id.txtNumSup1);
        txtNumSup2 = findViewById(R.id.txtNumSup2);
        txtNumSup3 = findViewById(R.id.txtNumSup3);
        txtNumSup4 = findViewById(R.id.txtNumSup4);

        txtNumInf = findViewById(R.id.txtNumInf1);
        txtNumInf2 = findViewById(R.id.txtNumInf2);
        txtNumInf3 = findViewById(R.id.txtNumInf3);
        txtNumInf4 = findViewById(R.id.txtNumInf4);

        txtResultado1 = findViewById(R.id.txtResultado1);
        txtResultado2 = findViewById(R.id.txtResultado2);
        txtResultado3 = findViewById(R.id.txtResultado3);
        txtResultado4 = findViewById(R.id.txtResultado4);
        txtResultado5 = findViewById(R.id.txtResultado5);

        txtMensaje = findViewById(R.id.txtMensaje);

        btnAceptar = findViewById(R.id.btnInsertarMedio);
        btnBorrar = findViewById(R.id.btnBorrarDificil);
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
        txtResultado3.setText("");
        txtResultado4.setText("");
        txtResultado5.setText("");

        // Definimos como editable inicial el txtResultado
        textViewActivo = txtResultado1;

        //------------------ ACCIÓN DE LOS ELEMENTOS ------------------//

        //Cambiamos el txtActivo según pulsemos en el txt que queremos
        txtAyuda.setOnClickListener(v -> cambiarFondoTextView(txtAyuda));
        txtAyuda2.setOnClickListener(v -> cambiarFondoTextView(txtAyuda2));
        txtAyuda3.setOnClickListener(v -> cambiarFondoTextView(txtAyuda3));
        txtAyuda4.setOnClickListener(v -> cambiarFondoTextView(txtAyuda4));
        txtResultado1.setOnClickListener(v -> cambiarFondoTextView(txtResultado1));
        txtResultado2.setOnClickListener(v -> cambiarFondoTextView(txtResultado2));
        txtResultado3.setOnClickListener(v -> cambiarFondoTextView(txtResultado3));
        txtResultado4.setOnClickListener(v -> cambiarFondoTextView(txtResultado4));
        txtResultado5.setOnClickListener(v -> cambiarFondoTextView(txtResultado5));
        btnAceptar.setOnClickListener(v -> {
            accionBotonAceptar();
        });
        btnBorrar.setOnClickListener(view -> {
            limpiarTxtBtn();
        });
        btnVolver.setOnClickListener(view -> {
            accionBotonVolver();
        });

        //-------------------------------------------------------------------//
        // ************************* REPRODUCCIÓN MÚSICA ********************//
        //-------------------------------------------------------------------//
        reproducirMusica();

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


    //----------------------------------------------------------------------------//
    // ************************* MÉTODOS REPRODUCCIÓN MÚSICA ********************//
    //--------------------------------------------------------------------------//

    /**
     * Método para reproducir música. Empieza por una melodía, y sigue por las siguientes en la lista.
     * Una vez terminado empieza de nuevo.
     */
    private void reproducirMusica() {
        reproductor = new ExoPlayer.Builder(this).build();

        MediaItem mediaItem1 = MediaItem.fromUri("android.resource://" + getPackageName() + "/raw/dificil");
        MediaItem mediaItem2 = MediaItem.fromUri("android.resource://" + getPackageName() + "/raw/facil");
        MediaItem mediaItem3 = MediaItem.fromUri("android.resource://" + getPackageName() + "/raw/medio");

        reproductor.addMediaItem(mediaItem1);
        reproductor.addMediaItem(mediaItem2);
        reproductor.addMediaItem(mediaItem3);
        reproductor.setRepeatMode(ExoPlayer.REPEAT_MODE_ALL); // Repite todas las pistas

        reproductor.prepare();
        reproductor.setVolume(0.2f);
        reproductor.play();
    }


    /**
     * Método para reproducir el efecto cuando se acierta  o falla. Se le pasa por parámetro el recurso
     * a reproducir.
     *
     * @param sonidoResId
     */
    private void reproducirEfectoSonoro(int sonidoResId) {
        if (efectoSonoro != null) {
            efectoSonoro.release(); // Libera recursos si ya hay un reproductor existente
        }
        efectoSonoro = new ExoPlayer.Builder(this).build();
        MediaItem mediaItem = MediaItem.fromUri("android.resource://" + getPackageName() + "/raw/" + getResources().getResourceEntryName(sonidoResId));
        efectoSonoro.setMediaItem(mediaItem);
        efectoSonoro.prepare();
        efectoSonoro.setVolume(0.1f);
        efectoSonoro.play();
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

        // Libera los recursos del reproductor principal
        if (reproductor != null) {
            reproductor.release();
        }

        // Libera los recursos del efecto sonoro
        if (efectoSonoro != null) {
            efectoSonoro.release();
        }
    }


    //----------------------------------------------------------------------------------------//
    //********************************    MÉTODOS ACCIONES BOTONES     *********************************//
    //----------------------------------------------------------------------------------------//

    /**
     * Método para la acción del botón aceptar.
     * Envío por parámetros la información introducida en los textEdit correspondientes.
     */
    private void accionBotonAceptar() {
        String resultadoTxt5 = txtResultado5.getText().toString();
        String resultadoTxt4 = txtResultado4.getText().toString();
        String resultadoTxt3 = txtResultado3.getText().toString();
        String resultadoTxt2 = txtResultado2.getText().toString();
        String resultadoTxt1 = txtResultado1.getText().toString();

        comprobarResultado(resultadoResta, resultadoTxt5, resultadoTxt4, resultadoTxt3, resultadoTxt2, resultadoTxt1);
    }

    /**
     * Método para la acción del botón volver.
     * Vuelve a la pantalla de menú.
     */
    private void accionBotonVolver() {
        Intent intent = new Intent(getBaseContext(), Restar.class);
        startActivity(intent);
    }


    //-----------------------------------------------------------------------------------------//
    //*******************************    INSERCCION ELEMENTOS ********************************//
    //-----------------------------------------------------------------------------------------//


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

    //-----------------------------------------------------------------------------------------//
    //**************************************   OPERACIONES ************************************//
    //-----------------------------------------------------------------------------------------//

    /**
     * Método para comprobar si el resultado es correcto o no y actuar en consecuencia.
     *
     * @param resultadoReal
     * @param resultadoTxt5
     * @param resultadoTxt4
     * @param resultadoTxt3
     * @param resultadoTxt2
     * @param resultadoTxt1
     */
    private void comprobarResultado(int resultadoReal, String resultadoTxt5, String resultadoTxt4, String resultadoTxt3, String resultadoTxt2, String resultadoTxt1) {
        try {
            //Pasamos el resultado de la resta real a dos dígitos para aquellos casos en los que sean < 10
            String resultadoRealStr = String.format("%05d", resultadoReal); // Asegura 5 dígitos, como "00001"

            // Extrae cada dígito de ambos strings
            int numA = Character.getNumericValue(resultadoRealStr.charAt(4)); // Unidades
            int numB = Character.getNumericValue(resultadoRealStr.charAt(3)); // Decenas
            int numC = Character.getNumericValue(resultadoRealStr.charAt(2)); // Centenas
            int numD = Character.getNumericValue(resultadoRealStr.charAt(1)); // Millares
            int numF = Character.getNumericValue(resultadoRealStr.charAt(0)); // DECENAS Millares

            int resultadoA;
            int resultadoB;
            int resultadoC;
            int resultadoD;
            int resultadoF;

            // En caso de que el txt introducido de UNIDADES no sea nulo, lo pasamos a numérico
            //si está vacío lo declaramos como 0
            if (resultadoTxt1 != null && !resultadoTxt1.isEmpty()) {
                resultadoA = Character.getNumericValue(resultadoTxt1.charAt(0));
            } else {
                resultadoA = 0;
            }

            // En caso de que el txt introducido de DECENAS no sea nulo, lo pasamos a numérico
            //si está vacío lo declaramos como 0
            if (resultadoTxt2 != null && !resultadoTxt2.isEmpty()) {
                resultadoB = Character.getNumericValue(resultadoTxt2.charAt(0));
            } else {
                resultadoB = 0;
            }

            // En caso de que el txt introducido de CENTENAS no sea nulo, lo pasamos a numérico
            //si está vacío lo declaramos como 0
            if (resultadoTxt3 != null && !resultadoTxt3.isEmpty()) {
                resultadoC = Character.getNumericValue(resultadoTxt3.charAt(0));
            } else {
                resultadoC = 0;
            }

            // En caso de que el txt introducido de MILLARES no sea nulo, lo pasamos a numérico
            //si está vacío lo declaramos como 0
            if (resultadoTxt4 != null && !resultadoTxt4.isEmpty()) {
                resultadoD = Character.getNumericValue(resultadoTxt4.charAt(0));
            } else {
                resultadoD = 0;
            }

            // En caso de que el txt introducido de DECENAS MILLAR no sea nulo, lo pasamos a numérico
            //si está vacío lo declaramos como 0
            if (resultadoTxt5 != null && !resultadoTxt5.isEmpty()) {
                resultadoF = Character.getNumericValue(resultadoTxt5.charAt(0));
            } else {
                resultadoF = 0;
            }


            //Si coinciden los dígitos a introducir con los del resultado real, mandamos la ventana de
            //-----------------RESULTADO CORRECTO
            if (numF == resultadoF && numD == resultadoD && numC == resultadoC && numB == resultadoB && numA == resultadoA) {
                reproducirEfectoSonoro(R.raw.acierto);
                mostrarPopupIvEstado(true);
            } else {
                //-------------------RESULTADO INCORRECTO
                reproducirEfectoSonoro(R.raw.error);
                // si no coinciden las decenas DE MILLAR, lo marcamos en rojo (las decenas)
                if (numF != resultadoF) {
                    txtResultado5.setBackgroundColor(ContextCompat.getColor(this, R.color.color_rojo));
                    //    System.out.println("Error en numB (decenas)");
                }

                // si no coinciden las decenas, lo marcamos en rojo (las decenas)
                if (numD != resultadoD) {
                    txtResultado4.setBackgroundColor(ContextCompat.getColor(this, R.color.color_rojo));
                    //    System.out.println("Error en numB (decenas)");
                }

                // si no coinciden las decenas, lo marcamos en rojo (las decenas)
                if (numC != resultadoC) {
                    txtResultado3.setBackgroundColor(ContextCompat.getColor(this, R.color.color_rojo));
                    //    System.out.println("Error en numB (decenas)");
                }

                // si no coinciden las decenas, lo marcamos en rojo (las decenas)
                if (numB != resultadoB) {
                    txtResultado2.setBackgroundColor(ContextCompat.getColor(this, R.color.color_rojo));
                    //    System.out.println("Error en numB (decenas)");
                }

                // si no coinciden las unidades, lo marcamos en rojo (las unidades)
                if (numA != resultadoA) {
                    txtResultado1.setBackgroundColor(ContextCompat.getColor(this, R.color.color_rojo));
                    //    System.out.println("Error en numA (unidades)");
                }

                // mostramos la ventana emergente indicando que algo esta "raro"
                mostrarPopupIvEstado(false);
                txtMensaje.setText("REVISA DE NUEVO " + nombUsu);
            }
        } catch (NumberFormatException e) {
            // Si el usuario no ha ingresado un número válido.
            // Esto no debería de aparecer ya que solo puede introducir a través de los botones numéricos, pero por si acaso....
            System.out.println("Ingresa un número válido");
            txtMensaje.setText("PULSA UN NÚMERO " + nombUsu);
        }

    }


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
        txtAyuda2.setBackgroundResource(R.drawable.borde_fondo_txt_ayuda);
        txtAyuda3.setBackgroundResource(R.drawable.borde_fondo_txt_ayuda);
        txtAyuda4.setBackgroundResource(R.drawable.borde_fondo_txt_ayuda);
        txtResultado1.setBackgroundResource(R.drawable.borde_fondo_num_intr_gris);
        txtResultado2.setBackgroundResource(R.drawable.borde_fondo_num_intr_gris);
        txtResultado3.setBackgroundResource(R.drawable.borde_fondo_num_intr_gris);
        txtResultado4.setBackgroundResource(R.drawable.borde_fondo_num_intr_gris);
        txtResultado5.setBackgroundResource(R.drawable.borde_fondo_num_intr_gris);

    }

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

        ventanaPopUp = new PopupWindow(popupView,
                WindowManager.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.MATCH_PARENT);
        ventanaPopUp.setOutsideTouchable(true);
        ventanaPopUp.setFocusable(true);
        RelativeLayout layoutPopup = popupView.findViewById(R.id.relativeLayoutPopup);

        ImageView ivEstadoPopup = popupView.findViewById(R.id.ivEstadoPopup);
        Button btnCerrarPopup = popupView.findViewById(R.id.btnCerrarPopup);
        TextView txtMensajeFlotante = popupView.findViewById(R.id.txtMensajeFlotante);
        TextView txtMensajeFlotanteNombre = popupView.findViewById(R.id.txtMensajeFlotNombre);
        if (mostrarImagenCorrecta) {
            ivEstadoPopup.setImageResource(R.drawable.resultado_bien_bocadillo); // Imagen cuando es correcto
            txtMensajeFlotanteNombre.setText(nombUsu);
            txtMensajeFlotante.setText("" + numeroSuperior4 + numeroSuperior3 + numeroSuperior2 + numeroSuperior + "-" + numeroInferior4 + numeroInferior3 + numeroInferior2 + numeroInferior + "=" + resultadoResta);
            layoutPopup.setBackgroundResource(R.drawable.borde_fondo_respuesta_correcta);
            reseteo();
        } else {
            ivEstadoPopup.setImageResource(R.drawable.resultado_mal_bocadillo); // Imagen cuando es incorrecto
            layoutPopup.setBackgroundResource(R.drawable.borde_fondo_respuesta_incorrecta);
        }
        btnCerrarPopup.setOnClickListener(v -> ventanaPopUp.dismiss());

        ventanaPopUp.showAtLocation(findViewById(R.id.main), Gravity.CENTER, 0, 0);
    }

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
        txtAyuda2.setText("");
        txtAyuda3.setText("");
        txtAyuda4.setText("");

        txtResultado1.setText("");
        txtResultado2.setText("");
        txtResultado3.setText("");
        txtResultado4.setText("");
        txtResultado5.setText("");

        textViewActivo = txtResultado1;

        txtAyuda.setBackgroundResource(R.drawable.borde_fondo_txt_ayuda);
        txtAyuda2.setBackgroundResource(R.drawable.borde_fondo_txt_ayuda);
        txtAyuda3.setBackgroundResource(R.drawable.borde_fondo_txt_ayuda);
        txtAyuda4.setBackgroundResource(R.drawable.borde_fondo_txt_ayuda);

        txtResultado1.setBackgroundResource(R.drawable.borde_fondo_num_introd);
        txtResultado2.setBackgroundResource(R.drawable.borde_fondo_num_intr_gris);
        txtResultado3.setBackgroundResource(R.drawable.borde_fondo_num_intr_gris);
        txtResultado4.setBackgroundResource(R.drawable.borde_fondo_num_intr_gris);
        txtResultado5.setBackgroundResource(R.drawable.borde_fondo_num_intr_gris);
    }

    /**
     * Método para bucar números aleatorios, asignarlos a los txt correspondientes y realizar la operación.
     * Se asigna cada valor a su variable.
     */
    private void empezarOperacion() {
        numeroSuperior = 0;
        numeroSuperior2 = 0;
        numeroSuperior3 = 0;
        numeroSuperior4 = 0;
        numeroInferior = 0;
        numeroInferior2 = 0;
        numeroInferior3 = 0;
        numeroInferior4 = 0;
        resultadoResta = 0;
        txtNumSup.setText("");
        txtNumSup2.setText("");
        txtNumSup3.setText("");
        txtNumSup4.setText("");

        txtNumInf.setText("");
        txtNumInf2.setText("");
        txtNumInf3.setText("");
        txtNumInf4.setText("");

        do {
            numeroSuperior = GeneradorNumeros.generadorNumeroAleatorio();
            numeroSuperior2 = GeneradorNumeros.generadorNumeroAleatorio();
            numeroSuperior3 = GeneradorNumeros.generadorNumeroAleatorio();
            numeroSuperior4 = GeneradorNumeros.generadorNumeroAleatorio();
            numSuperiorResta = (1000 * numeroSuperior4) + (100 * numeroSuperior3) + (10 * numeroSuperior2) + numeroSuperior;
            ///////*****////
            numeroInferior = GeneradorNumeros.generadorNumeroAleatorio();
            numeroInferior2 = GeneradorNumeros.generadorNumeroAleatorio();
            numeroInferior3 = GeneradorNumeros.generadorNumeroAleatorio();
            numeroInferior4 = GeneradorNumeros.generadorNumeroAleatorio();
            numinferiorResta = (1000 * numeroInferior4) + (100 * numeroInferior3) + (10 * numeroInferior2) + numeroInferior;
        } while (numSuperiorResta <= numinferiorResta);

        txtNumSup.setText(String.valueOf(numeroSuperior));
        txtNumSup2.setText(String.valueOf(numeroSuperior2));
        txtNumSup3.setText(String.valueOf(numeroSuperior3));
        txtNumSup4.setText(String.valueOf(numeroSuperior4));

        txtNumInf.setText(String.valueOf(numeroInferior));
        txtNumInf2.setText(String.valueOf(numeroInferior2));
        txtNumInf3.setText(String.valueOf(numeroInferior3));
        txtNumInf4.setText(String.valueOf(numeroInferior4));

        txtMensaje.setText(nombUsu + "\n¿CUÁNTO RESTA " + numeroSuperior4 + numeroSuperior3 + numeroSuperior2 + numeroSuperior + " - " + numeroInferior4 + numeroInferior3 + numeroInferior2 + numeroInferior + " ?");

        resultadoResta = OperacionResta.restar(numSuperiorResta, numinferiorResta);
    }

    //******************************* FIN LIMPIEZA ************************************//
}