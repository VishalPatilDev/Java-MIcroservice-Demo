package com.techpulse.userservice.controller;

import com.techpulse.userservice.dto.ApiResponse;
import com.techpulse.userservice.dto.req.UserReq;
import com.techpulse.userservice.dto.res.UserRes;
import com.techpulse.userservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserRes>> createUser(@RequestBody UserReq userReq){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("User Created Successfully",userService.createUser(userReq)));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<UserRes>> getUserById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("User fetched", userService.getUserById(id)));
    }
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserRes>>> getUsers(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Users fetched", userService.getAll()));
    }
}
