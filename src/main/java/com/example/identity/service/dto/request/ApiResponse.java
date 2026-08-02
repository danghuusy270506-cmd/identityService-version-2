package com.example.identity.service.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level= AccessLevel.PRIVATE)
@JsonInclude(JsonInclude.Include.NON_NULL)// cái này để cái nào bên dưới null thì ko viêt nó vào
public class ApiResponse <T>{
     int code=1000;// cais api nào trả về 1000 thì thành công
     String message;
     T result;


}
