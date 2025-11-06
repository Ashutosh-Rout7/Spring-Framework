package in.sp.dbcon;

import java.sql.Connection;
import java.sql.DriverManager;

public class dbconnection
{
	public static Connection getconnection()
	{
		Connection con=null;
		  try 
	        {
			  Class.forName("com.mysql.cj.jdbc.Driver");

		        // Connect to MySQL
		        con = DriverManager.getConnection(
		                "jdbc:mysql://localhost:3306/mvc_db",
		                "root",
		                "wj28@krhpsalu"
		        );
			} 
	        catch (Exception e)
	        {
				e.printStackTrace();
			}

		  return con;
	}

}
