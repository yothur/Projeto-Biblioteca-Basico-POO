package br.com.catolica.biblioteca.contracts;

import br.com.catolica.biblioteca.enums.EnumDisponiblidadeLivro;
import br.com.catolica.biblioteca.model.Livro;

public interface IBiblioteca {
    public Livro buscarLivroPorCodigo(String codigoLivro);
    public boolean inserir(Livro livro);
    public boolean removerLivroPorCodigo(String codigoLivro);
    public boolean emprestar(String codigoLivro);
    public boolean devolver(String codigoLivro);
    public boolean reservar(String codigoLivro);
    public EnumDisponiblidadeLivro verificarDisponibilidade(String codigoLivro);
}
