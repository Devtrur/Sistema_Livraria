package com.codex_v1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Livro> livros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();
    private int proximoIdLivro = 1;
    private int proximoIdAutor = 1;
    private int proximoIdEmprestimo = 1;

    public Biblioteca(){
        carregarDadosIniciais();
    }

    private void carregarDadosIniciais(){
        Autor autor1 = new Autor(proximoIdAutor++, "Machado de Assis", LocalDate.of(1836, 6,21));
        Autor autor2 = new Autor(proximoIdAutor++, "Clarice Lispector", LocalDate.of(1836, 6,21));
        Autor autor3 = new Autor(proximoIdAutor++, "Jorge Amado", LocalDate.of(1836, 6,21));
        Autor autor4 = new Autor(proximoIdAutor++, "Carlos Drummond de Andrade", LocalDate.of(1836, 6,21));
        Autor autor5 = new Autor(proximoIdAutor++, "Guimarães Rosa", LocalDate.of(1836, 6,21));
        Autor autor6 = new Autor(proximoIdAutor++, "Wes Oliveira", LocalDate.of(1836, 6,21));

        autores.add(autor1);
        autores.add(autor2);
        autores.add(autor3);
        autores.add(autor4);
        autores.add(autor5);
        autores.add(autor6);

        livros.add(new Livro (proximoIdLivro++, "Dom Casurro",  autor1));
        livros.add(new Livro (proximoIdLivro++, "Memórias Póstuma de Brás Cubas",  autor1));
        livros.add(new Livro (proximoIdLivro++, "A Hora da Estrela",  autor2));
        livros.add(new Livro (proximoIdLivro++, "A Paixão Segundo G.H.",  autor2));
        livros.add(new Livro (proximoIdLivro++, "Capitães da Areia",  autor3));
        livros.add(new Livro (proximoIdLivro++, "Gabriela, Cravo e Canela", autor3));
        livros.add(new Livro (proximoIdLivro++, "Sentimento do Mundo", autor4));
        livros.add(new Livro (proximoIdLivro++, "Grande Sertão: Veredas", autor5));
        livros.add(new Livro (proximoIdLivro++, "Codigo Limpo", autor6));
    }

    public void listarLivrosDisponiveis(){
        System.out.println("========= Livros Disponiveis =========");
        boolean temDisponivel = false;

        for (Livro livro : livros) {
            if (livro.isDisponivel()) {
                System.out.println(livro);
                temDisponivel = true;
            }
        }
        if (!temDisponivel) {
            System.out.println("Não há livros disponíveis no momento.");
        }
        System.out.println("=========================================");
    }
    public void listarTodosLivros(){
        System.out.printf("========= Livros Disponiveis =========");
        for (Livro livro : livros) {
            System.out.println(livro);
        }
        System.out.println("======================================");
    }
    public Livro buscarLivroPorId(int id){
        for (Livro livro : livros) {
            if (livro.getId() == id){
                return livro;
            }
        }
        return null;
    }
    public boolean realizarEmprestimo(int idLivro, String nomeCliente){
        Livro livro = buscarLivroPorId(idLivro);
        if (livro != null){
            System.out.println("Livro não encontrado!");
            return false;
        }
        if (!livro.isDisponivel()){
            System.out.println("Este livro já está emprestado!");
            return false;
        }
        livro.setDisponivel(false);
        Emprestimo emprestimo = new Emprestimo(proximoIdEmprestimo++, nomeCliente, livro);
        emprestimos.add(emprestimo);

        System.out.println("Emprestimo realizado com sucesso!");
        System.out.println("Livro: " + livro);
        System.out.println("Cliente: " + nomeCliente);
        System.out.println("Data: " + emprestimo.getDataEmprestimo().atStartOfDay().toLocalDate());
        return true;
    }

    public void cadastrarLivro(String titulo, String nomeAutor, LocalDate dataNascimento){
        Autor autor = buscarOuCriarAutor(nomeAutor, dataNascimento);
        Livro novoLivro = new Livro(proximoIdLivro++, titulo, autor);
        livros.add(novoLivro);

        System.out.println("Livro cadastrado com sucesso!");
        System.out.println(novoLivro);
    }
    private Autor buscarOuCriarAutor(String nome, LocalDate dataNascimento){
        for(Autor autor: autores){
            if (autor.getNome().equalsIgnoreCase(nome)){
                return autor;
            }
        }
        Autor novoAutor = new Autor(proximoIdAutor, nome, dataNascimento);
        autores.add(novoAutor);
        return novoAutor;
    }

    public void buscarLivrosPorTitulo(String titulo){
        System.out.println("========= RESULTADO DA BUSCA =========");
        boolean encontrou = false;
        for (Livro livro : livros) {
            if (livro.getTitulo().toLowerCase().contains(titulo.toLowerCase())){
                System.out.println(livro);
                encontrou = true;
            }
        }
        if (!encontrou){
            System.out.println("Nenhum livro encontrado com este titulo!");
        }
        System.out.println("============================================");
    }

    public void buscarLivrosPorAutor(String autor){
        System.out.println("========= RESULTADO DA BUSCA =========");
        boolean encontrou = false;

        for (Livro livro : livros) {
            if (livro.getAutor().getNome().toLowerCase().contains(autor.toLowerCase())){
                System.out.println(livro);
                encontrou = true;
            }
        }
        if (!encontrou){
            System.out.println("Nenhum livro encontrado com este titulo!");
        }
        System.out.println("============================================");
    }
    public void listarEmprestimos(){
        System.out.println("========= Empréstimos Ativos =========");
        boolean temEmprestimos = false;

        for (Emprestimo emprestimo : emprestimos){
            if (!emprestimo.isDevolvido()){
                System.out.printf("ID: %d | %s - Cliente: %s | Data: %s\n",
                        emprestimo.getId(),
                        emprestimo.getLivro().getTitulo(),
                        emprestimo.getCliente(),
                        emprestimo.getDataEmprestimo().atStartOfDay().toLocalDate());
                temEmprestimos = true;
            }
        }
        if (!temEmprestimos){
            System.out.println("Não há empréstimos ativos no momento.");
        }
        System.out.println("=========================================");
    }

}

