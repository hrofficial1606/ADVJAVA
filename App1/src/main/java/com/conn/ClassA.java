package com.conn;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class ClassA 
{   
	String url="jdbc:oracle:thin:@localhost:1521:ORCL";
	String user="system";
	String pass="system";
	String sql ="insert into emp values(102,'jhon')";
	String sql1 ="select * from emp";
    void con()
    {
    	try {
    		   Class.forName("oracle.jdbc.OracleDriver");
    		 Connection con = DriverManager.getConnection(url, user, pass);
    	    System.out.println("con created ");
    	   Statement  st = con.createStatement();
    	         /*  int a=  st.executeUpdate(sql);
    	          if(a!=0)
    	          {
    	        	  System.out.println("data   insarted ");
    	          }
    	          
    	          
    	           boolean a = st.execute(sql);
    	   
    	          if(a)
    	          {
    	        	  System.out.println("data insarted ");
    	          }
    	          
    	          
    	          */
    	   ResultSet rs = st.executeQuery(sql1);
    	   while (rs.next()) {
			System.out.println("id  :  "+ rs.getInt(1)+"    name  :="+rs.getString(2));
			
		}
    	    
    	    
    	    
    	    
    	    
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
