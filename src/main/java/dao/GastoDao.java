package dao;



import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Conexion.Conexion;
import model.Categoria;
import model.Gasto;

public class GastoDao {
	Conexion conexion = new Conexion();
    public void insert(Gasto g) throws Exception {
        String sql = "INSERT INTO GASTO (CONCEPTO, IMPORTE, CATEGORIA_ID, DIA_SEMANA) VALUES (?, ?, ?, ?)";
        try (Connection con = conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, g.getConcepto());
            ps.setBigDecimal(2, g.getImporte());
            ps.setInt(3, g.getCategoria().getId());
            ps.setInt(4, g.getDiaSemana());
            ps.executeUpdate();
        }
    }

    public List<Gasto> findAll() throws Exception {
        String sql = "SELECT g.ID, g.CONCEPTO, g.IMPORTE, g.DIA_SEMANA, g.FECHA_ALTA, " +                      "c.ID AS CATEGORIA_ID, c.NOMBRE AS CATEGORIA_NOMBRE " +                      "FROM GASTO g JOIN CATEGORIA c ON c.ID = g.CATEGORIA_ID " +                      "ORDER BY g.FECHA_ALTA DESC, g.ID DESC";
        List<Gasto> out = new ArrayList<>();
        try (Connection con = conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Gasto g = new Gasto();
                g.setId(rs.getInt("ID"));
                g.setConcepto(rs.getString("CONCEPTO"));
                g.setImporte(rs.getBigDecimal("IMPORTE"));
                g.setDiaSemana(rs.getInt("DIA_SEMANA"));
                Date d = rs.getDate("FECHA_ALTA");
                g.setFechaAlta(d != null ? d.toLocalDate() : null);
                g.setCategoria(new Categoria(rs.getInt("CATEGORIA_ID"), rs.getString("CATEGORIA_NOMBRE")));
                out.add(g);
            }
        }
        return out;
    }

    public List<Gasto> findByCategoria(int categoriaId) throws Exception {
        String sql = "SELECT g.ID, g.CONCEPTO, g.IMPORTE, g.DIA_SEMANA, g.FECHA_ALTA, " +                      "c.ID AS CATEGORIA_ID, c.NOMBRE AS CATEGORIA_NOMBRE " +                      "FROM GASTO g JOIN CATEGORIA c ON c.ID = g.CATEGORIA_ID " +                      "WHERE c.ID = ? " +                      "ORDER BY g.FECHA_ALTA DESC, g.ID DESC";
        List<Gasto> out = new ArrayList<>();
        try (Connection con = conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, categoriaId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Gasto g = new Gasto();
                    g.setId(rs.getInt("ID"));
                    g.setConcepto(rs.getString("CONCEPTO"));
                    g.setImporte(rs.getBigDecimal("IMPORTE"));
                    g.setDiaSemana(rs.getInt("DIA_SEMANA"));
                    Date d = rs.getDate("FECHA_ALTA");
                    g.setFechaAlta(d != null ? d.toLocalDate() : null);
                    g.setCategoria(new Categoria(rs.getInt("CATEGORIA_ID"), rs.getString("CATEGORIA_NOMBRE")));
                    out.add(g);
                }
            }
        }
        return out;
    }

    public BigDecimal sumAll() throws Exception {
        String sql = "SELECT NVL(SUM(IMPORTE), 0) AS TOTAL FROM GASTO";
        try (Connection con = conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
				return rs.getBigDecimal("TOTAL");
			}
        }
        return BigDecimal.ZERO;
    }

    public BigDecimal sumByCategoria(int categoriaId) throws Exception {
        String sql = "SELECT NVL(SUM(IMPORTE), 0) AS TOTAL FROM GASTO WHERE CATEGORIA_ID = ?";
        try (Connection con = conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, categoriaId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
					return rs.getBigDecimal("TOTAL");
				}
            }
        }
        return BigDecimal.ZERO;
    }

    public int diaMayorGasto() throws Exception {
        String sql = "SELECT DIA_SEMANA FROM (" +                      "SELECT DIA_SEMANA, SUM(IMPORTE) AS TOTAL FROM GASTO GROUP BY DIA_SEMANA ORDER BY TOTAL DESC" +                      ") WHERE ROWNUM = 1";
        try (Connection con = conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
				return rs.getInt("DIA_SEMANA");
			}
        }
        return -1;
    }
}

