package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Categoria;
import model.Lugar;

public class DAOFiltros {
	
	public List<Lugar> getLugaresFiltradosPorProvincia(Connection con, long idProvincia){
		ResultSet rs;
		List<Lugar> lugares = new ArrayList<Lugar>();
		try {
			String ordenSql = "SELECT * from lugar where provincia = ?";
			
			PreparedStatement ps = con.prepareStatement(ordenSql);
			
			ps.setLong(1,idProvincia);
			
			rs = ps.executeQuery();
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
			ps.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("Error DAO.\n"+e.getMessage());
		}
		return lugares;
	}
	
	public List<Lugar> getLugaresFiltradosPorCategoria(Connection con, long idCategoria){
		ResultSet rs;
		List<Lugar> lugares = new ArrayList<Lugar>();
		try {
			String ordenSql = "SELECT * from lugar where categoria = ?";
			
			PreparedStatement ps = con.prepareStatement(ordenSql);
			
			ps.setLong(1,idCategoria);
			
			rs = ps.executeQuery();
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
			ps.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("Error DAO.\n"+e.getMessage());
		}
		return lugares;
	}
	
	
	public List<Lugar> getLugaresFiltradosPorCategoriaProvincia(Connection con, long idCategoria, long idProvincia){
		ResultSet rs;
		List<Lugar> lugares = new ArrayList<Lugar>();
		try {
			String ordenSql = "SELECT * from lugar where categoria = ? and provincia = ?";
			
			PreparedStatement ps = con.prepareStatement(ordenSql);
			
			ps.setLong(1,idCategoria);
			ps.setLong(2,idProvincia);

			
			rs = ps.executeQuery();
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
			ps.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("Error DAO.\n"+e.getMessage());
		}
		return lugares;
	}
	
	public List<Lugar> getLugaresFiltradosPorFavorito(Connection con){
		ResultSet rs;
		List<Lugar> lugares = new ArrayList<Lugar>();
		try {
			String ordenSql = "SELECT * from lugar where fav = 1";
			
			PreparedStatement ps = con.prepareStatement(ordenSql);
			
			
			rs = ps.executeQuery();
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
			ps.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("Error DAO.\n"+e.getMessage());
		}
		return lugares;
	}
	

}
