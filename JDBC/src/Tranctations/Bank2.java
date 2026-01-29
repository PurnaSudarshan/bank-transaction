package Tranctations;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Bank2 {

	public static void main(String[] args)  {
		
		Scanner sc = new Scanner(System.in);
		
		Connection con = null;
		PreparedStatement ps1 = null;
		PreparedStatement ps2 = null;
		
		String driver = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/purna ? user = root & password = Purna@2004";
		String sql1 = "update bank set balance= balance - ? where accnum = ? and password = ?";
		String sql2 = "update bank set balance = balance + ? where accnum = ?";
		
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url);
			 ps1 = con.prepareStatement(sql1);
			 ps2 = con.prepareStatement(sql2);
			 
			 System.out.println("enter from acc num & pass");
			 int faccnum  =  sc.nextInt();
			 String pass = sc.next();
			 
			 System.out.println("enter to acc num");
			 int tnum  = sc.nextInt();
			 
			 System.out.println("enter the amount");
			 int amount = sc.nextInt();
			 		
			 ps1.setInt(1, amount);
			 ps1.setInt(2, faccnum);
			 ps1.setString(3, pass);
			 
			 ps2.setInt(1, amount);
			 ps2.setInt(2,tnum);
			 	/*IMP rollback operation also*/
			 	con.setAutoCommit(false);
			 	int rs1 = ps1.executeUpdate();			 	
			 	int rs2 = ps2.executeUpdate();
			 	
			 	if(rs1 == 1 && rs2 ==1 ) {
			 		con.commit();
			 		System.out.println("transaction successful");
			 	} else {
			 		con.rollback();
			 		System.out.println("transaction failed rollback");
			 	}
			 	
			 
		} catch (Exception e) {
			// TODO: handle exception
			try {
				if(con != null) {
					con.rollback();
				}
				
			} catch (Exception e3) {
				// TODO: handle exception
				e3.printStackTrace();
			}
			e.printStackTrace();
			
			
		} finally {
			try {
				if(con != null) con.close();
				if(ps1 != null) ps1.close();
				if(ps2 !=null) ps2.close();
			} catch (Exception e2) {
				// TODO: handle exception
				e2.printStackTrace();
			}
			
		}

	}

}
