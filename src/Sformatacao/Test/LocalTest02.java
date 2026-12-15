package Sformatacao.Test;

import java.util.Locale;

public class LocalTest02 {
    public static void main(String[] args) {
        System.out.println(Locale.getDefault()); // Para saber em Qual lingua a maquina esta!
        String [] isoCoutries = Locale.getISOCountries();
        String [] isoLangueges = Locale.getISOLanguages();
        for (String isoLanguege : isoLangueges) {
            System.out.println(isoLanguege+" ");
        }
        for (String isoCoutry : isoCoutries) {
            System.out.println(isoCoutry+" ");
        } 
    }

    }

