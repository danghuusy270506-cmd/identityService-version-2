package com.example.identity.service.reponsitory;

//các class trong này giúp tương tác với dbms jpa
//cầu nối bước trung gian xử lý

//Repository: Chính xác là "Cầu nối xử lý".
// Nó đứng trung gian, nhận lệnh từ code Java,
// dịch thành ngôn ngữ SQL để nói chuyện với Database,
// lấy dữ liệu SQL về rồi lại dịch ngược thành các Object Entity cho bạn dùng

import com.example.identity.service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
    boolean existsByUsername(String username);//khi mà viết cái này thì cái jpa sẽ tự động kiểm tra cái username đã tồn tại hay chưa
    Optional<User> findByUsername(String username);


//    @Query("FROM USER")

}
