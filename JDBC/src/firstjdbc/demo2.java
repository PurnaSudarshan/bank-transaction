package firstjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
					/*retreving row from jdbc*/
public class demo2 { 
	public static void main(String[] args) {
	Connection con = null;
	PreparedStatement ps = null;
	Scanner sc = new Scanner(System.in);
	ResultSet rs = null;
	
		
		String dpath = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/myntra";
		String user ="root";
		String password ="Purna@2004";
		String sql = "select * from user where user_id = ?";
		
		
			try {
				Class.forName(dpath);
			con	= DriverManager.getConnection(url,user,password);
			ps = con.prepareStatement(sql);
			System.out.println("enter id to fetch the data");
			int uid = sc.nextInt();
				ps.setInt(1,uid);
				 rs = ps.executeQuery();
				 if(rs.next()) {
					 System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5)+" "+rs.getString(6) );
				 } else {
					 System.out.println("invalid id: "+uid);
				 }
				 
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			finally {
				
					try {
						if(con != null) con.close();
						if(ps != null) ps.close();
						if(rs != null) rs.close();
						if(sc != null) sc.close();
					} catch (SQLException e) {
						e.printStackTrace();
					}
			}
	}
	}


