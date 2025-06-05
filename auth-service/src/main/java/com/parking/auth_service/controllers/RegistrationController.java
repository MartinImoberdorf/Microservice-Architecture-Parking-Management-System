package com.parking.auth_service.controllers;

import com.parking.auth_service.model.dtos.LoginRequestDTO;
import com.parking.auth_service.model.entity.MyUser;
import com.parking.auth_service.model.records.LoginForm;
import com.parking.auth_service.repository.MyUserRepository;
import com.parking.auth_service.services.JwtService;
import com.parking.auth_service.services.MyUserDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.authentication.AuthenticationManager;



import java.util.Collections;


// Swagger -> http://localhost:8092/api/v1/auth/swagger-ui/index.html

@RestController
public class RegistrationController {

    @Autowired
    private MyUserRepository myUserRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private MyUserDetailService myUserDetailService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register/user")
    public MyUser createUser(@RequestBody MyUser user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return myUserRepository.save(user);
    }

//    @PostMapping("/login")
//    public String login(@RequestBody LoginRequestDTO loginRequestDTO){
//        try {
//            Authentication authentication = authenticationManager.authenticate(
//                    new UsernamePasswordAuthenticationToken(
//                            loginRequestDTO.getUsername(),
//                            loginRequestDTO.getPassword()
//                    )
//            );
//            return "Login successful for user: " + authentication.getName() + authentication.getAuthorities();
//        } catch (AuthenticationException e) {
//            return "Invalid username or password";
//        }
//    }

    @PostMapping("/authenticate")
    public ResponseEntity<String> authenticateAndGetToken(@RequestBody LoginForm loginForm){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginForm.username(), loginForm.password()
        ));
        if(authentication.isAuthenticated()){
            String token = jwtService.generateToken(myUserDetailService.loadUserByUsername(loginForm.username()));
            System.out.println(token);
            return ResponseEntity.ok(token);
        }else {
            throw new UsernameNotFoundException("Invalid credentials");
        }
    }

}
