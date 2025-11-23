package com.fiap.worksafe.service;

import com.fiap.worksafe.model.User;
import com.fiap.worksafe.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createUser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email já cadastrado: " + user.getEmail());
        }

        if (user.getWorkMode() != null) {
            String mode = user.getWorkMode().toLowerCase();
            if (!mode.equals("remote") && !mode.equals("hybrid") && !mode.equals("office")) {
                throw new RuntimeException("Modo de trabalho inválido. Use: remote, hybrid ou office");
            }
        }

        System.out.println("Criando novo usuário: " + user.getName());
        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        System.out.println("Buscando todos os usuários...");
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<User> getUserById(Long id) {
        System.out.println("Buscando usuário com ID: " + id);
        return userRepository.findById(id);
    }

    public User updateUser(Long id, User userDetails) {
        System.out.println("Atualizando usuário ID: " + id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com ID: " + id));

        if (!user.getEmail().equals(userDetails.getEmail())) {
            if (userRepository.existsByEmail(userDetails.getEmail())) {
                throw new RuntimeException("Email já está em uso: " + userDetails.getEmail());
            }
        }

        user.setName(userDetails.getName());
        user.setEmail(userDetails.getEmail());
        user.setPosition(userDetails.getPosition());
        user.setWorkMode(userDetails.getWorkMode());
        user.setDepartment(userDetails.getDepartment());
        user.setPhone(userDetails.getPhone());

        if (userDetails.getActive() != null) {
            user.setActive(userDetails.getActive());
        }

        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        System.out.println("Deletando usuário ID: " + id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com ID: " + id));

        userRepository.delete(user);
        System.out.println("Usuário deletado com sucesso!");
    }

    public User deactivateUser(Long id) {
        System.out.println("Desativando usuário ID: " + id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com ID: " + id));

        user.setActive(false);
        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public List<User> getActiveUsers() {
        return userRepository.findByActiveTrue();
    }

    @Transactional(readOnly = true)
    public List<User> getUsersByWorkMode(String workMode) {
        return userRepository.findByWorkMode(workMode);
    }

    @Transactional(readOnly = true)
    public List<User> searchUsersByName(String name) {
        return userRepository.searchByName(name);
    }
}
