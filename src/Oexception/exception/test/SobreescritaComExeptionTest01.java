package Oexception.exception.test;

import Oexception.exception.Dominio.Funcionario;
import Oexception.exception.Dominio.LoginInvalidoExeption01;
import Oexception.exception.Dominio.Pessoa;

public class SobreescritaComExeptionTest01 {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();
        Pessoa pessoa = new Pessoa();
        try {
            funcionario.salvar();
            //Primeira regra Quando sobreescreve um metodo nao é obrigado a reescrever
        } catch (LoginInvalidoExeption01 e) {
            e.printStackTrace();
        }

    }
}
