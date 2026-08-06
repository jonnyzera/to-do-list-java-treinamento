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

    private final TaskController taskController;
    @Autowired
    private UserRepository userRepository;

    FilterTaskAuth(TaskController taskController) {
        this.taskController = taskController;
    }
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

                // Autenticação e autorização do usuário
                var authorization = request.getHeader("Authorization");
                  

                var autoEncoded = authorization.substring("Basic".length()).trim() ;
                    
                byte[] autoDecode = Base64.getDecoder().decode(autoEncoded);
                
                var autoString = new String(autoDecode);

                String[] credentials = autoString.split(":");
                String username = credentials[0];
                String password = credentials[1];

                System.out.println(username);
                System.out.println(password);
                
                // Validar usuário
                var user = this.userRepository.findByUsername(username);
                if (user == null) {
                // Se o usuário não existe, retorna 401 e encerra a requisição
                response.sendError(401);
                } else {
                    BCrypt.verifyer().verify(autoDecode, null)
                    filterChain.doFilter(request, response);
                }
    }

}