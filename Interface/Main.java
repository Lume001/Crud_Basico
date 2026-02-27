package Exercicios.CrudJavaPuroSimplificado.Interface;

import Exercicios.CrudJavaPuroSimplificado.Service.UserService;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserService us = new UserService();

        System.out.println("Quantos usuários você deseja cadastrar?");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Insira um id: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Insira um nome: ");
            String name = sc.nextLine();
            System.out.println("Insira a idade");
            int idade = sc.nextInt();
            sc.nextLine();
            System.out.println("Insira um email: ");
            String email = sc.nextLine();

            us.criar(id, name, idade, email);
        }
        while (true) {
            System.out.println("Selecione a opção desejada: \n" +
                    "1 - criar\n" +
                    "2 - listar\n" +
                    "3 - atualizar\n" +
                    "4 - remover\n" +
                    "5 - sair");
            int n1 = sc.nextInt();

            switch (n1) {
                case 1:
                    System.out.println("Insira um id: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Insira um nome: ");
                    String name = sc.nextLine();
                    System.out.println("Insira a idade");
                    int idade = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Insira um email: ");
                    String email = sc.nextLine();

                    us.criar(id, name, idade, email);
                    break;
                case 2:
                    us.listar();
                    break;
                case 3:
                    System.out.println("O que você deseja atualizar, nome ou email? \n" +
                            "1 - nome\n" +
                            "2 - email");
                    int ne = sc.nextInt();
                    if (ne == 1) {
                        System.out.println("Insira o id que deseja atualizar: ");
                        int idtt = sc.nextInt();
                        System.out.println("Insira um novo nome: ");
                        sc.nextLine();
                        String nomeAtt = sc.nextLine();
                        us.atualizarNome(idtt, nomeAtt);
                        System.out.println("Nome atualizado com sucesso!");
                        break;
                    } else if (ne == 2) {
                        System.out.println("Insira o id que deseja atualizar: ");
                        int idtt = sc.nextInt();
                        System.out.println("Insira um novo email: ");
                        sc.nextLine();
                        String emailAtt = sc.nextLine();
                        us.atualizarEmail(idtt, emailAtt);
                        System.out.println("Email atualizado com sucesso!");
                        break;
                    }
                    else{
                        System.out.println("Insira uma opção valida!");
                        break;
                    }
                case 4:
                    System.out.println("Insira um id: ");
                    int del = sc.nextInt();
                    us.deletar(del);
                    System.out.println("Usuário removido com sucesso");
                    break;

                case 5:
                    System.out.println("Até breve!");
                    sc.close();
                    return;
            }
        }
    }
}
