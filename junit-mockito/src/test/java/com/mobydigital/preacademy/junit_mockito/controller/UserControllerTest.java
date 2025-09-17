package com.mobydigital.preacademy.junit_mockito.controller;

import com.mobydigital.preacademy.junit_mockito.dto.UserDto;
import com.mobydigital.preacademy.junit_mockito.service.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Test
    void getAllUsers_ShouldReturnOkAndList() throws Exception {
        UserDto user = new UserDto();
        user.setId(1L);
        user.setName("Carlos");

        when(userService.getAllUsers()).thenReturn(List.of(user));

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Carlos"));


    }

    @Test
    @DisplayName("obtener Usuario por Id, deberia devolver OK y USUARIO")
    void getUserById_ShouldReturnOkAndUser() throws Exception  {
        //Assertions.assertNull(null);
        // TODO: implementar test en base a la firma del mismo

        Long userId = 1L;
        UserDto userDto = new UserDto();
        userDto.setId(userId);
        userDto.setName("Ana");
        userDto.setUsername("Garcia");
        userDto.setEmail("anagarcia@gmail.com");

        // mock del servicio
        when(userService.getUserById(userId)).thenReturn(userDto);

        // Act & Assert (Actuación y Verificación)
        mockMvc.perform(get("/api/users/{id}", userId))
                .andExpect(status().isOk()) // Verifica status 200 OK
                .andExpect(jsonPath("$.id").value(userId))  // verifica Id
                .andExpect(jsonPath("$.name").value("Ana")) // Verifica nombre
                .andExpect(jsonPath("$.username").value("Garcia")) // Verifica apellido
                .andExpect(jsonPath("$.email").value("anagarcia@gmail.com")); // Verifica email


        // Arrange
//        Long userId = 1L;
//        UserDto user = new UserDto();
//        user.setId(userId);
//        user.setName("Carlos");


//        when(userService.getUserById(userId)).thenReturn(user);


        // Act y Assert
//        mockMvc.perform(get("/api/users/{id}",userId))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.id").value(userId))
//                .andExpect(jsonPath("$.name").value("Carlos"));



    }

    // Mockear UserService usando @MockitoBean para no depender de la API externa.

    @Test
    @DisplayName("deberia devolver error 404 cuando el usuario no existe")
    void getUserById_ShouldReturnNotFound() throws Exception {
        Long userId = 999L;

        when(userService.getUserById(userId)).thenReturn(null);

        mockMvc.perform(get("/api/users/{id}",userId))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("deberia devolver error 500 cuando el servicio falla")
    void getUserById_ShouldReturnInternalError() throws Exception{
        Long userId = 1L;

        when(userService.getUserById(userId)).thenThrow(new RuntimeException("Error en la base de datos"));

        mockMvc.perform(get("/api/users/{id}",userId))
                .andExpect(status().isInternalServerError());
    }

}
