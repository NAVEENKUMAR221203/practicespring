package com.example.demo.Controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.User;
import com.example.demo.Repository.Userrepo;
import com.example.demo.Service.Userservice;
import com.example.demo.Util.Jwtutil;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class AuthController {
    private final  Userrepo userrepo;
    private final Userservice userservice;
    private final PasswordEncoder passwordEncoder;
    private final Jwtutil jwtutil;
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody Map<String, String> user) {
        String email=user.get("email");
        String password=user.get("password");
        if(userrepo.findByEmail(email).isPresent()) {
            return  ResponseEntity.status(HttpStatus.CONFLICT).body("Email already in use");
        }
         Userservice.createUser(User.builder().email(email).password(password).build());
         return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");

    }

    @PostMapping("/login")
    public  ResponseEntity<?> login(@RequestBody Map<String, String> user) {
        String email=user.get("email");
        String password=user.get("password");
        var useroptional=userrepo.findByEmail(email);
        if(useroptional.isEmpty())
        {
            return  new ResponseEntity<>("user not found", HttpStatus.UNAUTHORIZED);
        }
        User name =useroptional.get();
        if(!passwordEncoder.matches(password, name.getPassword()))
        {
            return ResponseEntity.ok("invalid");
        }
        String token=jwtutil.generateToken(email);
        return ResponseEntity.ok(Map.of("token",token));

    }

}
