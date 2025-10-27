package br.com.catolica.biblioteca.model;

import br.com.catolica.biblioteca.contracts.IBiblioteca;
import br.com.catolica.biblioteca.enums.EnumDisponiblidadeLivro;

import java.util.Arrays;

public class Biblioteca implements IBiblioteca {
    private Livro[] acervo;
    private int quantidadeLivrosInseridos;
    private Livro[] emprestimos;
    private int quantidadeEmprestimosRealizados;
    private Livro[] reservas;
    private int quantidadeReservasRealizadas;

    public Biblioteca(int limiteLivros, int limiteEmprestimos, int limiteReservas){
        this.acervo = new Livro[limiteLivros];
        this.emprestimos = new Livro[limiteEmprestimos];
        this.reservas = new Livro[limiteReservas];
    }


    @Override
    public Livro buscarLivroPorCodigo(String codigoLivro) {
        if (this.quantidadeLivrosInseridos == 0){
            System.out.println("Não tem livros no acervo!");
            return null;
        }
        for (int i = 0; i < this.acervo.length; i++){
            if (this.acervo[i] != null){
                if (this.acervo[i].getCodigo().equals(codigoLivro)){
                    return this.acervo[i];
                }
            }
        }
        System.out.println("Livro Não Encontrado");
        return null;
    }

    @Override
    public boolean inserir(Livro livro) {
        if (!livro.getDisponibilidade().equals(EnumDisponiblidadeLivro.DISPONIVEL)){
            return false;
        }
        for (int i = 0; i < this.acervo.length; i++){
            if (this.acervo[i] != null){
                if (this.acervo[i].getCodigo().equals(livro.getCodigo())) {
                    return false;
                }
            }else if (this.acervo[i] == null){
                this.acervo[i] = livro;
                quantidadeLivrosInseridos++;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean removerLivroPorCodigo(String codigoLivro) {
        if (this.quantidadeLivrosInseridos == 0){
            System.out.println("Não tem livros no acervo!");
            return false;
        }
        for (int i = 0; i < this.acervo.length; i++){
            if (this.acervo[i] != null){
                if (this.acervo[i].getCodigo().equals(codigoLivro) && this.acervo[i].getDisponibilidade().equals(EnumDisponiblidadeLivro.DISPONIVEL)){
                    this.acervo[i] = null;
                    quantidadeLivrosInseridos--;
                    return true;
                }
            }
        }
        System.out.println("Livro não encontrado!");
        return false;

    }

    @Override
    public boolean emprestar(String codigoLivro) {
        if (this.quantidadeLivrosInseridos == 0){
            System.out.println("Não tem livros no acervo!");
            return false;
        }
        Livro armazenarLivro = null;
        for (int i = 0; i < this.acervo.length; i++){
            if (this.acervo[i] != null){
                if (this.acervo[i].getCodigo().equals(codigoLivro) && this.acervo[i].getDisponibilidade().equals(EnumDisponiblidadeLivro.DISPONIVEL)){
                    this.acervo[i].setDisponibilidade(EnumDisponiblidadeLivro.EMPRESTADO);
                    armazenarLivro = this.acervo[i];
                }
            }
        }
        if (armazenarLivro != null){
            for (int i = 0; i < this.emprestimos.length; i++){
                if (this.emprestimos[i] == null){
                    this.emprestimos[i] = armazenarLivro;
                    quantidadeEmprestimosRealizados++;
                    return true;
                }
            }
        }
        System.out.println("Livro não disponivel!");
        return false;
    }

    @Override
    public boolean devolver(String codigoLivro) {
        if (this.quantidadeEmprestimosRealizados == 0){
            System.out.println("Não tem empréstimos realizados!");
            return false;
        }
        for (int i = 0; i < this.emprestimos.length; i++){
            if (this.emprestimos[i] != null){
                if (this.emprestimos[i].getCodigo().equals(codigoLivro)){
                    this.emprestimos[i].setDisponibilidade(EnumDisponiblidadeLivro.DISPONIVEL);
                    this.emprestimos[i] = null;
                    quantidadeEmprestimosRealizados--;
                    return true;
                }
            }
        }
        System.out.println("Livro não encontrado!");
        return false;
    }

    @Override
    public boolean reservar(String codigoLivro) {
        if (this.quantidadeLivrosInseridos == 0){
            System.out.println("Não tem livros no acervo!");
            return false;
        }
        Livro armazenarLivro = null;
        for (int i = 0; i < this.acervo.length; i++){
            if (this.acervo[i] != null){
                if (this.acervo[i].getCodigo().equals(codigoLivro) && this.acervo[i].getDisponibilidade().equals(EnumDisponiblidadeLivro.DISPONIVEL)){
                    this.acervo[i].setDisponibilidade(EnumDisponiblidadeLivro.RESERVADO);
                    armazenarLivro = this.acervo[i];
                }
            }
        }
        if (armazenarLivro != null){
            for (int i = 0; i < this.reservas.length; i++){
                if (this.reservas[i] == null){
                    this.reservas[i] = armazenarLivro;
                    quantidadeReservasRealizadas++;
                    return true;
                }
            }
        }
        System.out.println("Livro não disponivel!");
        return false;
    }

    @Override
    public EnumDisponiblidadeLivro verificarDisponibilidade(String codigoLivro) {
        if (this.quantidadeLivrosInseridos == 0) {
            System.out.println("Não tem livros no acervo!");
            return null;
        }
        for (int i = 0; i < this.acervo.length; i++){
            if (this.acervo[i] != null){
                if (this.acervo[i].getCodigo().equals(codigoLivro)){
                    return this.acervo[i].getDisponibilidade();
                }
            }
        }
        System.out.println("Livro não encontrado!");
        return null;

    }

    public int getQuantidadeLivrosInseridos() {
        return quantidadeLivrosInseridos;
    }

    public int getQuantidadeEmprestimosRealizados() {
        return quantidadeEmprestimosRealizados;
    }

    public int getQuantidadeReservasRealizadas() {
        return quantidadeReservasRealizadas;
    }

    @Override
    public String toString() {
        return "Biblioteca{" +
                "acervo=" + Arrays.toString(acervo) +
                ", quantidadeLivrosInseridos=" + quantidadeLivrosInseridos +
                ", emprestimos=" + Arrays.toString(emprestimos) +
                ", quantidadeEmprestimosRealizados=" + quantidadeEmprestimosRealizados +
                ", reservas=" + Arrays.toString(reservas) +
                ", quantidadeReservasRealizadas=" + quantidadeReservasRealizadas +
                '}';
    }
}
