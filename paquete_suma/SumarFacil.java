package com.example.aprendejugando.paquete_suma;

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
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aprendejugando.GeneradorNumeros;
import com.example.aprendejugando.MainActivity;
import com.example.aprendejugando.Sumar;
import com.example.aprendejugando.paquete_operaciones.OperacionSuma;
import com.example.aprendejugando.R;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;

import java.nio.channels.ReadPendingException;

public class SumarFacil extends AppCompatActivity {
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
    private int resultadoSuma;
    private PopupWindow ventanaPopUp;
    private ExoPlayer reproductor;
    private ExoPlayer efectoSonoro;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sumar_facil);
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

        //------------------ ACCIÓNES DE LOS ELEMENTOS ------------------//

        //Cambiamos el txtActivo según pulsemos en el txt que queremos
        txtAyuda.setOnClickListener(v -> cambiarFondoTextView(txtAyuda));
        txtResultado1.setOnClickListener(v -> cambiarFondoTextView(txtResultado1));
        txtResultado2.setOnClickListener(v -> cambiarFondoTextView(txtResultado2));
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

        MediaItem mediaItem1 = MediaItem.fromUri("android.resource://" + getPackageName() + "/raw/facil");
        MediaItem mediaItem2 = MediaItem.fromUri("android.resource://" + getPackageName() + "/raw/medio");
        MediaItem mediaItem3 = MediaItem.fromUri("android.resource://" + getPackageName() + "/raw/dificil");

        reproductor.addMediaItem(mediaItem1);
        reproductor.addMediaItem(mediaItem2);
        reproductor.addMediaItem(mediaItem3);

        reproductor.setRepeatMode(ExoPlayer.REPEAT_MODE_ALL); // Repite todas las pistas en bucle
        reproductor.prepare();
        reproductor.setVolume(0.1f);
        reproductor.play();
    }

    /**
     * Método para reproducir el efecto cuando se acierta  o falla. Se le pasa por parámetro el recurso
     * a reproducir.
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
        String resultadoTxt2 = txtResultado2.getText().toString();
        String resultadoTxt1 = txtResultado1.getText().toString();

        comprobarResultado(resultadoSuma, resultadoTxt2, resultadoTxt1);
    }

    /**
     * Método para la acción del botón volver.
     * Vuelve a la pantalla de menú.
     */
    private void accionBotonVolver() {
        Intent intent = new Intent(getBaseContext(), Sumar.class);
        startActivity(intent);
    }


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

    //-----------------------------------------------------------------------------------------//
    //**************************************   OPERACIONES ************************************//
    //-----------------------------------------------------------------------------------------//


    /**
     * Método para comprobar si el resultado es correcto o no y actuar en consecuencia.
     *
     * @param resultadoReal
     * @param resultadoTxt2
     * @param resultadoTxt1
     */
    private void comprobarResultado(int resultadoReal, String resultadoTxt2, String resultadoTxt1) {
        try {
            //Pasamos el resultado de la suma real a dos dígitos para aquellos casos en los que sean < 10
            String resultadoRealStr = String.format("%02d", resultadoReal);

            // Extrae cada dígito de ambos strings
            int numA = Character.getNumericValue(resultadoRealStr.charAt(1)); // Unidades
            int numB = Character.getNumericValue(resultadoRealStr.charAt(0)); // Decenas

            int resultadoA;
            int resultadoB;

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

            // Depuración
            /*System.out.println("Resultado real: " + resultadoRealStr);
            System.out.println("Resultado A: "+resultadoA);
            System.out.println("Resultado B: "+resultadoB);
            System.out.println("Num A: "+numA);
            System.out.println("Num B: "+numB);
            System.out.println("--------------");*/

            //Si coinciden los dígitos a introducir con los del resultado real, mandamos la ventana de
            //-----------------RESULTADO CORRECTO
            if (numB == resultadoB && numA == resultadoA) {
                reproducirEfectoSonoro(R.raw.acierto);
                mostrarPopupIvEstado(true);
            } else {
                //-------------------RESULTADO INCORRECTO
                reproducirEfectoSonoro(R.raw.error);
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
        txtResultado1.setBackgroundResource(R.drawable.borde_fondo_num_intr_gris);
        txtResultado2.setBackgroundResource(R.drawable.borde_fondo_num_intr_gris);

    }

    //-----------------------------------------------------------------------------------------//
    //*********************************  VENTANA EMERGENTE ************************************//
    //-----------------------------------------------------------------------------------------//

    /**
     * Método para mostrar el popup que indica si acertó o falló.
     * Le pasamos true o false dependiendo de si acertó o no para poner una imagen u otra.
     * También para iniciar una nueva suma o bien indicarle en dónde se equivocó.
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
            txtMensajeFlotante.setText(numeroSuperior + " + " + numeroInferior + " = " + resultadoSuma);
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

        txtResultado1.setText("");
        txtResultado2.setText("");
        textViewActivo = txtResultado1;
        txtAyuda.setBackgroundResource(R.drawable.borde_fondo_txt_ayuda);
        txtResultado1.setBackgroundResource(R.drawable.borde_fondo_num_introd);
        txtResultado2.setBackgroundResource(R.drawable.borde_fondo_num_intr_gris);
    }

    /**
     * Método para bucar números aleatorios, asignarlos a los txt correspondientes y realizar la operación.
     * Cada número se genera aleatoriamente para así conseguir que no se repitan números.
     * Se asigna cada valor a su variable.
     */
    private void empezarOperacion() {
        numeroSuperior = 0;
        numeroInferior = 0;
        resultadoSuma = 0;
        txtNumSup.setText("");
        txtNumInf.setText("");
        numeroSuperior = GeneradorNumeros.generadorNumeroAleatorio();
        numeroInferior = GeneradorNumeros.generadorNumeroAleatorio();

        ponerManos(numeroSuperior, imgMano1);
        ponerManos(numeroInferior, imgMano2);

        txtNumSup.setText(String.valueOf(numeroSuperior));
        txtNumInf.setText(String.valueOf(numeroInferior));
        txtMensaje.setText(nombUsu + "\n¿CUÁNTO SUMA " + numeroSuperior + " + " + numeroInferior + " ?");
        resultadoSuma = OperacionSuma.sumar(numeroSuperior, numeroInferior);
    }

    //******************************* FIN LIMPIEZA ************************************//
}