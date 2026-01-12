package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;

import lombok.Setter;

@Entity
@Getter
@Setter
public class prmodel {


    @Id
    private int id;
    // @NotBlank
    // @NotNUll
    // @size(min=5,maz=10)
    private String name;

    private String dob;
    // @Email
    // private String email;

    
}
