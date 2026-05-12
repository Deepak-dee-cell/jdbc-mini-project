package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import controller.Dataconnector;

public class DogDao {

	public void Availabledogs() {
		Connection con=Dataconnector.getConnection();
		
		String sql="SELECT * FROM dogs WHERE status = available";
		
		try {
			PreparedStatement ps=con.prepareStatement(sql);
			ResultSet rs=ps.executeQuery(sql);
		    System.out.println("what dog do u want");
		    
		    while(rs.next()) {
		    	System.out.println(rs.getInt("")
		    			+""+rs.getString("name")
		    			+""+rs.getString("breed")
		    	+""+rs.getInt("age"));
		    
		    }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
