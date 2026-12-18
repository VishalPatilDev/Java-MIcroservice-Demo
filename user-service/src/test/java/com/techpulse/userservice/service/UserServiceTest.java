
package com.techpulse.userservice.service;

import com.techpulse.userservice.dto.req.UserReq;
import com.techpulse.userservice.dto.res.UserRes;
import com.techpulse.userservice.mapper.UserMapper;
import com.techpulse.userservice.model.User;
import com.techpulse.userservice.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper mapper;

    @InjectMocks
    private UserService userService;

    private UserReq userReq;
    private User user;
    private UserRes userRes;

    @BeforeEach
    void setUp() {
        userReq = new UserReq();
        user = new User();
        userRes = new UserRes();
    }

    @Test
    void createUser_success() {

        when(mapper.toUser(userReq))
                .thenReturn(user);

        when(userRepository.save(user))
                .thenReturn(user);

        when(mapper.toDto(user))
                .thenReturn(userRes);

        UserRes result = userService.createUser(userReq);

        assertNotNull(result);
        assertEquals(userRes, result);

        verify(mapper).toUser(userReq);
        verify(userRepository).save(user);
        verify(mapper).toDto(user);
    }

    @Test
    void getAll_success() {

        User user1 = new User();
        User user2 = new User();

        UserRes response1 = new UserRes();
        UserRes response2 = new UserRes();

        when(userRepository.findAll())
                .thenReturn(List.of(user1, user2));

        when(mapper.toDto(user1))
                .thenReturn(response1);

        when(mapper.toDto(user2))
                .thenReturn(response2);

        List<UserRes> result = userService.getAll();

        assertNotNull(result);
        assertEquals(2, result.size());

        assertEquals(response1, result.get(0));
        assertEquals(response2, result.get(1));

        verify(userRepository).findAll();
        verify(mapper, times(2)).toDto(any(User.class));
    }

    @Test
    void getAll_whenNoUsers_shouldReturnEmptyList() {

        when(userRepository.findAll())
                .thenReturn(List.of());

        List<UserRes> result = userService.getAll();

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(userRepository).findAll();
        verifyNoInteractions(mapper);
    }

    @Test
    void getUserById_success() {

        Long userId = 1L;

        when(userRepository.findById(userId))
                .thenReturn(Optional.of(user));

        when(mapper.toDto(user))
                .thenReturn(userRes);

        UserRes result = userService.getUserById(userId);

        assertNotNull(result);
        assertEquals(userRes, result);

        verify(userRepository).findById(userId);
        verify(mapper).toDto(user);
    }

    @Test
    void getUserById_whenUserNotFound_shouldThrowException() {

        Long userId = 100L;

        when(userRepository.findById(userId))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> userService.getUserById(userId)
        );

        assertEquals("User not found", exception.getMessage());

        verify(userRepository).findById(userId);
        verifyNoInteractions(mapper);
    }
}
