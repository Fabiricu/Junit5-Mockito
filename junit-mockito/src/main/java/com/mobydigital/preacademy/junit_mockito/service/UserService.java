package com.mobydigital.preacademy.junit_mockito.service;

import com.mobydigital.preacademy.junit_mockito.dto.PostDto;
import com.mobydigital.preacademy.junit_mockito.dto.UserDto;
import com.mobydigital.preacademy.junit_mockito.repository.PostRepository;
import com.mobydigital.preacademy.junit_mockito.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;  // atributos
    private final PostRepository postRepository;  // atributos

    public UserService(UserRepository userRepository, PostRepository postRepository) { // constructor con argumentos
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    // metodos publicos -- Implementar tests unitarios para los métodos del service (getAllUsers, getUserById, getPostsByUser).

    public List<UserDto> getAllUsers() {
        return userRepository.findAllUsers();
    }

    public UserDto getUserById(Long id) {
        return userRepository.findUserById(id);
    }

    public List<PostDto> getPostsByUser(Long userId) {
        return postRepository.findPostsByUser(userId);
    }
}
