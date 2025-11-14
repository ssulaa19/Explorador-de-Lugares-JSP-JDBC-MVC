package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Categoria;
import model.Lugar;
import model.Provincia;


public class DAOPrincipal {
	
	public List<Provincia> getProvincias(Connection con){
		ResultSet rs;
		List<Provincia> provincias = new ArrayList<Provincia>();
		Statement st;
		try {
			st = con.createStatement();
			String ordenSql = "SELECT * from provincia ";
			
			rs = st.executeQuery(ordenSql);
			while (rs.next()) {
				Provincia provincia = new Provincia();
				provincia.setId(rs.getInt("ID"));
				provincia.setNombre(rs.getString("NOMBRE"));
				provincia.setImagen(rs.getString("IMAGEN"));
				provincia.setFolleto(rs.getString("FOLLETO"));

				provincias.add(provincia);
			}
			rs.close();
			st.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("Error DAO.\n"+e.getMessage());
		}
		return provincias;
	}
	
	
	public List<Categoria> getCategorias(Connection con){
		ResultSet rs;
		List<Categoria> categorias = new ArrayList<Categoria>();
		Statement st;
		try {
			st = con.createStatement();
			String ordenSql = "SELECT * from categoria";
			
			rs = st.executeQuery(ordenSql);
			while (rs.next()) {
				Categoria categoria = new Categoria();
				categoria.setId(rs.getInt("ID"));
				categoria.setNombre(rs.getString("NOMBRE"));
				categoria.setImagen(rs.getString("IMAGEN"));

				categorias.add(categoria);
			}
			rs.close();
			st.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("Error DAO.\n"+e.getMessage());
		}
		return categorias;
	}
	
	
	public List<Lugar> getLugares(Connection con){
		ResultSet rs;
		List<Lugar> lugares = new ArrayList<Lugar>();
		Statement st;
		try {
			st = con.createStatement();
			String ordenSql = "SELECT * from lugar";
			
			rs = st.executeQuery(ordenSql);
			while (rs.next()) {
				Lugar lugar = new Lugar();
				lugar.setId(rs.getInt("ID"));
				lugar.setNombre(rs.getString("NOMBRE"));
				lugar.setImagen(rs.getString("IMAGEN"));
				lugar.setCategoria(rs.getLong("CATEGORIA"));
				lugar.setProvincia(rs.getLong("PROVINCIA"));
				lugar.setFav(rs.getLong("FAV"));


				lugares.add(lugar);
			}
			rs.close();
			st.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("Error DAO.\n"+e.getMessage());
		}
		return lugares;
	}

}
