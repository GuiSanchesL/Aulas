package Oexception.exception.Dominio;

import java.io.IOException;

public class LoginInvalidoExeption01 extends Exception {
    public LoginInvalidoExeption01() {
        super("Login invalido");
    }
    public LoginInvalidoExeption01(String message) {
        super(message);
    }

}
