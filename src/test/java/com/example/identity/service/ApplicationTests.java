package com.example.identity.service;


import jakarta.xml.bind.DatatypeConverter;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;


import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@Slf4j
class ApplicationTests {

	@Test
	void hash() throws NoSuchAlgorithmException {
		String password = "123455";
		String password2 = "123455";



		MessageDigest md = MessageDigest.getInstance("MD5");
		md.update(password.getBytes());

		byte[] digest = md.digest();
		// E10ADC3949BA59ABBE56E057F20F883E
		// 00C66AAF5F2C3F49946F15C1AD2EA0D3
		String md5Hash= DatatypeConverter.printHexBinary(digest);

		log.info("MD5 round-1: {}", md5Hash);//in

		md.update(password.getBytes());
		digest = md.digest();
		md5Hash= DatatypeConverter.printHexBinary(digest);

		log.info("MD5 round-2: {}", md5Hash);

		PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

		String x= passwordEncoder.encode(password);
		log.info("BCrypt round-1: {}", x);
		String y= passwordEncoder.encode(password);
		log.info("BCrypt round-2: {}", y);

		boolean z=passwordEncoder.matches(password,password2);
		log.info("BCrypt round-3: {}", z);




	}

}
