package com.example.identity.service.service;


import com.example.identity.service.dto.request.AuthenticationRequest;
import com.example.identity.service.dto.request.IntrospectRequest;
import com.example.identity.service.dto.response.AuthenticationResponse;
import com.example.identity.service.dto.response.IntrospectResponse;
import com.example.identity.service.exception.AppException;
import com.example.identity.service.exception.ErrorCode;
import com.example.identity.service.reponsitory.UserRepository;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Service
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationService {

    UserRepository userRepository;

    @NonFinal
    @Value("${jwt.signerKey}")
    protected String SIGNER_KEY;


//    public IntrospectResponse introspect(IntrospectRequest request) throws JOSEException, ParseException {
//        var token= request.getToken();
//
//        JWSVerifier verifier = new MACVerifier(SIGNER_KEY);
//        SignedJWT signedJWT= SignedJWT.parse(token);
//
//
//        Date expitytime= signedJWT.getJWTClaimsSet().getExpirationTime();
//
//        var verified= signedJWT.verify(verifier);//trả về true nếu verify thành công
//
//        return IntrospectResponse.builder()
//                .valid(verified && expitytime.after(new Date()))
//                .build();
////
//    }


    public IntrospectResponse introspect(IntrospectRequest request) {
        try {
            var token = request.getToken();

        // 1. Kiểm tra chuỗi rỗng
        if (token == null || token.isBlank()) {
            return IntrospectResponse.builder().valid(false).build();
        }

        // 2. Parse token (sẽ ném ParseException nếu Header/Payload sai định dạng)
        SignedJWT signedJWT = SignedJWT.parse(token);

        JWSVerifier verifier = new MACVerifier(SIGNER_KEY);
        var verified = signedJWT.verify(verifier);

        Date expiryTime = signedJWT.getJWTClaimsSet().getExpirationTime();

        // 3. Kiểm tra chữ ký + token có chứa ngày hết hạn + chưa hết hạn
        boolean isValid = verified
                && expiryTime != null
                && expiryTime.after(new Date());

        return IntrospectResponse.builder().valid(isValid).build();

    } catch (ParseException | JOSEException e) {
        // Bắt tất cả các lỗi do Token bị biến dạng, sai định dạng JWT hoặc sai Key
        return IntrospectResponse.builder().valid(false).build();
    }
}


    public AuthenticationResponse authenticate(AuthenticationRequest request){
        var user=userRepository.findByUsername(request.getUsername())
                .orElseThrow(()-> new AppException(ErrorCode.USER_NOTEXSTED));

        PasswordEncoder passwordEncoder= new BCryptPasswordEncoder(10);


        boolean authenticated= passwordEncoder.matches(request.getPassword(), user.getPassword());
        if(!authenticated)
            throw new AppException(ErrorCode.UNAUTHENTICATED);

        var token= generateToken(request.getUsername());

        return AuthenticationResponse.builder()
                .token(token)
                .authenticated(true)
                .build();
    }

    private String generateToken(String username){
        JWSHeader header= new JWSHeader(JWSAlgorithm.HS512);
        JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
                .subject(username)
                .issuer("devteria.com")
                .issueTime(new Date())
                .expirationTime(new Date(Instant.now().plus(1, ChronoUnit.HOURS).toEpochMilli()))
                .claim("customSlaim", "custom")
                .build();

        Payload payload= new Payload(jwtClaimsSet.toJSONObject());


        JWSObject jwsObject= new JWSObject(header,payload);

        try {
            jwsObject.sign(new MACSigner(SIGNER_KEY.getBytes()));   //ký token
            return jwsObject.serialize();
        } catch (JOSEException e) {
            log.error("cannot create token");

            throw new RuntimeException(e);
        }

    }
}
