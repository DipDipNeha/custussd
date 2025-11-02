package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.pscs.moneyx.util.ConnectionHelper;

public class IndeminityrequestAccept {

	
	public static  boolean customeraccept(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean bool = false;
		String Query=null;
		//String Querypin=null;

		try {
			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			 Query = "UPDATE MOB_CUSTOMER_MASTER SET INDEMNITY_FLAG='A',INDEMINITY_ACCEPT_DATE=sysdate WHERE ID=(SELECT CUST_ID FROM MOB_CONTACT_INFO WHERE MOBILE_NUMBER=?)";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1,mobileNo);
			int count=pstmt.executeUpdate();
			if(count>0)
			{
				bool = true;
			}
			else
			{
				bool = false;
			}
			conn.commit();
			System.out.println("INDEMITY ACCEPT STATUS : "+bool);
			
		} catch (SQLException  ex) {
			try {
				conn.rollback();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		customeraccept("2348039611225");
	}

}
