package com.example.aprendejugando;

import java.util.Random;

/**
 * Esta clase crea la generación de números aleatorios.
 */
public class GeneradorNumeros {
    public static int generadorNumeroAleatorio() {
        Random random = new Random();
        return random.nextInt(10);
    }
}
