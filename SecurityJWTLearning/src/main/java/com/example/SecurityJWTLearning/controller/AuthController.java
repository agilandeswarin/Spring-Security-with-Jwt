package com.example.SecurityJWTLearning.controller;


import com.example.SecurityJWTLearning.dto.LoginRequest;
import com.example.SecurityJWTLearning.dto.RegisterRequest;
import com.example.SecurityJWTLearning.entity.Role;
import com.example.SecurityJWTLearning.entity.User;
import com.example.SecurityJWTLearning.repository.RoleRepository;
import com.example.SecurityJWTLearning.repository.UserRepository;
import com.example.SecurityJWTLearning.security.JwtUtil;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashSet;

import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;


    public AuthController(UserRepository userRepository,
                          RoleRepository roleRepository,
                          JwtUtil jwtUtil,
                          AuthenticationManager authenticationManager,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;

    }

    @PostMapping("/register")

    public ResponseEntity<?>register(@RequestBody RegisterRequest request){


        //Check if the username already exits

        if(userRepository.findByUserName(request.getUsername()).isPresent()){
            return ResponseEntity.badRequest().body("Username already exists");
        }


        //Create the user

        User user=new User();

        user.setUserName(request.getUsername());

        //Store the encode password

        user.setPassword(passwordEncoder.encode(request.getPassword()));


        //Find the role name to role entity from the role table

       Set<Role>roles=new HashSet<>();

       for(String roleName:request.getRoles()){
           Role role=roleRepository
                   .findByName(roleName)
                   .orElseThrow(()->new IllegalArgumentException("Role not found"));

           roles.add(role);


       }

       //Assign the role retrived from the database

        user.setRoles(roles);

       userRepository.save(user);

       return ResponseEntity.status(HttpStatus.CREATED).body("Registration Successfull");

    }




    @PostMapping("/login")

       public ResponseEntity<?>login(@RequestBody LoginRequest loginRequest){

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginRequest.getUsername(),
                loginRequest.getPassword()));

       String token=jwtUtil.generateToken(loginRequest.getUsername());

       return ResponseEntity.ok(Map.of("message","Login successfull",
               "token",token));
    }




}
