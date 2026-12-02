package com.josejlz.joseflow.controller;

import com.josejlz.joseflow.dto.UserResponse;
import com.josejlz.joseflow.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Test
    void create_validRequest_returns201AndBody() throws Exception{
        when(userService.create(any())).thenReturn(
                new UserResponse(1L, "Ana", "ana@example.com", LocalDateTime.now())
        );

        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                                { "name": "Ana", "email": "ana@example.com" }
                         """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.email").value("ana@example.com"));

    }

    @Test
    void create_invalidEmail_returns400AndDoesNotCallService() throws Exception {
        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                                { "name": "Ana", "email": "abc" }
                         """))
                .andExpect(status().isBadRequest());

        verify(userService, never()).create(any());
    }

    @Test
    void getById_missingUser_returns404() throws Exception{
        when(userService.getById(99L))
                .thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        mockMvc.perform(get("/api/users/99"))
                .andExpect(status().isNotFound());

    }

    @Test
    void getAll_returnsJsonArray() throws Exception {
        when(userService.getAll()).thenReturn(
                List.of(new UserResponse(1L, "Ana", "ana@example.com", LocalDateTime.now()))
        );

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Ana"));
    }

    @Test
    void create_userWithBlankName_returns400() throws Exception {
        mockMvc.perform(post("/api/users").
                contentType(MediaType.APPLICATION_JSON)
                .content("""
                            { "name": "", "email": "blank@joseflow.com" }
                        """))
                .andExpect(status().isBadRequest());

    }

    @Test
    void create_userWithRepeatedEmail_returns409() throws Exception {

        when(userService.create(any())).thenThrow( new ResponseStatusException(HttpStatus.CONFLICT, "repeated user email") );

        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                            { "name": "Ana", "email": "ana@email.com"}
                        """)).andExpect(status().isConflict());
    }



}
