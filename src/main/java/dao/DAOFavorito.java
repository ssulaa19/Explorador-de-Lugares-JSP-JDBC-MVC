package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Lugar;

public class DAOFavorito {
	
	public void agregarLugarFavorito(Connection con, long idProvincia){
		ResultSet rs;
		List<Lugar> lugares = new ArrayList<Lugar>();
		try {
			String ordenSql = "update lugar set fav = 1 where id = ?";
			
			PreparedStatement ps = con.prepareStatement(ordenSql);
			
			ps.setLong(1,idProvincia);

			
			rs = ps.executeQuery();

			rs.close();
			ps.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("Error DAO.\n"+e.getMessage());
		}
	}
	
	public void quitarLugarFavorito(Connection con, long idProvincia){
		ResultSet rs;
		List<Lugar> lugares = new ArrayList<Lugar>();
		try {
			String ordenSql = "update lugar set fav = 0 where id = ?";
			
			PreparedStatement ps = con.prepareStatement(ordenSql);
			
			ps.setLong(1,idProvincia);

			
			rs = ps.executeQuery();

			rs.close();
			ps.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("Error DAO.\n"+e.getMessage());
		}
	}
	
	

}
