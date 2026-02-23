package cleuber_dev.com.github.ToDoList.Tarefas;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/tarefas")
public class TarefasController {

    @Autowired
    private ITarefasRepositorio tarefasRepositorio;

    @PostMapping("/")
    public ResponseEntity create(@RequestBody ModeloTarefa modeloTarefa, HttpServletRequest request) {

       var idUsuario =  request.getAttribute("idUsuario"); 
       modeloTarefa.setIdUsuario((UUID) idUsuario); 

       var atualData = LocalDateTime.now();
       if (atualData.isAfter(modeloTarefa.getStartAt())||atualData.isAfter(modeloTarefa.getEndAt()) ) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("A data não procede");
        
       }
       if (modeloTarefa.getStartAt().isAfter(modeloTarefa.getEndAt())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("A data início é maior que a de término");
        
       }

       var tarefa =  this.tarefasRepositorio.save(modeloTarefa);
       return ResponseEntity.status(HttpStatus.OK).body(tarefa);

    }

    @GetMapping("/")
    public List<ModeloTarefa> lista(HttpServletRequest request){
         var idUsuario =  request.getAttribute("idUsuario"); 
         var tarefas =  this.tarefasRepositorio.findByIdUsuario((UUID) idUsuario);
         return tarefas;
    }
    
}
