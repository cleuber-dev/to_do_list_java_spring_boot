package cleuber_dev.com.github.ToDoList.Usuario;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import at.favre.lib.crypto.bcrypt.BCrypt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    @Autowired // Gerenciar o repositório
    private IUsuarioRepositorio usuarioRepositorio;
    
    @PostMapping("/")
  
    public ResponseEntity create(@RequestBody ModeloUsuario modeloUsuario){ 
        
        var usuario = this.usuarioRepositorio.findByUsername(modeloUsuario.getUsername());
        
        if(usuario != null){
            
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Usuário já cadastrado");
        }
        else{
            var senhacriptografada = BCrypt.withDefaults().hashToString(12, modeloUsuario.getPassword().toCharArray());
            modeloUsuario.setPassword(senhacriptografada);
            var usuarioCriado = this.usuarioRepositorio.save(modeloUsuario); // Salva dados no repositório
            return ResponseEntity.status(HttpStatus.CREATED).body(usuarioCriado);
        }
        
    }
  
}
