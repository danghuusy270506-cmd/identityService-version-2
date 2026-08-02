package com.example.identity.service.dto.request;


import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.logging.Level;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level =  AccessLevel.PRIVATE)
public class AuthenticationRequest {

    String username;
    String password;

}
