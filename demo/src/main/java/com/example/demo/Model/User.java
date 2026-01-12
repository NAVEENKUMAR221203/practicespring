package com.example.demo.Model;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Entity;
import lombok.Builder;
import lombok.Data;


@Entity
@Data
@Builder
public class User {
    @Id
    private int id;
    private String email;
    private String password;


    
}
