package com.example.identity.service.controller;

import com.example.identity.service.dto.request.ApiResponse;
import com.example.identity.service.dto.request.UserCreationRequest;
import com.example.identity.service.dto.request.UserUpdateRequest;
import com.example.identity.service.dto.response.UserResponse;
import com.example.identity.service.entity.User;
import com.example.identity.service.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

//    @PostMapping //cũ
//    User createUser(@RequestBody @Valid UserCreationRequest request) {
//        return userService.creatRequest(request);
//    }
//@Valid dùng để kích hoạt kiểm tra dữ liệu (validation) của object đầu vào theo các annotation đã khai báo trong class.
//

    //mới
    @PostMapping
    ApiResponse<User> createUser(@RequestBody @Valid UserCreationRequest request) {
//        ApiResponse<User> apiResponse = new ApiResponse<>();
//
//        apiResponse.setResult(userService.creatUser(request));
//
//
//        return apiResponse;

        return ApiResponse.<User>builder()
                .code(1000)
                .message("User created successfully")
                .result(userService.creatUser(request))
                .build();
    }



    @GetMapping
    List<User> getUsers(){
        return userService.getUsers();
    }

    @GetMapping("/{userId}")
    ApiResponse<UserResponse> getuser(@PathVariable String userId){ //@pathVariable tự động map biến trên vào biến dưới
        ApiResponse<UserResponse> apiResponse=new ApiResponse<>();
        apiResponse.setResult(userService.getUser(userId));
        apiResponse.setCode(1000);
        apiResponse.setMessage("User get successfully");


        return apiResponse;
    }


    @PutMapping("/{userId}")
    UserResponse updateUser(@PathVariable String userId,@RequestBody UserUpdateRequest request){
        return userService.updateUser(userId,request);
    }

    @DeleteMapping("/{userId}")
    String deleteUser(@PathVariable String userId){
        userService.deleteUser(userId);
        return "User has been deleted";
    }

//    @GetMapping("/see/{userName}")
//    User getUserByName(@PathVariable String userName){
//        return userService.getUserByUsername(userName);
//    }
}
