package in.sp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Objects;

import in.sp.beans.User;
import in.sp.dbcon.dbconnection;

// DAO CLASS
public class logindao 
{
	public User logindaoo(String email,String pass) 
	{
        User u = null;
        try 
        {
        	Connection con=dbconnection.getconnection();
        	PreparedStatement ps = con.prepareStatement("SELECT * FROM register WHERE email=? AND password=?");

        	
			ps.setString(1, email);
			ps.setString(2, pass);
		
			ResultSet rs=ps.executeQuery();
			
			if(rs.next()) 
			{
				 u=new User();
				u.setName(rs.getString("name"));
				u.setEmail(rs.getString("email"));
				u.setPassword(rs.getString("password"));
				u.setCity(rs.getString("city"));
				u.setCollege(rs.getString("college"));
				u.setSection(rs.getString("section"));
			}
		} 
        catch (Exception e)
        {
			e.printStackTrace();
		}

       

        return u;
    }
}
