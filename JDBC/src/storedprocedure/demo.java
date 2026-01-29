package storedprocedure;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Scanner;

public class demo {

	public static void main(String[] args) {
		Connection con = null;
		CallableStatement cs = null;
		ResultSet rs= null;
		Scanner sc = new Scanner(System.in);
		
		String drive = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/purna?user=root&password=Purna@2004";
		String sql = "call getbank(?)";
		try {
			Class.forName(drive);
			con=DriverManager.getConnection(url);
			 cs= con.prepareCall(sql);
			 
			 int bal = sc.nextInt();
			 cs.setInt(1, bal);
			 
			boolean  res=cs.execute();
			if(res == true) {
			rs	= cs.getResultSet();
			while(rs.next()) {
				System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));
			}
			}else {
				int nora=cs.getUpdateCount();
				System.out.println(nora+"row's Affected");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			try {
				if(con!=null) con.close();
					if(cs!=null) cs.close();
					if(rs!=null) cs.close();
					if(sc!= null) cs.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
				// TODO: handle exception
			}
		}
		
	}

}
