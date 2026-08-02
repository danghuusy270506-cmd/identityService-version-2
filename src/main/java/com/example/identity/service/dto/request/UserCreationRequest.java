package com.example.identity.service.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

//@Getter //viết seter nhanh
//@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@FieldDefaults(level = AccessLevel.PRIVATE) //giúp rút ngắn viết các kiểu giới hạn truy capaj dữ liệu
public class UserCreationRequest {

    @NotBlank(message = "Username is required")
    @Size(min=3, message = "USERNAME_INVALID")
    String username;

    @Size(min = 8, max = 16, message = "PASSWORD_INVALID")
    String password;
    String firstName;
    String lastName;
    LocalDate dob;//ngày sinh


}
