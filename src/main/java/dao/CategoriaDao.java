package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Conexion.Conexion;
import model.Categoria;

public class CategoriaDao {
	Conexion Conexion = new Conexion();
	
    public List<Categoria> findAll() throws Exception {
        String sql = "SELECT ID, NOMBRE FROM CATEGORIA ORDER BY NOMBRE";
        List<Categoria> out = new ArrayList<>();
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                out.add(new Categoria(rs.getInt("ID"), rs.getString("NOMBRE")));
            }
        }
        return out;
    }

    public Categoria findById(int id) throws Exception {
        String sql = "SELECT ID, NOMBRE FROM CATEGORIA WHERE ID = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Categoria(rs.getInt("ID"), rs.getString("NOMBRE"));
                }
            }
        }
        return null;
    }
}

