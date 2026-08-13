package com.conn;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class ClassB {
	Scanner sc = new Scanner(System.in);
	String url="jdbc:oracle:thin:@localhost:1521:ORCL";
	String user="system";
	String pass="system";
	 void con()
	 {    
		 System.out.println("Enter id you wana search");
		 int id = sc.nextInt();
		 try {
			 
			 Class.forName("oracle.jdbc.OracleDriver");
			Connection con = DriverManager.getConnection(url,user,pass);
			  PreparedStatement pst = con.prepareStatement("select * from emp where NO =?");
			    pst.setInt(1, id);
			    
			    ResultSet rs = pst.executeQuery();
			    
			    while(rs.next())
			    {
			    	System.out.println("id  :  "+rs.getInt(1)+"       Name :  "+rs.getString(2));
			    }
			
			
			
			
			/*
			    PreparedStatement pst = con.prepareStatement("insert into emp values(?,?)");
			  pst.setInt(1, 104);
			  pst.setString(2, "Sham");
			  pst.executeUpdate();
			  
			System.out.println("Data entared");
			
			 
			 
			 * */
			
			
			
			
			
		 }
		 catch(Exception e)
		 {
			 e.printStackTrace();
		 }
		 
		 if(id==0) {
			 return;
		 }
		 else {
			 this.con();
		 }
		 
		
	 }
     public static void main(String[] args) {
		new ClassB().con();
	}
	 
	 
	 
	 
}
