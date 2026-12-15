package Qstrig.Test;

public class StringTest01 {
    public static void main(String[] args) {
        String nome = "Guilherme";//Chamado de String constant Pool
        String nome2 = "Guilherme";
        System.out.println(nome);
        nome = nome.concat("Gab"); //Uso do concat para juntar duas Stringsd retornando um novo objeto String sem modificar os originais
        System.out.println(nome == nome2); // Usamos o == quando queremos COMPARAR a REFERENCIA  do objeto utilizamos ==;
    String nome3 = new String("Guilherme");//1 Variavel de referencia, 2 objeto do tipo String, 3 Uma String no pool de String
        //Explica de outra forma o uso de new String nesse caso. Ele cria uma String direto no pool sem uma referencia é isso ?
        System.out.println(nome2==nome3);
        //Return falso porque fazem referencia para lugares diferentes
        System.out.println(nome2==nome3.intern());
        //Uso do intern para pegar no Pool de Stirng.
        //Strings sao imutaveis!
    }
}