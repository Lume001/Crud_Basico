package Exercicios.CrudJavaPuroSimplificado;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static List <User>users = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void main(String[] args) {
        System.out.println("Quantos usuários deseja cadastrar?");
        int qnt = sc.nextInt();

        for(int i =0; i<qnt; i++){
            System.out.println("Dados do #"+(i+1)+" usuário: ");
            System.out.println("insira um id: ");
            Integer id = sc.nextInt();
            System.out.println("Insira um nome: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.println("Insira uma idade: ");
            Integer idade = sc.nextInt();
            System.out.println("Insira um email");
            sc.nextLine();
            String email = sc.nextLine();

            users.add(new User(id, name, idade, email));
        }
        while(true) {
        System.out.println("Defina qual a operação que deseja fazer: \n" +
                "1 - cadastrar \n" +
                "2 - listar\n" +
                "3 - atualizar \n" +
                "4 - apagar \n" +
                "5 - sair");
        int n = sc.nextInt();

            switch (n) {
                case 1:
                    System.out.println("insira um id: ");
                    Integer id = sc.nextInt();
                    System.out.println("Insira um nome: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.println("Insira uma idade: ");
                    Integer idade = sc.nextInt();
                    System.out.println("Insira um email");
                    sc.nextLine();
                    String email = sc.nextLine();

                    Main.criar(id, name, idade, email);
                    System.out.println("Usuário cadastrado com sucesso!");
                    break;
                case 2:
                    Main.listar();
                    break;
                case 3:
                    Main.atualizar();
                    break;
                case 4:
                    Main.deletar();
                    break;
                case 5:
                    System.out.println("até breve!");
                    return;
                default:
                    System.out.println("Insira um numero correto!");
            }
        }
    }
    public static void criar(Integer id, String name, Integer idade, String email){
        users.add(new User(id, name, idade, email));

    }
    public static void listar(){
        for (User user : users){
            System.out.println(user);
        }
    }
    public static void atualizar(){
        System.out.println("Insira seu id para fazer a atualização: ");
        Integer idProcurado = sc.nextInt();

        System.out.println("o que você deseja atualizar?\n" +
                "1 - nome\n" +
                "2 - email");
        int att = sc.nextInt();

        for (User user: users){
            if(user.getId().equals(idProcurado)){
                switch(att){
                    case 1:
                        System.out.println("Insira o novo nome: ");
                        sc.nextLine();
                        String nameAtt = sc.nextLine();
                        user.setName(nameAtt);
                        System.out.println("Atualizado! novo nome do id: "+user.getId()+" é: "+user.getName());
                        break;
                    case 2:
                        System.out.println("Insira o novo email");
                        sc.nextLine();
                        String emailAtt = sc.nextLine();
                        user.setEmail(emailAtt);
                        System.out.println("Atualizado! novo email do id: "+user.getId()+" é: "+user.getEmail());
                        break;
                    default:
                        System.out.println("Insira um numero correto!");
                }
            }
        }
    }
    public static void deletar(){
        System.out.println("Insira o id que deseja apagar: ");
        int del = sc.nextInt();

        for(User user: users){
            if(user.getId().equals(del)){
                users.remove(user);
                System.out.println("Usuário removido com sucesso!");
            }
        }
    }
}
