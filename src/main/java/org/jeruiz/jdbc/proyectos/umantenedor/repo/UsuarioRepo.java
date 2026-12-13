package org.jeruiz.jdbc.proyectos.umantenedor.repo;

import org.jeruiz.jdbc.proyectos.umantenedor.model.Usuario;
import org.jeruiz.jdbc.proyectos.umantenedor.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepo implements Repo<Usuario> {

    private Connection getConnection() throws SQLException {
        return ConexionBD.getInstance();
    }

    @Override
    public List<Usuario> listar() {
        List<Usuario> u = new ArrayList<>();

        try(Connection conn = getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM usuarios")
            )
        {
            while(rs.next()){
                Usuario us = createUsuario(rs);
                u.add(us);
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }

        return u;
    }

    @Override
    public Usuario porId(int id) {
        Usuario us = null;

        try(Connection conn = getConnection();
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM usuarios WHERE id=?")
            )
        {
            stmt.setInt(1,id);
            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    us = createUsuario(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return us;
    }

    @Override
    public void guardar(Usuario usuario) {
        String sql;
        if(usuario.getId() > 0){
            sql = "UPDATE usuarios SET username=?, email=?, password=? WHERE id=?";
        }else{
            sql = "INSERT INTO usuarios(username, email, password) VALUES(?, ?, ?)";
        }
        try(Connection conn = getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
            )
        {
            stmt.setString(1,usuario.getUsername());
            stmt.setString(2,usuario.getEmail());
            stmt.setString(3,usuario.getPassword());

            if(usuario.getId() > 0){
                stmt.setInt(4, usuario.getId());
            }
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void eliminar(int id) {
        try(Connection conn = getConnection();
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM usuarios WHERE id=?")
            )
        {
            stmt.setInt(1,id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private static Usuario createUsuario(ResultSet rs) throws SQLException {
        return new Usuario(rs.getInt("id"), rs.getString("username"), rs.getString("password"), rs.getString("email"));
    }
}
