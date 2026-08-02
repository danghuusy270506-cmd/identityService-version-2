package com.example.identity.service.service;

import com.example.identity.service.dto.request.UserCreationRequest;
import com.example.identity.service.dto.request.UserUpdateRequest;
import com.example.identity.service.dto.response.UserResponse;
import com.example.identity.service.entity.User;
import com.example.identity.service.exception.AppException;
import com.example.identity.service.exception.ErrorCode;
import com.example.identity.service.mapper.UserMapper;
import com.example.identity.service.reponsitory.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserMapper userMapper;
/*   public User creatRequest(UserCreationRequest request) {
        User user = new User();

//        if(userRepository.existsByUsername(request.getUsername())) //cũ
//            throw new RuntimeException("Username already exists");


        if (userRepository.existsByUsername(request.getUsername())) //mới
            throw new AppException(ErrorCode.USER_EXISTED);

//        UserCreationRequest request1=UserCreationRequest.builder()
//                .username("")
//                .password("")
//                .firstName("")
//                .lastName("")
//                .dob("")
//                .build();
        //khi có cái @builder lombok thì ta có thể tạo 1 object nhanh mà ko cần phải dùng đến set và get


        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setDob(request.getDob());

        return userRepository.save(user);
    }
*/
    //viết lại create user

    public User creatUser(UserCreationRequest request){
        if(userRepository.existsByUsername(request.getUsername()))
            throw new AppException(ErrorCode.USER_EXISTED);//kiểm tra tồn tại

        User user = userMapper.toUser(request);
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);//10 là độ mạnh mã hóa(độ phức tạp của thuật toán)

        user.setPassword(passwordEncoder.encode(user.getPassword()));


        return userRepository.save(user);


    }



    public UserResponse updateUser(String userId, UserUpdateRequest request) {
        User user = userRepository.findById(userId)
                //.orElseThrow(() -> new RuntimeException(" User not found  "));cũ
                .orElseThrow(() -> new AppException(ErrorCode.USER_EXISTED));//mới

//        user.setFirstName(request.getFirstName());
//        user.setLastName(request.getLastName());
//        user.setDob(request.getDob());
//        user.setPassword(request.getPassword());
       userMapper.updateUser(user, request);
       return userMapper.toUserResponse(userRepository.save(user));
    }

    public void deleteUser(String userId) {
        userRepository.deleteById(userId);
    }

    public User findUserById(String id) {
        return userRepository.findById(id)//.orElseThrow(()-> new AppException(ErrorCode.USER_EXISTED));
                .orElseThrow(() -> new RuntimeException("User not found " + id));

    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public UserResponse getUser(String id) {
        return userMapper.toUserResponse(userRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOTEXSTED)));
    }

//    public User getUserByUsername(String username) {
//        if (userRepository.existsByUsername(username)) {
//            return userRepository.findByUsername(username);
//        }
//        else{
//            throw  new AppException(ErrorCode.USER_NOTEXSTED);
//        }
//    }
}