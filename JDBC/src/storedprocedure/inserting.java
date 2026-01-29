package storedprocedure;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Scanner;

public class inserting {

	public static void main(String[] args) {
		Connection con = null;
		CallableStatement  cs= null; 
		ResultSet rs = null;
		Scanner sc = new Scanner(System.in);
		
		String drive ="com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/purna?user=root&password=Purna@2004";
		String sql = "call addbank(?,?,?,?)";
		
		try {
			Class.forName(drive);
			 con= DriverManager.getConnection(url);
			 cs=con.prepareCall(sql);
			 System.out.println("enter details");
			 int accnum = sc.nextInt();
			 String name = sc.next();
			 String pass = sc.next();
			 int balance = sc.nextInt();
			 
			 cs.setInt(1, accnum);
			 cs.setString(2,name);
			 cs.setString(3, pass);
			 cs.setInt(4, balance);
			 
			 
			 boolean res = cs.execute();
			 if(res == true) {
				 rs = cs.getResultSet();
				 while(rs.next()) {
					 System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));
				 }
			 } else {
				 int nora = cs.getUpdateCount();
				 System.out.println(nora+"row's affected");
			 }
			
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
			finally {
				try {
					if(con!= null) con.close();
					if(cs!= null) cs.close();
					if(sc!= null) sc.close();
				} catch (Exception e2) {
					// TODO: handle exception
				}
			}
		
		
	}

}
