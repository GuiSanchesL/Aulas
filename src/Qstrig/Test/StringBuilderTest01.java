package Qstrig.Test;

public class StringBuilderTest01 {
    public static void main(String[] args) {
        String nome = "Guilherme";
        nome.concat(" Sanches");
        System.out.println(nome);
        StringBuilder sb = new StringBuilder("Guilherme");
        sb.append(" Sanches ").append("Loureiro");
        System.out.println(sb);
    }
}
