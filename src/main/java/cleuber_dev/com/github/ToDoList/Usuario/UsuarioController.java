package cleuber_dev.com.github.ToDoList.Usuario;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;


/*
    ***** Modificadores de Classe *****
    Public
    Private
    Protected
 */

@RestController    
@RequestMapping("/usuarios")

public class UsuarioController {
    
    @PostMapping("/")
  
    public void create(@RequestBody ModeloUsuario modeloUsuario){ 
        System.out.println(modeloUsuario.getUsername()); // Dados do usuário
    }

    
}
