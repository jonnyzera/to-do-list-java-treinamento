package br.com.testes.todolist.task.filter;

import br.com.testes.todolist.task.controller.TaskController;
import br.com.testes.todolist.user.repository.UserRepository;

import java.io.IOException;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import at.favre.lib.crypto.bcrypt.BCrypt;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class FilterTaskAuth extends OncePerRequestFilter {

    @Autowired
    private UserRepository userRepository;

    private final TaskController taskController;

    FilterTaskAuth(TaskController taskController) {
        this.taskController = taskController;
    }
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

                var servletPath = request.getServletPath();

                // Garante que intercepta qualquer requisição que começe com /tasks
                if(servletPath.equals("/tasks")){

                // Obtém o cabeçalho Authorization da requisição
                var authorization = request.getHeader("Authorization");
                  

                var autoEncoded = authorization.substring("Basic".length()).trim() ;
                    
                byte[] autoDecode = Base64.getDecoder().decode(autoEncoded);
                
                var autoString = new String(autoDecode);

                String[] credentials = autoString.split(":");
                String username = credentials[0];
                String password = credentials[1];
                
                // Validar usuário
                var user = this.userRepository.findByUsername(username);
                if (user == null) {
                
                // Se o usuário não existe, retorna 401 e encerra a requisição
                response.sendError(401);
                } else {

                    // Validar senha
                    var passwordVerify = BCrypt.verifyer().verify(password.toCharArray(), user.getPassword());
                    if(passwordVerify.verified){    
                    // Adiciona o id do usuário no atributo da requisição
                    request.setAttribute("idUser", user.getId());
                    filterChain.doFilter(request, response);
                    }else{
                        
                        // Se a senha não é válida, retorna 401 e encerra a requisição
                        response.sendError(401, "Senha inválida");
                    }
                    }
                } else{
                    filterChain.doFilter(request, response);
                }
    }
}