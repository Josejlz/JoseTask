package com.josejlz.joseflow.service;

import com.josejlz.joseflow.dto.CreateUserRequest;
import com.josejlz.joseflow.dto.UserResponse;
import com.josejlz.joseflow.model.User;
import com.josejlz.joseflow.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void create_newEmail_savesUserAndReturnsResponse(){
        CreateUserRequest request = new CreateUserRequest("Ana", "ana@example.com");
        when(userRepository.existsByEmail("ana@example.com")).thenReturn(false);
        when(userRepository.save(any(User.class))).thenAnswer(inv->inv.getArgument(0));

        UserResponse response = userService.create(request);

        assertEquals("Ana", response.name());
        assertEquals("ana@example.com", response.email());

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());
        assertEquals("ana@example.com", captor.getValue().getEmail());
    }

    @Test
    void create_existingEmail_throwsConflictAndDoesNotSave(){
        CreateUserRequest request = new CreateUserRequest("Ana", "ana@example.com");
        when(userRepository.existsByEmail("ana@example.com")).thenReturn(true);

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> userService.create(request));

        assertEquals(409, ex.getStatusCode().value());
        verify(userRepository, never()).save((any()));

    }

    @Test
    void getById_missingUser_throwsNotFound() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                ()->userService.getById(99L));

        assertEquals(404, ex.getStatusCode().value());

    }

    @Test
    void getAll_returnsAllUsersAsResponses() {
        when(userRepository.findAll()).thenReturn(List.of(
                new User("Ana", "ana@example.com"),
                new User("Luis", "luis@example.com")
        ));

        List<UserResponse> result = userService.getAll();

        assertEquals(2, result.size());
        assertEquals("Luis", result.get(1).name());

    }

    @Test
    void getById_existingUser_returnsResponse() {

        when(userRepository.findById(1L)).thenReturn(Optional.of(new User("Luis", "luis@example.com")));

        UserResponse result = userService.getById(1L);

        assertEquals("Luis", result.name());
        assertEquals("luis@example.com", result.email());
    }


    @Test
    void getAll_noUsers_returnsEmptyList(){
        when(userRepository.findAll()).thenReturn(List.of());

        List<UserResponse> result = userService.getAll();

        assertEquals(0, result.size());

    }

}
