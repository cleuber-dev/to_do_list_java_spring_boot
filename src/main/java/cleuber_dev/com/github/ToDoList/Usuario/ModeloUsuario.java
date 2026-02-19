package cleuber_dev.com.github.ToDoList.Usuario;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Data // Define todos os get e set para todos os atributos(código limpo)
@Entity(name = "tab_usuario") // Criação da tabela usuario
public class ModeloUsuario {

    @Id // id chave primária
    @GeneratedValue(generator = "UUID") // Auto incremento id
    private UUID id;

    @Column(unique = true)  //username é valor único
    private String username;
    private String name;
    private String password;   

    @CreationTimestamp // Informação de quando foi criado a tabela
    private LocalDateTime createdAt;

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


    





