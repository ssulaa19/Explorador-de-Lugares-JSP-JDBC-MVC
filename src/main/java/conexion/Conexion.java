package conexion;

import java.sql.Connection;
import java.sql.SQLException;

import oracle.jdbc.pool.OracleConnectionPoolDataSource;


public class Conexion {
    public static Connection conecta(){
		// change username password please
 
        OracleConnectionPoolDataSource ocpds;
        Connection con=null;
       	try {
			ocpds=new OracleConnectionPoolDataSource();
		    ocpds.setURL(url);
		    con=ocpds.getConnection();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("Error Conexion.\n"+e.getMessage());
		}
       	if (con!=null) System.out.println("Successful Conexion.");

       	return con;
    }
}
