package br.com.testes.todolist.user.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.testes.todolist.user.model.UserModel;

public interface UserRepository extends JpaRepository<UserModel, UUID>{
    UserModel findByUsername(String username);
}
