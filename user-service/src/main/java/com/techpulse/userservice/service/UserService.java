package com.techpulse.userservice.service;

import com.techpulse.userservice.dto.req.UserReq;
import com.techpulse.userservice.dto.res.UserRes;
import com.techpulse.userservice.mapper.UserMapper;
import com.techpulse.userservice.model.User;
import com.techpulse.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper mapper;
    public UserService(UserRepository userRepository,
                       UserMapper mapper){
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    public UserRes createUser(UserReq userReq) {
        User user = mapper.toUser(userReq);
        User savedUser = userRepository.save(user);
        return mapper.toDto(savedUser);
    }

    public List<UserRes> getAll(){
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(mapper::toDto)
                .toList();
    }

    public UserRes getUserById(Long id){
        User user = userRepository.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
        return mapper.toDto(user);
    }
}
