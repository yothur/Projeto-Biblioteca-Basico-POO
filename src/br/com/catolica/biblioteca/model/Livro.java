package br.com.catolica.biblioteca.model;

import br.com.catolica.biblioteca.enums.EnumDisponiblidadeLivro;

public class Livro {
    private String codigo;
    private String titulo;
    private EnumDisponiblidadeLivro disponibilidade;

    public Livro(String codigo, String titulo){
        this.codigo = codigo;
        this.titulo = titulo;
        this.disponibilidade = EnumDisponiblidadeLivro.DISPONIVEL;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getCodigo() {
        return codigo;
    }

    public EnumDisponiblidadeLivro getDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(EnumDisponiblidadeLivro disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    @Override
    public String toString() {
        return String.format("<Livro: Codigo = %s, Titulo = %s , Disponibilidade = %s>", getCodigo(), getTitulo(), getDisponibilidade());
    }
}
