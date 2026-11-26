package Pwrapper.test;

public class WrapperTest01 {
    byte ByteP = 1;
    short ShortP = 1;
    int intP = 1;
    long longP = 10L;
    float floatP = 10F;
    double doubleP = 10D;
    char charP = 'G';
    boolean booelean = false;

    //Professor mostrou a funcionalidade do ctrl + F, para poder renomear de forma mais rapida.
    // Ficando assim de P , para W.

    Byte ByteW = 1;
    Short ShortW = 1;
    Integer intW = 1;//Boxing
    Long longW = 10L;
    Float floatW = 10F;
    Double doubleW = 10D;
    Character charW = 'G';
    Boolean booeleanW = false;
    // Aqui os tipos primitivos viram classes.

    int i = intW; // Unboxing.
    Integer intW2 = Integer.parseInt("1"); // Pra que o uso do parse?

    public static void main(String[] args) {
        System.out.println(Character.isDigit('9'));
        System.out.println(Character.isLetterOrDigit('!'));
        System.out.println(Character.isUpperCase('A'));
        System.out.println(Character.isLowerCase('a'));
        System.out.println(Character.toUpperCase('a'));
        System.out.println(Character.toLowerCase('A'));
        // Entao claude foi um conteudo mais sobre as funcionalidades gerais do java sobre os tipos primitivos
        // eui acho que essas funcionalidades eu vou ir pegando com o tempo, mais se vc acha uma muito importante mesmo que nao esteja aqui pode me passar
        // no mais e so anotar o seu resumo mesmo ou nem isso por ser bem traqnquilo de gravar/aprender.
    }
}
