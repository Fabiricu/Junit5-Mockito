package com.mobydigital.preacademy.junit_mockito.service;


import com.mobydigital.preacademy.junit_mockito.dto.PostDto;
import com.mobydigital.preacademy.junit_mockito.dto.UserDto;
import com.mobydigital.preacademy.junit_mockito.repository.PostRepository;
import com.mobydigital.preacademy.junit_mockito.repository.UserRepository;
import jdk.jfr.Enabled;
import org.apache.catalina.User;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.internal.matchers.Any;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    // T0D0: implementar los tests y agregar las inyecciones necesarias
    // Es importante tener un porcentaje de coverage lo más alto posible
    // Para verificar su coverage, leer README.md
    // Éxitos ;)

    // simula el UserRepository , que el servicio usa como dependencia
    // Se utiliza @Mock para crear versiones simuladas de las dependencias.
    @Mock
    private UserRepository userRepository;
    // simula el PostRepository , que el servicio usa como dependencia
    // Se simula el PostRepository, que es una dependencia del servicio.
    @Mock
    private PostRepository postRepository;

    // Inyecta las dependencias simuladas en la clase UserService
    // Se utiliza @InjectMocks para inyectar los mocks en la instancia de UserService
    @InjectMocks
    private UserService userService;

    // Test para el metodo getAllUsers()
    @Test
    @DisplayName("Deberia devolver la lista de todos los usuarios")
    void getAllUsers() {
        // Mock de la respuesta del repositorio   // // Se define una lista de usuarios esperada
        List<UserDto> expectedUsers = Arrays.asList(
                new UserDto(1L, "Juan", "Perez", "juan.perez@gmail.com"),
                new UserDto(2L, "Maria","Lopez", "maria.lopez@hotmail.com")
        );

        // Se configura el mock: cuando se llame a findAllUsers(), devolver la lista esperada
        when(userRepository.findAllUsers()).thenReturn(expectedUsers);

        // Llama al metodo del servicio que se esta probando
        List<UserDto> actualUsers = userService.getAllUsers();

        // verifica que la lista devuelta por el servicio sea la misma que la del mock
        assertEquals(expectedUsers, actualUsers);
        assertFalse(actualUsers.contains("Juan"));

        //
        verify(userRepository).findAllUsers();
    }

    // Probar el caso cuando no hay usuarios
    @Test
    @DisplayName("Deberia devolver una lista de usuarios vacia si no hay usuarios")
    void getAllUsersReturnsEmptyList() {
        // se configura el Mock para que devuelva una lista vacia
        when(userRepository.findAllUsers()).thenReturn(Collections.emptyList());

        // se llama al metodo del servicio
        List<UserDto> actualUsers = userService.getAllUsers();

        // se verifica que la lista devuelta este vacia
        assertEquals(Collections.emptyList(), actualUsers);
        //assertTrue(actualUsers.isEmpty());

        assertFalse(actualUsers.isEmpty());


        verify(userRepository).findAllUsers();


    }

    // Test para el metodo getUserById()
    @Test
    @DisplayName("Deberia devolver un usuario por su ID")
    void getUserById() {
        // Mock de la respuesta del repositorio
        UserDto expectedUser = new UserDto(1L, "Juan", "Perez", "juan.perez@gmail.com");

        // Se configura el mock : cuando se llama a findUserById(1L) , devolver el usuario esperado
        when(userRepository.findUserById(1L)).thenReturn(expectedUser);

        // Llama al metodo del servicio con el id 1L
        UserDto actualUser = userService.getUserById(1L);

        // Verifica que el usuario devuelto sea el esperado
        assertEquals(expectedUser, actualUser);

        verify(userRepository).findUserById(1L);
    }

    // probar el caso de un usuario no encontrado
    @Test
    @DisplayName("Deberia devolver null si el usuario no se encuentra")
    void getUserByIdReturnsNullIfNotFound() {
        // Se configura el mock para que devuelva null para un ID que no existe
        when(userRepository.findUserById(99L)).thenReturn(null);

        // se llama al metodo del sevicio
        UserDto actualUser = userService.getUserById(99L);

        // se verifica que el resultado sea nulo
        assertNull(actualUser);

        verify(userRepository).findUserById(99L);
    }

    // Test para el metodo getPostsByUser()
    @Test
    @DisplayName("Deberia devolver una lista de posts de un usuario")
    void getPostsByUser() {
        // Mock de la respuesta del repositorio ,    se define la lista de posts esperada para el usuario con ID 1L
        List<PostDto> expectedPosts = Arrays.asList(
                new PostDto(1L,"Matematica","Libros Universitarios"),
                new PostDto(1L,"Geografia","Libros Terciarios")
        );

        // Se configura el mock: cuando se llame a findPostsByUser(1L), devolver la lista de posts esperada
        when(postRepository.findPostsByUser(1L)).thenReturn(expectedPosts);

        // Se llama al método del servicio con el ID del usuario
        List<PostDto> actualPosts = userService.getPostsByUser(1L);

        // // Se verifica que la lista de posts devuelta sea la misma que la del mock
        assertEquals(expectedPosts, actualPosts);

        verify(postRepository).findPostsByUser(1L);
    }

    // probar el caso cuando no hay posts para el usuario
    @Test
    @DisplayName("Debería devolver una lista de posts vacía si el usuario no tiene posts")
    void getPostsByUserReturnsEmptyList() {
        // Se configura el mock para que devuelva una lista vacía para un usuario específico
        when(postRepository.findPostsByUser(1L)).thenReturn(Collections.emptyList());

        // Se llama al método del servicio
        List<PostDto> actualPosts = userService.getPostsByUser(1L);

        // Se verifica que la lista de posts devuelta esté vacía
        assertEquals(Collections.emptyList(), actualPosts);
    }
}
