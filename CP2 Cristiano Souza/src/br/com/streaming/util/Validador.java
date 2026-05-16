package br.com.streaming.util;

public class Validador {
    public static boolean isStringValida(String valor) {
        return valor != null && !valor.trim().isEmpty();
    }
}