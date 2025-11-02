package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.pscs.moneyx.util.ConnectionHelper;



public class GetuserID {
	
	public static String getUserID(String ussdId)
	{
		String userid=null;
		//String userid="CEVA";
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs=null;
		userid=ussdId;
		/*String qry="SELECT MA.USER_ID FROM MOB_CUSTOMER_MASTER MA ,MOB_CONTACT_INFO MCI WHERE MA.ID=MCI.CUST_ID and MCI.MOBILE_NUMBER=?";
		//System.out.println("QRY: "+qry);
		try
		{
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, ussdId);
			rs=pstmt.executeQuery();
			if(rs.next())
			{
				//userid=rs.getString(1);
				userid=ussdId;
			}
		}catch(Exception e)
		{
			e.printStackTrace();
		}*/
		return userid;
		
	}
	public static String getAGENTUserID(String MobileNo)
	{
		String userid=null;
		//String userid="CEVA";
		Connection connection = null;
		PreparedStatement pstmt = null;
		/*ResultSet rs=null;
		String qry="SELECT MA.USER_ID FROM MOB_CUSTOMER_MASTER MA ,MOB_CONTACT_INFO MCI WHERE MA.ID=MCI.CUST_ID and MCI.MOBILE_NUMBER=?";
		//System.out.println("QRY: "+qry);
		try
		{
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, MobileNo);
			rs=pstmt.executeQuery();
			if(rs.next())
			{
				//userid=rs.getString(1);
				userid=rs.getString(1)==null?MobileNo:rs.getString(1);
			}
		}catch(Exception e)
		{
			e.printStackTrace();
		}*/
		userid=MobileNo;
		return userid;
		
	}
	
	public static  String getmobileUser(String mobile) {
		String userid=null;
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs=null;
		String qry="SELECT MA.USER_ID as USERID FROM MOB_CUSTOMER_MASTER MA ,MOB_CONTACT_INFO MCI WHERE MA.ID=MCI.CUST_ID and MCI.MOBILE_NUMBER=?";
		try
		{
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, mobile);
			rs=pstmt.executeQuery();
			if(rs.next())
			{
				userid=rs.getString("USERID");
				
			}
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return userid;
	}

	public static void main(String args[])
	{
		String res=getmobileUser("2349070855568");
		System.out.println(res);
	}
}
