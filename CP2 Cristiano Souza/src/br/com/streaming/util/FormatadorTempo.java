package br.com.streaming.util;

public class FormatadorTempo {
    public static String formatarSegundos(int duracaoSegundos) {
        int minutos = duracaoSegundos / 60;
        int segundos = duracaoSegundos % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }
}