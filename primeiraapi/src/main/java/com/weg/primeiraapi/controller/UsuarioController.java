package com.weg.primeiraapi.controller;

import com.weg.primeiraapi.model.Usuario;
import com.weg.primeiraapi.repository.UsuarioDAO;
import com.weg.primeiraapi.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/usuario")

public class UsuarioController {
    private final UsuarioService service;

    public UsuarioController(UsuarioService services){
        this.service = services;
    }

    /*@GetMapping
    public List<Usuario> getUsers(){
        @RequestBody UsuarioDAO usuarioDAO
                ){
        UsuarioDAO getUser = new UsuarioDAO();
        try {
            getUser =
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    }*/

    @PostMapping
    public Usuario createUser(
            @RequestBody Usuario usuario
            ){
        Usuario newUser = new Usuario();
        try {
            newUser = service. criarUser(usuario);
        }catch (SQLException e){
            e.printStackTrace();
        }
        return newUser;
    }
}


