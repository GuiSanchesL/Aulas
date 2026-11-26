package Oexception.exception.test;

import Oexception.exception.Dominio.Leitor1;
import Oexception.exception.Dominio.Leitor2;

import java.io.*;

public class TryWithResourcesTest01 {
    public static void main(String[] args) {
            lerArquivo();
    }

    public static void lerArquivo() {
        try (// Claude me explica a diferenca de quando uasr o try com {} e ();
                Leitor1 leitor1 = new Leitor1();
                 Leitor2 leitor2 = new Leitor2()) {
        } catch (IOException e) {

        }
    }
//=======================================================================
    //Diferenca apos o uso de try witch ressorces;

    public static void lerArquivo2() {
        Reader reader = null;
        try {
            reader = new BufferedReader(new FileReader("teste.txt"));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException exception) {
                exception.printStackTrace();
            }
        }
    }

}