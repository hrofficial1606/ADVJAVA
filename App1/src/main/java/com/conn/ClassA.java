package com.conn;

import java.sql.Connection;
import java.sql.DriverManager;

public class ClassA 
{   
	String url="jdbc:oracle:thin:@localhost:1521:ORCL";
	String user="system";
	String pass="system";
    void con()
    {
    	try {
    		   Class.forName("oracle.jdbc.OracleDriver");
    		 Connection con = DriverManager.getConnection(url, user, pass);
    	    System.out.println("con created ");
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
    }
    
    public static void main(String[] args) {
		new ClassA().con();
	}
}
