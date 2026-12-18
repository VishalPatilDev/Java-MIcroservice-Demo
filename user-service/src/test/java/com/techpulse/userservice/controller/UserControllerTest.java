
package com.techpulse.userservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.techpulse.userservice.dto.req.UserReq;
import com.techpulse.userservice.dto.res.UserRes;
import com.techpulse.userservice.service.UserService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private UserService userService;

    @Test
    void createUser_success() throws Exception {

        UserReq request = new UserReq();
        UserRes response = new UserRes();

        when(userService.createUser(any(UserReq.class)))
                .thenReturn(response);

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message")
                        .value("User Created Successfully"));

        verify(userService).createUser(any(UserReq.class));
    }

    @Test
    void getUserById_success() throws Exception {

        UserRes response = new UserRes();

        when(userService.getUserById(1L))
                .thenReturn(response);

        mockMvc.perform(get("/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message")
                        .value("User fetched"));

        verify(userService).getUserById(1L);
    }

    @Test
    void getUsers_success() throws Exception {

        when(userService.getAll())
                .thenReturn(List.of(
                        new UserRes(),
                        new UserRes()
                ));

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message")
                        .value("Users fetched"))
                .andExpect(jsonPath("$.data.length()")
                        .value(2));

        verify(userService).getAll();
    }

    @Test
    void getUsers_whenNoUsers_shouldReturnEmptyList()
            throws Exception {

        when(userService.getAll())
                .thenReturn(List.of());

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.length()")
                        .value(0));

        verify(userService).getAll();
    }
}
