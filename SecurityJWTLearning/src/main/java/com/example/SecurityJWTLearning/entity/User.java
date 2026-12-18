package com.example.SecurityJWTLearning.entity;

//STEP 1

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String userName;

    private String password;


    @ManyToMany(fetch = FetchType.EAGER
            ,cascade = CascadeType.PERSIST)//asks JPA to load the roles when it loads a user.




    private Set<Role>roles;  // A user can hold a collection of roles.
}
