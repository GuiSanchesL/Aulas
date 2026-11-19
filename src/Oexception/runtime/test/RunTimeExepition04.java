package Oexception.runtime.test;

import java.io.FileNotFoundException;
import java.sql.SQLClientInfoException;
import java.sql.SQLException;

public class RunTimeExepition04 {
    public static void main(String[] args) {
        try {
            throw new RuntimeException();
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Dentro do ArrayIndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Dentro do IndexOutOfBoundsException");
        } catch (IllegalArgumentException e) {
            System.out.println("Dentro do IllgalArgumentExeption");
        } catch (ArithmeticException e) {
            System.out.println("Dentro do ArithmeticExeption");
        } catch (RuntimeException e) { //Regra da Exeption mais generico.
            System.out.println("Dentro de RuntimeExepition");
        }

        try { // Nao sabia que dava pra colocar o metodo dentro de outro try/catch
            talvezLanceExepition();
            //No caso se o PRIMEIRO catch estivesse pegando Exeption daria erro por ser uma classe menos generica
        }catch (SQLException e ){

        }catch (FileNotFoundException e ){

        }

    }
    private static void talvezLanceExepition() throws SQLException, FileNotFoundException
    // Da para assinar mais de uma execao no metodo.
    {   }
}

