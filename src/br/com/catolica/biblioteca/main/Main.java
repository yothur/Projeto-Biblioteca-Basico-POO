package br.com.catolica.biblioteca.main;

import br.com.catolica.biblioteca.enums.EnumDisponiblidadeLivro;
import br.com.catolica.biblioteca.model.Biblioteca;
import br.com.catolica.biblioteca.model.Livro;

public class Main {
    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca(3,3,3);

        Livro livro1 = new Livro("1", "arkzada");
        Livro livro2 = new Livro("2", "teemothy");
        Livro livro3 = new Livro("3", "darius");

        biblioteca.inserir(livro1);
        biblioteca.inserir(livro2);
        biblioteca.inserir(livro3);

        biblioteca.emprestar("2");
        biblioteca.reservar("3");
        biblioteca.emprestar("1");



        System.out.println(biblioteca.buscarLivroPorCodigo("1"));
        System.out.println(biblioteca.buscarLivroPorCodigo("2"));
        System.out.println(biblioteca.buscarLivroPorCodigo("3"));



        System.out.println(biblioteca.verificarDisponibilidade("1"));
        System.out.println(biblioteca.verificarDisponibilidade("2"));
        System.out.println(biblioteca.verificarDisponibilidade("3"));


        System.out.println(biblioteca);


    }
}
