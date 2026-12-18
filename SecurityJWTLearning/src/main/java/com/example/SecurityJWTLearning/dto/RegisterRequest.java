package com.example.SecurityJWTLearning.dto;

import com.example.SecurityJWTLearning.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {

    private String username;

    private String password;

   private Set<String>roles;  // set of role name passed in the request
}
