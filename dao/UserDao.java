package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import controller.Dataconnector;

public class UserDao {
        

     public  void registeruser(String name,String email,String password) {
    	 
    	 
  try {
    	 Connection con= Dataconnector.getConnection();
    	 String sql= "INSERT INTO users VALUES(?,?,?)";

			PreparedStatement pst=con.prepareStatement(sql);
			pst.setString(1,name);
			pst.setString(2,email);
			pst.setString(3,password);
			
			pst.executeUpdate();
			
			System.out.println("user registered succesfully");
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	 
    	 
     }

     public int login(String name,String email,String password) {
    	 int userId=-1;
    	 Connection con = Dataconnector.getConnection(); 
    	 String sql="SELECT * FROM users WHERE name=? and  email=? AND password=?"; 
    	 try {
			PreparedStatement ps = con.prepareStatement(sql);
			 ps.setString(1,name);
			 ps.setString(2,email);
			 ps.setString(3,password);
	    	 ResultSet rs = ps.executeQuery(); 
	    	 if(rs.next())
	    	 {  userId= rs.getInt("userid");
	    	      }
	    	 
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 return userId;
    	
     }
}
