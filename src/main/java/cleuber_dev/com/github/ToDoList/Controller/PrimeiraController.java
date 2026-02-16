package cleuber_dev.com.github.ToDoList.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;



@RestController // Responsável por construir API
@RequestMapping("/primeiraRota") // Estruturar a rota -> http://localhost:8080/primeiraRota/

public class PrimeiraController { // Classe
    /*
    ***** Métodos de acesso HTTP *****
    GET - Busca uma inforrmação
    POST - Adiciona um informação
    PUT - Altera uma informação
    DELETE - Remove uma informação
    PATCH - Altera apenas uma parte da informação
     */
    @GetMapping("/")
    
    public String primeiraMensagem(){ // Método de uma classe
        return "Funciona!";
    }
    
}
