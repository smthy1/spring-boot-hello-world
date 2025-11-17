package com.dev.smthy.my_app.service;

import com.dev.smthy.my_app.infrastructure.entity.User;
import com.dev.smthy.my_app.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String register(User user) {
        userRepository.saveAndFlush(user);
        return "Novo usuário registrado: " + user.getName();
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email não encontrado")
        );
    }

    public String deleteByEmail(String email) {
        userRepository.deleteByEmail(email);
        return "Deleted user: " + email.describeConstable().orElseThrow(
                () -> new RuntimeException("Email não encontrado")
        );
    }

    public String updateUserById(String id, User user) {
        User findUser = userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Usuário não encontrado")
        );

        User userUpdated = User.builder()
                .email(user.getEmail() != null ?
                        user.getEmail() : findUser.getEmail())
                .name(user.getName() != null ?
                        user.getName() : findUser.getName())
                .password(user.getPassword() != null ?
                        user.getPassword() : findUser.getPassword())
                .id(findUser.getId())
                .build();
        userRepository.saveAndFlush(userUpdated);
        return "Usuário atualizado";
    }
}
