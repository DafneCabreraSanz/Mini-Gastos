package test;



import java.sql.Connection;
import java.sql.SQLException;

import Conexion.Conexion;


public class TestConexion {

	public static void main(String[] args) throws Exception {
		Conexion conexion= new Conexion();
		Connection con=null;
		try {
			con=conexion.getConexion();
			System.out.println("conexion abierta correctamente");
			con.close();
			System.out.println("conexion cerrada correctamente");
		} catch (SQLException e) {
			System.out.println("Tratamiento de error");
			System.out.println(e.toString());
		}
	}
	}
