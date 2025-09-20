package com.weg.primeiraapi.repository;

import com.weg.primeiraapi.database.Conexao;
import com.weg.primeiraapi.model.Usuario;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UsuarioDAO {

    public Usuario saveUser(Usuario usuario) throws SQLException {
        String query = """
                INSERT INTO 
                usuarios
                (nome,email)
                VALUES
                (?,?)
                """;

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)){

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()){
                usuario.setId(rs.getInt(1));
            }
        }
        return usuario;
    }

    public List<Usuario> listarUsuarios()throws SQLException{
        String query = """
                SELECT id
                      ,nome
                      ,email
                FROM usuarios
                """;
        List<Usuario> usuarios = new ArrayList<>();

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");

                Usuario usuario = new Usuario(id,nome,email);
                usuarios.add(usuario);
            }
        }
        return usuarios;
    }
}
