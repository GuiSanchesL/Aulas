package Qstrig.Test;

public class StringPerformaceTest01 {
    public static void main(String[] args) {
        long inicio = System.currentTimeMillis();
        concatString(10_000);
        long fim = System.currentTimeMillis();
        System.out.println("Tempo gasto para String " + (inicio - fim) + " por ms");

        inicio = System.currentTimeMillis();
        concatStringBuilder(1_000000);
        fim= System.currentTimeMillis();
        System.out.println("Tempo gasto para StringBuilder " + (inicio - fim) + " por ms");

        //String Builder X String Buffer
        //Porem recomendacao é sempre utilizar String normal.

        inicio = System.currentTimeMillis();
        concatStringBuffer(1_000000);
        fim= System.currentTimeMillis();
        System.out.println("Tempo gasto para StringBuilder " + (inicio - fim) + " por ms");
    }

    private static void concatString(int tamanho) {
        String texto = "";
        for (int i = 0; i < tamanho; i++) {
            texto += i;
        }//Explicacao Claude.
    }

    private static void concatStringBuilder(int tamanho) {
        StringBuilder sb = new StringBuilder(tamanho);
        for (int i = 0; i < tamanho; i++) {
        sb.append(i);
        }//Explicacao Claude.
    }
    private static void concatStringBuffer(int tamanho) {
        StringBuffer sb=new StringBuffer(tamanho);
        for (int i = 0; i < tamanho; i++) {
            sb.append(i);
        }//Explicacao Claude.
    }
}
