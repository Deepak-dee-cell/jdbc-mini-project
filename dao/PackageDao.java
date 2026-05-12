package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import controller.Dataconnector;

public class PackageDao {

	public void adoptDog(int userid,int dogid) {
		Connection con= Dataconnector.getConnection();
		
		String adopt="insert into adoptions values(?,?)";
		
		try {
			PreparedStatement ps=con.prepareStatement(adopt);
			ps.setInt(1, userid);
			ps.setInt(2, dogid);
			
			ps.executeUpdate();
			System.out.println("dog adopted successfully");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public void returndog(int userid,int dogid) {
		Connection con=Dataconnector.getConnection();
		
		String delete="delete from adoptions where usedid=? and dogid=?";
		try {
			PreparedStatement ps=con.prepareStatement(delete);
			ps.setInt(1,userid);
			ps.setInt(2, dogid);
			
			String update="update dogs set  status='available' where dogid=?";
			PreparedStatement ps2=con.prepareStatement(update);
			ps2.setInt(1, dogid);
			ps2.executeUpdate();
			System.out.println("dog returned successfully");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
