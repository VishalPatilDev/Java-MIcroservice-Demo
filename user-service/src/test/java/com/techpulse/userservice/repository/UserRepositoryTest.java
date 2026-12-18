
package com.techpulse.userservice.repository;

import com.techpulse.userservice.model.User;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void saveUser_success() {

        User user = new User();

        User savedUser = userRepository.save(user);

        assertNotNull(savedUser);
        assertNotNull(savedUser.getId());
    }

    @Test
    void findById_success() {

        User user = new User();

        User savedUser = userRepository.save(user);

        Optional<User> result =
                userRepository.findById(savedUser.getId());

        assertTrue(result.isPresent());

        assertEquals(
                savedUser.getId(),
                result.get().getId()
        );
    }

    @Test
    void findById_whenUserNotFound_shouldReturnEmpty() {

        Optional<User> result =
                userRepository.findById(999L);

        assertTrue(result.isEmpty());
    }

    @Test
    void findAll_success() {

        userRepository.save(new User());
        userRepository.save(new User());

        List<User> users = userRepository.findAll();

        assertEquals(2, users.size());
    }

    @Test
    void deleteUser_success() {

        User user = userRepository.save(new User());

        Long id = user.getId();

        userRepository.deleteById(id);

        assertFalse(
                userRepository.findById(id).isPresent()
        );
    }
}
