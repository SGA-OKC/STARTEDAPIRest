package com.weg.primeiraapi.service;

import com.weg.primeiraapi.model.Usuario;
import com.weg.primeiraapi.repository.UsuarioDAO;
import org.springframework.stereotype.Service;

import java.sql.SQLException;

@Service
public class UsuarioService {

    private final UsuarioDAO repository;

    public UsuarioService(UsuarioDAO repository){
        this.repository = repository;
    }

    public Usuario criarUser(Usuario usuario) throws SQLException {
        return repository.saveUser(usuario);
    }

}
