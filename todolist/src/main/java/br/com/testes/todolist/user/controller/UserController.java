package br.com.testes.todolist.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import at.favre.lib.crypto.bcrypt.BCrypt;
import br.com.testes.todolist.user.model.UserModel;
import br.com.testes.todolist.user.repository.UserRepository;

@RestController
@RequestMapping("/users")
public class UserController {
    
    private final UserRepository userRepository;


    public UserController(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @PostMapping("/")
    public ResponseEntity createUser(@RequestBody UserModel userModel){

      var user = this.userRepository.findByUsername(userModel.getUsername());

      if (user != null){
        System.out.println("Usuário já existe");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Usuário já existe");
      }

      var passwordHash = BCrypt.withDefaults().hashToString(12, userModel.getPassword().toCharArray());
      userModel.setPassword(passwordHash);

      var userCreated = this.userRepository.save(userModel);
       return ResponseEntity.status(HttpStatus.CREATED).body(userCreated);
    }
}
