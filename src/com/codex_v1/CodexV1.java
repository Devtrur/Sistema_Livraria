package com.codex_v1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class CodexV1 {

    private static Scanner scanner = new Scanner(System.in);
    private static Biblioteca biblioteca = new Biblioteca();

    public static void main(String[] args) {
        System.out.println("BEM-VINDO AO CODEX!");

        boolean continuar = true;

        while (continuar) {
            continuar = exibirMenuPrincipal();
        }
        System.out.println("Obrigado por utilizar nosso sistema!");
        System.out.println("Até logo e boa leitura");
        scanner.close();
    }

    private static boolean exibirMenuPrincipal() {
        System.out.println("========== MENU PRINCIPAL ==========");
        System.out.println("1. Ver livros disponíveis");
        System.out.println("2. Ver todos os livros");
        System.out.println("3. Realizar empréstimo");
        System.out.println("4. Cadastrar novo livro");
        System.out.println("5. Buscar livro por título");
        System.out.println("6. Buscar livro por autor");
        System.out.println("7. Ver empréstimos ativos");
        System.out.println("0. Sair");
        System.out.println("====================================");
        System.out.print("Escolha uma opção: ");

        int opcao = lerOpcao();

        switch (opcao) {
            case 1:
                biblioteca.listarLivrosDisponiveis();
                break;
            case 2:
                biblioteca.listarTodosLivros();
                break;
            case 3:
                realizarEmprestimo();
                break;
            case 4:
                cadastrarNovoLivro();
                break;
            case 5:
                buscarPorTitulo();
                break;
            case 6:
                buscarPorAutor();
                break;
            case 7:
                biblioteca.listarEmprestimos();
                break;
            case 0:
                return false;
            default:
                System.out.println("Opção inválida! Tente novamente.");
        }

        return true;
    }

    private static void realizarEmprestimo() {
        biblioteca.listarLivrosDisponiveis();

        System.out.print("Digite o ID do livro que deseja emprestar (0 para cancelar): ");
        int idLivro = lerOpcao();

        if (idLivro == 0) {
            System.out.println("Operação cancelada.");
            return;
        }

        scanner.nextLine();
        System.out.print("Digite seu nome: ");
        String nomeCliente = scanner.nextLine().trim();

        if (nomeCliente.isEmpty()) {
            System.out.println("Nome inválido!");
            return;
        }

        biblioteca.realizarEmprestimo(idLivro, nomeCliente);
        System.out.println();
    }

    private static void cadastrarNovoLivro() {
        scanner.nextLine();

        System.out.println("========== CADASTRAR NOVO LIVRO ==========");
        System.out.print("Título do livro: ");
        String titulo = scanner.nextLine().trim();

        if (titulo.isEmpty()) {
            System.out.println("Título inválido!");
            return;
        }

        System.out.print("Nome do autor: ");
        String nomeAutor = scanner.nextLine().trim();

        if (nomeAutor.isEmpty()) {
            System.out.println("Nome do autor inválido!");
            return;
        }

        System.out.print("Data de nascimento do autor (dd/MM/yyyy): ");
        String dataStr = scanner.nextLine().trim();

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate dataNascimento = LocalDate.parse(dataStr, formatter);

            biblioteca.cadastrarLivro(titulo, nomeAutor, dataNascimento);
        } catch (DateTimeParseException e) {
            System.out.println("Data inválida! Use o formato dd/MM/yyyy");
        }

        System.out.println();
    }

    private static void buscarPorTitulo() {
        scanner.nextLine();
        System.out.print("Digite o título ou parte do título: ");
        String titulo = scanner.nextLine().trim();

        if (!titulo.isEmpty()) {
            biblioteca.buscarLivrosPorTitulo(titulo);
        } else {
            System.out.println("Título inválido!");
        }
    }

    private static void buscarPorAutor() {
        scanner.nextLine();
        System.out.print("Digite o nome do autor ou parte do nome: ");
        String autor = scanner.nextLine().trim();

        if (!autor.isEmpty()) {
            biblioteca.buscarLivrosPorAutor(autor);
        } else {
            System.out.println("Nome inválido!");
        }
    }

    private static int lerOpcao() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }
}
