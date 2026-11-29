package com.example.sistemaAluguelCarro.service;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.sistemaAluguelCarro.model.User;
import com.example.sistemaAluguelCarro.model.enums.RoleEnum;
import com.example.sistemaAluguelCarro.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository repo;
    private final PasswordEncoder encoder;


    public UserService(UserRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    private boolean existUser(User user){
        try{
            boolean checkByUsername = repo.existsByUsername(user.getUsername());
            boolean checkByEmail = repo.existsByEmail(user.getEmail());

            return checkByEmail || checkByUsername;
        }catch(Exception e ){
           System.err.println("Erro ao verificar se existe usuario: "+e); 
           return false;
        }


    }

    public boolean registerUser(User user) {
        try {
            if(existUser(user)){
                throw new Exception("Username já existente");
                
            }else{
                user.setPassword(encoder.encode(user.getPassword()));
                user.setRole(RoleEnum.USER);
                repo.save(user);
                System.out.println("Usuário " + user.getUsername() + " registrado com sucesso!");
                return true;
            }
        } catch (Exception e) {
            System.err.println("Erro geral ao registrar usuário: " + e);
        }return false;

    }

}
