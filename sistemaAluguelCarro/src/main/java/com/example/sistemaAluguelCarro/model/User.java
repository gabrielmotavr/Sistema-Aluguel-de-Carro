package com.example.sistemaAluguelCarro.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import com.example.sistemaAluguelCarro.model.enums.RoleEnum;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;


@Document(collection = "usuario")
@Getter @Setter 
@RequiredArgsConstructor 
public class User {
    @Id 
    private String id;

    private RoleEnum role;

    @Indexed (unique=true)
    @NonNull  
    private String username;

    @Indexed(unique=true)
    @NonNull
    private String email;

    @NonNull
    private String password;

    

    

}
