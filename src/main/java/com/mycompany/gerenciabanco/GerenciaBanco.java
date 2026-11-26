package com.mycompany.gerenciabanco;

import java.util.Scanner;

public class GerenciaBanco {

    private static final Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Bem-vindo ao Gerenciador Bancário ===");

        ContaBancaria conta = cadastrarCliente();
        int opcao;

        do {
            exibirMenu();
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    System.out.printf("Saldo atual: R$ %.2f%n", conta.getSaldo());
                    break;
                case 2:
                    double deposito = lerValor("Valor do depósito: R$ ");
                    if (conta.depositar(deposito)) {
                        System.out.printf("Depósito realizado. Novo saldo: R$ %.2f%n", conta.getSaldo());
                    } else {
                        System.out.println("Valor inválido. Informe um valor maior que zero.");
                    }
                    break;
                case 3:
                    double saque = lerValor("Valor do saque: R$ ");
                    if (conta.sacar(saque)) {
                        System.out.printf("Saque realizado. Novo saldo: R$ %.2f%n", conta.getSaldo());
                    } else {
                        System.out.println(
                                "Saque não realizado. Informe um valor maior que zero e que não ultrapasse o saldo.");
                    }
                    break;
                case 0:
                    System.out.println("\nObrigado por usar o Gerenciador Bancário, "
                            + conta.getNome() + "! Até logo.");
                    break;
                default:
                    System.out.println("Opção inválida. Escolha uma das opções do menu.");
            }
        } while (opcao != 0);

        entrada.close();
    }

    private static ContaBancaria cadastrarCliente() {
        String nome = lerTextoObrigatorio("Nome: ");
        String sobrenome = lerTextoObrigatorio("Sobrenome: ");
        String cpf;
        while (true) {
            System.out.print("CPF (somente números ou 000.000.000-00): ");
            cpf = entrada.nextLine().replaceAll("\\D", "");
            if (cpfValido(cpf)) {
                break;
            }
            System.out.println("CPF inválido. Verifique os 11 dígitos e tente novamente.");
        }

        ContaBancaria conta = new ContaBancaria(nome, sobrenome, cpf);
        System.out.println("\nCliente: " + conta.getNome() + " " + conta.getSobrenome()
                + " | CPF: " + conta.getCpfFormatado());
        return conta;
    }

    private static void exibirMenu() {
        System.out.println("\n----------- MENU -----------");
        System.out.println("1 - Consultar saldo");
        System.out.println("2 - Depositar");
        System.out.println("3 - Sacar");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao() {
        try {
            return Integer.parseInt(entrada.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static double lerValor(String mensagem) {
        System.out.print(mensagem);
        String texto = entrada.nextLine().trim().replace(',', '.');
        try {
            return Double.parseDouble(texto);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static String lerTextoObrigatorio(String mensagem) {
        String texto;
        do {
            System.out.print(mensagem);
            texto = entrada.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("Este campo é obrigatório.");
            }
        } while (texto.isEmpty());
        return texto;
    }

    private static boolean cpfValido(String cpf) {
        if (cpf.length() != 11 || cpf.matches("(\\d)\\1{10}")) {
            return false;
        }
        for (int t = 9; t <= 10; t++) {
            int soma = 0;
            for (int i = 0; i < t; i++) {
                soma += (cpf.charAt(i) - '0') * (t + 1 - i);
            }
            int digito = (soma * 10) % 11 % 10;
            if (digito != cpf.charAt(t) - '0') {
                return false;
            }
        }
        return true;
    }
}

class ContaBancaria {

    private final String nome;
    private final String sobrenome;
    private final String cpf;
    private double saldo;

    public ContaBancaria(String nome, String sobrenome, String cpf) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.cpf = cpf;
        this.saldo = 0.0;
    }

    public String getNome() {
        return nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public String getCpf() {
        return cpf;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean depositar(double valor) {
        if (valor <= 0) {
            return false;
        }
        saldo += valor;
        return true;
    }

    public boolean sacar(double valor) {
        if (valor <= 0 || valor > saldo) {
            return false;
        }
        saldo -= valor;
        return true;
    }

    public String getCpfFormatado() {
        return cpf.substring(0, 3) + "." + cpf.substring(3, 6) + "."
                + cpf.substring(6, 9) + "-" + cpf.substring(9);
    }
}
