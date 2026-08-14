package com.conn;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Savepoint;

import javax.swing.plaf.synth.SynthScrollBarUI;

public class ClassD {
	String url="jdbc:oracle:thin:@localhost:1521:ORCL";
	String user="system";
	String pass="system";
	
	void meth1()
	{
		try
		{
		    Connection con  =DriverManager.getConnection(url,user,pass);
			con.setAutoCommit(false);
			 PreparedStatement pst=con.prepareStatement("update account SET bal = bal-? where accno=?");
			
			   pst.setDouble(1, 5000);
			   pst.setInt(2, 101);
			   
			   pst.executeUpdate();
			   
			  
			  Savepoint sp = con.setSavepoint();
			   
			   PreparedStatement pst2 =  con.prepareStatement("update ccount SET bal = bal+? where accno=?");
			
					   
					   pst2.setDouble(1, 5000);
			   pst2.setInt(2, 102);
			   pst2.executeUpdate();
			   con.commit();
			   
			   pst.close();
			   pst2.close();
			   System.out.println("plz chaeck data");
			   con.rollback();
			   
		
			
		}catch(Exception e)
		{
			e.printStackTrace();
			
		}
		
		
		
	}
	public static void main(String[] args) {
	 new ClassD().meth1();
	}

}
