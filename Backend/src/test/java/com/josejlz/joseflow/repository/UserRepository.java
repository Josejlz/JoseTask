package com.josejlz.joseflow.repository;

import com.josejlz.joseflow.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void findByEmail_returnsSavedUser() {
        userRepository.save(new User("Ana", "ana@example.com"));

        Optional<User> found = userRepository.findByEmail("ana@example.com");

        assertTrue(found.isPresent());
        assertEquals("Ana", found.get().getName());
    }

    @Test
    void findByEmail_returnsFalseWhenMissing() {
        Optional<User> found = userRepository.findByEmail("nobody@example.com");

        assertTrue(found.isEmpty());
    }

    @Test
    void save_duplicateEmail_throwsDataIntegrityViolation() {
        userRepository.saveAndFlush(new User("Juan", "juan@example.com"));

        assertThrows(DataIntegrityViolationException.class, () ->
                userRepository.saveAndFlush(new User("Juan Carlos", "juan@example.com"))
        );
    }
}