package Qstrig.Test;

public class StringTest02 {
    public static void main(String[] args) {
        String nome = "Luiza";
        String numeros = "012345";
        System.out.println(nome.charAt(0));//Pega o indice da String = pega a letra correspondente a posicao.
        System.out.println(nome.length());//Conta a quantidade de letras no String.
        System.out.println(nome.replace('L','l'));//Troca a letra selecionada para a escolhida
        System.out.println(nome.toUpperCase());//Deixa tudo Maiusculo
        System.out.println(nome.toLowerCase());// Deixa tudo minusculo
        System.out.println("============================================");
        System.out.println(numeros.length());
        System.out.println(numeros.substring(0,2));
        System.out.println(nome.trim());//Retira os espacos em branco.
    }
}
