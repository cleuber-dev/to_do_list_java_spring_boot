package cleuber_dev.com.github.ToDoList.Tarefas;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface ITarefasRepositorio extends JpaRepository<ModeloTarefa,UUID> {
    List<ModeloTarefa> findByIdUsuario(UUID idUsuario);

    
} 
