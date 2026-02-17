package cleuber_dev.com.github.ToDoList.Usuario;

import lombok.Data;

@Data // Define todos os get e set para todos os atributos(código limpo)
public class ModeloUsuario {
    private String username;
    private String name;
    private String password;   

}

/*  
    Métodos
    get -> busca valor do atributo
    set -> insere valor do atributo


    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }
*/


    





