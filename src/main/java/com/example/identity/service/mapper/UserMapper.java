package com.example.identity.service.mapper;

import com.example.identity.service.dto.request.UserCreationRequest;
import com.example.identity.service.dto.request.UserUpdateRequest;
import com.example.identity.service.dto.response.UserResponse;
import com.example.identity.service.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
//annotation của MapStruct, dùng để khai báo rằng interface này là một mapper
// - nơi MapStruct sẽ tự động sinh code để chuyển đổi giữa các object (Entity ↔ DTO).
public interface UserMapper {
    User toUser(UserCreationRequest request);
    UserResponse toUserResponse(User user);
    void updateUser(@MappingTarget User user, UserUpdateRequest request);
    //cái này giúp map từ cái requesrt vào user
}
