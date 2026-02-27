package Exercicios.CrudJavaPuroSimplificado.Model;

public class User {
    private Integer id;
    private String name;
    private Integer idade;
    private String email;

    public User (){

    }
    public User(Integer id, String name, Integer idade, String email) {
        this.id = id;
        this.name = name;
        this.idade = idade;
        this.email = email;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getIdade() {
        return idade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    @Override
    public String toString() {
        return
                "id: " + id +"\n"+
                "name:'" + name + '\n' +
                "idade:" + idade +
                " email:'" + email;
    }
}
