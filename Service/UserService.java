package Exercicios.CrudJavaPuroSimplificado.Service;

import Exercicios.CrudJavaPuroSimplificado.Model.User;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    List<User> users = new ArrayList<>();

    public void criar(Integer id, String name, Integer idade, String email){
        users.add(new User(id,name,idade,email));
    }
    public void listar(){
        for(User user: users){
            System.out.println(user);
        }
    }
    public void atualizarNome(int idProcurado, String nome){
        for(User user: users){
            if(user.getId().equals(idProcurado)){
                user.setName(nome);
                }
            }
        }
    public void atualizarEmail(int idProcurado, String email){
        for(User user: users){
            if(user.getId().equals(idProcurado)){
                user.setEmail(email);
            }
        }
    }
    public void deletar(int idProcurado){
        for(User user: users){
            if(user.getId().equals(idProcurado)){
                users.remove(user);
            }
        }
    }
}
