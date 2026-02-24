package cleuber_dev.com.github.ToDoList.Tarefas;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity(name = "tb_tarefa")
public class ModeloTarefa {

    @Id
    @GeneratedValue(generator = "UUID")
    private UUID id;
    private String description;
    @Column(length = 50) // máximo 50 caracteres para o título
    private String title;
    private LocalDateTime startAt;  // yyyy-mm-ddTHH:mm:ss
    private LocalDateTime endAt;
    @Column(length = 25)
    private String priority;
    private UUID idUsuario; // chave estrangeira
    
    @CreationTimestamp
    private LocalDateTime createdAt;
   
    public void setTitle(String title) throws Exception{
        if (title.length() > 50) {
            throw new Exception("O campo title possui mais de 50 caracteres");
        }
        this.title = title;
    }
   

}
