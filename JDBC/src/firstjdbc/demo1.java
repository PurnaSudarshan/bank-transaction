package firstjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;


		/* retreving total table from sql*/
public class demo1 {

	public static void main(String[] args) {
		try {
			//step-1
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("driver loaded");
			//step-2
		Connection	con = DriverManager.getConnection("jdbc:mysql://localhost:3306/collage", "root", "Purna@2004");
			System.out.println("connection got ");
			//step-3
			 Statement stm = con.createStatement();
			 System.out.println("Statement medium created");
			 // step-4
			 String sql = "select * from sub_id";
			 ResultSet rs= stm.executeQuery(sql);
			 System.out.println("query executed and resived reesultset");
			 //step-5
			 while(rs.next()) {
				 System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
			 }
			 
			 //step-6
			 con.close();
			 stm.close();
			 rs.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
 
}
