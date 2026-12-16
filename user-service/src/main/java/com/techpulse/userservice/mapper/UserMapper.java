package com.techpulse.userservice.mapper;

import com.techpulse.userservice.dto.req.UserReq;
import com.techpulse.userservice.dto.res.UserRes;
import com.techpulse.userservice.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserRes toDto(User user){
        return UserRes.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }
    public User toUser(UserReq userReq){
        return User.builder()
                .name(userReq.getName())
                .email(userReq.getEmail())
                .build();
    }
}
