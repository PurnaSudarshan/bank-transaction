package firstjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;


				/*adding ROWS throught jdbc*/
public class demo3 {

	public static void main(String[] args) {
		Connection con = null;
		PreparedStatement ps = null;
		Scanner sc = new Scanner(System.in);
		
		
		String driver = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/company";
		String user = "root";
		String password = "Purna@2004";
		
		String sql = "insert into doctor values(?,?,?,?)";
		
		
		try { 
			Class.forName(driver);
			con = DriverManager.getConnection(url, user, password);
			 ps = con.prepareStatement(sql);
			  
			 int id = sc.nextInt();
			 String profession = sc.next();
				String name = sc.next();
				int age = sc.nextInt();
				
				ps.setInt(1, id);
				ps.setString(2,profession);
				ps.setString(3, name);
				ps.setInt(4, age);
				
				int rs = ps.executeUpdate();
				System.out.println(rs+"row's inserted");
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		finally {
			try {
				if(con != null) con.close();
				if(ps!= null)  ps.close();
				if(sc!= null) sc.close();
				
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}

}
