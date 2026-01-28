package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Model;

public class DAO {
	
	public int register(Model emp) {
		int result=0;
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","sriram","root");
			System.out.println(con);
			PreparedStatement psmt=con.prepareStatement("insert into mvcinfo values(?,?,?,?,?,?)");
			psmt.setString(1,emp.getFirstname());
			psmt.setString(2,emp.getLastname());
			psmt.setString(3,emp.getUsername());
			psmt.setString(4,emp.getPassword());
			psmt.setString(5,emp.getAddress());
			psmt.setString(6,emp.getContact());
			
			result=psmt.executeUpdate();
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	
	}
	public int login(Model emp) {
		int result=0;
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","sriram","root");
			System.out.println(con);
			PreparedStatement psmt=con.prepareStatement("select * from mvcinfo where username=?,password=?");
			psmt.setString(1,emp.getUsername());
			psmt.setString(2, emp.getPassword());
			

			ResultSet rs=psmt.executeQuery();
			
			Model m=new Model();
			m.setUsername("rs");
			m.setPassword("rs");
			psmt.close();
			con.close();
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	
	
}
}
