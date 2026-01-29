package Tranctations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Bank1 {

	public static void main(String[] args) {
		Connection con = null;
		PreparedStatement ps1 = null;
		PreparedStatement ps2 = null;
		
		String drive = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/purna?user=root&password=Purna@2004";
		String sql1 = "update bank set balance = balance-? where accnum=? and password=?";
		String sql2 = "update bank set balance = balance+? where accnum=?"; 
				Scanner sc = new Scanner(System.in);
				
		
		try {
			Class.forName(drive);
			con = DriverManager.getConnection(url);
			ps1= con.prepareStatement(sql1);
			ps2 = con.prepareStatement(sql2);
		System.out.println("enter From acc & pass");
			int facc = sc.nextInt();
			String pass = sc.next();
			
			System.out.println("enter TO acc");
			int tacc = sc.nextInt();
			
			System.out.println("enter amount to transfer");
			int amount = sc.nextInt();
			
			ps1.setInt(1, amount);
			ps1.setInt(2, facc);
			ps1.setString(3, pass);
			
			ps2.setInt(1, amount);
			ps2.setInt(2, tacc);
			
			//**IMP while dealing with transcation
				con.setAutoCommit(false);
			 int rs1= ps1.executeUpdate();
			 System.out.println(rs1);
			int rs2= ps2.executeUpdate();
			System.out.println(rs2+"rows affected");
			con.commit();
			
		} catch (Exception e) {
			try {
				con.rollback();
			} catch (Exception e2) {
				// TODO: handle exception
			e2.printStackTrace();
			}
		e.printStackTrace();
		}
		finally {
			if(con!=null)
				try {
					con.close();
					if(ps1!= null)  ps1.close();
					if(ps2!=null) ps2.close();
					if(sc!=null) sc.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
		}
		
	}

}
