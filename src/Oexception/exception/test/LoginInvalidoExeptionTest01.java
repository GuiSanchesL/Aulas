package Oexception.exception.test;

import Oexception.exception.Dominio.LoginInvalidoExeption01;

import java.util.Scanner;

public class LoginInvalidoExeptionTest01 {
    public static void main(String[] args) {
        try {
            logar();
        } catch (LoginInvalidoExeption01 e) {
            throw new RuntimeException(e);
        }


    }

    public static void logar() throws LoginInvalidoExeption01{
        Scanner print = new Scanner(System.in);
        String nameDB = "gabshow";
        String passwordDB = "2112";

        System.out.println("Usuario");
        String nameDigitado = print.next();

        System.out.println("senha");
        String senhaDigitada = print.next();
        if (! nameDB.equals(nameDigitado)|| !passwordDB.equals(senhaDigitada)){
            throw new LoginInvalidoExeption01("Usuario ou senha invalida");
        }
    }
}
