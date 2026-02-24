package cleuber_dev.com.github.ToDoList.Filtro;

import java.io.IOException;
import java.util.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import at.favre.lib.crypto.bcrypt.BCrypt;
import cleuber_dev.com.github.ToDoList.Usuario.IUsuarioRepositorio;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class FiltroTarefa extends OncePerRequestFilter {

    @Autowired IUsuarioRepositorio usuarioRepositorio;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

                var serletPatch = request.getServletPath();

                if (serletPatch.startsWith("/tarefas/")) {
                    // verificar autenticação
                    var autorizacao = request.getHeader("Authorization"); 
                    var authEncoded = autorizacao.substring("Basic".length()).trim();

                    byte[] authDecode = Base64.getDecoder().decode(authEncoded);

                    var authString = new String(authDecode);
                    String[] credentials = authString.split(":");
                    String username = credentials[0];
                    String password = credentials[1];
                    System.out.println("Authorization");
                    System.out.println(username);
                    System.out.println(password);

                    // Validar usuário
                    var usuario = this.usuarioRepositorio.findByUsername(username);
                    
                    if (usuario == null){
                        response.sendError(401, "Usuário não autorizado!");
                    }
                    else{
                        // Validar senha
                        var senha =  BCrypt.verifyer().verify(password.toCharArray(), usuario.getPassword());
                        if (senha.verified) {
                            request.setAttribute("idUsuario",usuario.getId());
                            filterChain.doFilter(request, response);   
                        }
                        else{
                            response.sendError(401, "Senha incorreta!");
                        }
                    }

                } 
                else{
                    filterChain.doFilter(request, response);
                }  

                
    }
    
}
