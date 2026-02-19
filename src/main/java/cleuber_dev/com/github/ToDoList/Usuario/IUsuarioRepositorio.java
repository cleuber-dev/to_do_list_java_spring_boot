package cleuber_dev.com.github.ToDoList.Usuario;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface IUsuarioRepositorio extends JpaRepository<ModeloUsuario,UUID>{
    ModeloUsuario findByUsername(String username);
}
