package com.fiap.worksafe.controller;

import com.fiap.worksafe.model.User;
import com.fiap.worksafe.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {


    @Autowired
    private UserService userService;


    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody User user) {
        try {
            System.out.println("=== CREATE: Recebendo requisição para criar usuário ===");
            System.out.println("Dados recebidos: " + user);

            User createdUser = userService.createUser(user);

            System.out.println("Usuário criado com sucesso! ID: " + createdUser.getId());

            return new ResponseEntity<>(createdUser, HttpStatus.CREATED);

        } catch (RuntimeException e) {
            System.err.println("Erro ao criar usuário: " + e.getMessage());

            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());

            return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
        }
    }


    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        System.out.println("=== READ ALL: Buscando todos os usuários ===");

        List<User> users = userService.getAllUsers();

        System.out.println("Total de usuários encontrados: " + users.size());

        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {

        System.out.println("=== READ BY ID: Buscando usuário ID " + id + " ===");

        var optionalUser = userService.getUserById(id);

        if (optionalUser.isEmpty()) {
            System.err.println("Usuário não encontrado com ID: " + id);

            Map<String, String> error = new HashMap<>();
            error.put("error", "Usuário não encontrado com ID: " + id);

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }

        User user = optionalUser.get();
        System.out.println("Usuário encontrado: " + user.getName());
        return ResponseEntity.ok(user);
    }



    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id,
                                        @Valid @RequestBody User userDetails) {
        try {
            System.out.println("=== UPDATE: Atualizando usuário ID " + id + " ===");
            System.out.println("Novos dados: " + userDetails);

            User updatedUser = userService.updateUser(id, userDetails);

            System.out.println("Usuário atualizado com sucesso!");

            return ResponseEntity.ok(updatedUser);

        } catch (RuntimeException e) {
            System.err.println("Erro ao atualizar usuário: " + e.getMessage());

            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());

            HttpStatus status = e.getMessage().contains("não encontrado")
                    ? HttpStatus.NOT_FOUND
                    : HttpStatus.BAD_REQUEST;

            return new ResponseEntity<>(error, status);
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            System.out.println("=== DELETE: Deletando usuário ID " + id + " ===");

            userService.deleteUser(id);

            System.out.println("Usuário deletado com sucesso!");

            Map<String, String> response = new HashMap<>();
            response.put("message", "Usuário deletado com sucesso");

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            System.err.println("Erro ao deletar usuário: " + e.getMessage());

            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());

            return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
        }
    }


    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<?> deactivateUser(@PathVariable Long id) {
        try {
            System.out.println("=== DEACTIVATE: Desativando usuário ID " + id + " ===");

            User user = userService.deactivateUser(id);

            return ResponseEntity.ok(user);

        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());

            return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
        }
    }


    @GetMapping("/active")
    public ResponseEntity<List<User>> getActiveUsers() {
        System.out.println("=== Buscando usuários ativos ===");

        List<User> users = userService.getActiveUsers();

        return ResponseEntity.ok(users);
    }


    @GetMapping("/workmode/{mode}")
    public ResponseEntity<List<User>> getUsersByWorkMode(@PathVariable String mode) {
        System.out.println("=== Buscando usuários com work mode: " + mode + " ===");

        List<User> users = userService.getUsersByWorkMode(mode);

        return ResponseEntity.ok(users);
    }


    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsers(@RequestParam String name) {
        System.out.println("=== Buscando usuários com nome contendo: " + name + " ===");

        List<User> users = userService.searchUsersByName(name);

        return ResponseEntity.ok(users);
    }


    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("service", "WorkSafe User API");
        health.put("timestamp", java.time.LocalDateTime.now().toString());

        return ResponseEntity.ok(health);
    }
}
