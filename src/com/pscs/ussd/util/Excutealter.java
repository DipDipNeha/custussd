package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.pscs.moneyx.util.ConnectionHelper;

public class Excutealter {

	
	public static  boolean alterexcute(String qry) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		int count=0;
		try {
			conn = ConnectionHelper.getConnection();
			pstmt = conn.prepareStatement(qry);
			  count=pstmt.executeUpdate();
			  if(count>0)
			  {
				  bool=true;
			  }
			  System.out.println("Alter Status --->"+bool);
		} catch (SQLException  ex) {

			ex.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(alterexcute(""));
	}

}
