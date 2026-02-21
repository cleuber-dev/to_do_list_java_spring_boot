package cleuber_dev.com.github.ToDoList.Tarefas;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tarefas")
public class TarefasController {

    @Autowired
    private ITarefasRepositorio tarefasRepositorio;

    @PostMapping("/")
    public ModeloTarefa create(@RequestBody ModeloTarefa modeloTarefa) {

       var tarefa =  this.tarefasRepositorio.save(modeloTarefa);
       return tarefa;

    }
    
}
