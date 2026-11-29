package com.example.sistemaAluguelCarro.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.sistemaAluguelCarro.model.User;
import com.example.sistemaAluguelCarro.service.UserService;

@Controller
public class SecureLoginController {
    private final UserService service;


    public SecureLoginController(UserService service) {
        this.service = service;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }


    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/error")
    public String error() {
        return "error";
    }

    @GetMapping("/admin")
    public String admin() {
        return "admin";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String handleRegister(
            @RequestParam("username") String username,
            @RequestParam("email") String email,
            @RequestParam("password") String password) {

        // Aqui você pode adicionar lógica para salvar os dados do usuário, por exemplo:
        // userService.saveUser(new User(nome, email, cpf, rg, endereco, instituicao, senha));
        try{
            boolean cadastrou = service.registerUser(new User(username, email, password));
            //System.out.println("Cadastrou?: "+ cadastrou);
            if(cadastrou){
                System.out.println("Registro: Redirecionado para a página de login.");
                return "redirect:/login"; // Após o registro, redirecionar para a página de login
            }else{
                System.out.println("Erro ao registrar usuário");
            }
        }catch(Exception e){
            System.err.println("Erro geral ao registrar usuário: "+e);
        }return"redirect: /register?error";
        // Redirecionar ou exibir uma mensagem de sucesso
    }

    @GetMapping("/recoverpassword")
    public String recoverpassword() {
        return "recoverpassword";
    }

    @PostMapping("/recoverpassword")
    public String handleRecoverPassword(
            @RequestParam("email") String email) {

        // Aqui você pode adicionar lógica para recuperar a senha.
        // userService.recoverPassword(email);

        // Redirecionar ou exibir uma mensagem de sucesso
        System.out.println("Recuperação de E-mail: Redirecionado para a página de login.");
        return "redirect:/login"; // Após a recuperação de senha, redirecionar para a página de login
    }
}
