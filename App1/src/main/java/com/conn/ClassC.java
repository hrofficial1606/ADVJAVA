package com.conn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;

public class ClassC {
	String url="jdbc:oracle:thin:@localhost:1521:ORCL";
	String user="system";
	String pass="system";
   void con()
   {
	   
	   try {
		   
		  Connection con   =DriverManager.getConnection(url,user,pass);
		       CallableStatement cst=con.prepareCall("{call insert_emp(?,?)}");
		     
		       cst.setInt(1, 101);
		       cst.setString(2, "raj");
		       cst.execute();
		   
		   
	   }catch(Exception e)
	   {
		  e.printStackTrace(); 
	   }
	   
	   
	   
	
     }
   
   public static void main(String[] args) {
	new ClassC().con();
}
}
