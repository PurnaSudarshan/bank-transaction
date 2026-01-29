package firstjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;



/*deleting row through jdbc*/
public class demo4 {

	public static void main(String[] args) {
				Connection con = null;
				PreparedStatement ps = null;
				Scanner sc = new Scanner(System.in);
				
				String drive = "com.mysql.cj.jdbc.Driver";
				String url= "jdbc:mysql://localhost:3306/collage?user=root&password=Purna@2004";
				String sql = "delete from sub_id where sub_code = ?";
		
			try {
				Class.forName(drive);
				 con = DriverManager.getConnection(url);
				ps  = con.prepareStatement(sql);
				
				int uid = sc.nextInt();
				ps.setInt(1, uid);
				
				  int rs = ps.executeUpdate();
				  
				  System.out.println(rs+"row's Deleted");
				
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			finally {
				try {
					if(con!=null) con.close();
					if(ps!=null) ps.close();
					if(sc!=null) sc.close();
						
				} catch (Exception e2) {
					// TODO: handle exception
					e2.printStackTrace();
				}
			}

	}

}
