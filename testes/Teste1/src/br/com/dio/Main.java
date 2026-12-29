package br.com.dio;

import java.util.Scanner;


public class Main {


    private final static  String WELCOME_MESSAGE = "Olá, escreva seu nome: ";
    public static void main(String[] args) {
        try (var scanner = new Scanner(System.in)) {
            System.out.println(WELCOME_MESSAGE);
            var nome = scanner.next();
            System.out.println("Informe sua idade: ");
            var idade = scanner.nextInt();
            System.out.println("Olá " + nome + " você tem " + idade + " anos.");
        }
    }
}
