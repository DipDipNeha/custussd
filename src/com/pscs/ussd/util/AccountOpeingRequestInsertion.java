package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;

import org.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;

public class AccountOpeingRequestInsertion {
	
	public static  int InsertAccountOpenDetails(JSONObject request)
	{

		int userid=-1;
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs=null;
		String qry=" insert into   (ID,DATEOFBIRTH,MNAME,PRODUCTCODE,INITIATORID,MOBNO,REQTYPE,USERNAME,BRANCH,GENDER,CHANNEL,FNAME,RMCODE,VERIFIERID,STATUS,LNAME,MOBILE,TRANSDATE,INITIAL_AMOUNT)"+
				" values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		//System.out.println("QRY: "+qry);
		try
		{
			java.util.Date date= new java.util.Date();
			System.out.println("request from Service request client : "+request);
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, request.getString("txnref"));
			pstmt.setString(2, request.getString("dateOfBirth"));
			pstmt.setString(3, request.getString("mname"));
			pstmt.setString(4, request.getString("productCode"));
			pstmt.setString(5, request.getString("initiatorID"));
			pstmt.setString(6, request.getString("mobno"));
			pstmt.setString(7, request.getString("reqtype"));
			pstmt.setString(8, request.getString("username"));
			pstmt.setString(9, request.getString("branch"));
			pstmt.setString(10, request.getString("gender"));
			pstmt.setString(11, request.getString("channel"));
			pstmt.setString(12, request.getString("fname"));
			pstmt.setString(13, request.getString("rmCoACCOUNT_OPEN_SAVE_DETAILSde"));
			pstmt.setString(14, request.getString("verifierID"));
			pstmt.setString(15, "S");
			pstmt.setString(16, request.getString("lname"));
			pstmt.setString(17, request.getString("mobileNo"));
			pstmt.setTimestamp(18, new Timestamp(date.getTime()));
			pstmt.setString(19, request.getString("initialAmount"));
			int count=pstmt.executeUpdate();
			connection.commit();
			System.out.println("count: :"+count);
			if(count>0)
			{
				return count;
			}
			else
			{
				return count;
			}
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return userid;
		
	}
	public static  String UpdateStatus(String request)
	{

		String userid=null;
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs=null;
		String qry="UPDATE ACCOUNT_OPEN_SAVE_DETAILS SET STATUS=? WHERE ID=?";
		//System.out.println("QRY: "+qry);
		try
		{
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, "C");
			pstmt.setString(2, request);
			
			int a=pstmt.executeUpdate();
			System.out.println(a);
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return userid;
		
	}
		
	}


