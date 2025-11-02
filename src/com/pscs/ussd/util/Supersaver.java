package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.log4j.Logger;
import org.json.JSONException;
import org.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.SessionManger;
import com.pscs.moneyx.util.ConnectionHelper;

public class Supersaver {

	
private static Logger logger = Logger.getLogger(Supersaver.class);
	
	public static String supersaverInsert(JSONObject request) {
		boolean bool =false;
		Connection connection = null;
		PreparedStatement pstmt = null;
		int rs = 0;
		int count = 0;
		String status="";
		String username=null;
		String payref=null;
		String channel=null;
		String amount=null;
		String dbmAcccountNumber=null;
		String productid=null;
		String cust_id=null;
		int custcount=0;
		String Query = "insert into SUPER_SAVER_DET (SAVERID,DEBIT_ACCOUNTNUMBER,USERID,CHANNEL,DATETIME,AMOUNT,PRODUCTCODE,CUST_ID,CUSTOMER_NAME) VALUES(?,?,?,?,SYSDATE,?,?,?,?)";
		try {
			
			
			try {
				 username = request.getString("username");
				 payref = request.getString("payref");
				 channel = request.getString("channel");
				 amount =request.getString("amount");
				 dbmAcccountNumber =request.getString("dbmAcccountNumber");
				 productid =request.getString("productid");
				 cust_id=getcustid(username);
			} catch (org.json.JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
			custcount=getcustidcount(cust_id);
			System.out.println("Username"+"|"+username+"| Request:"+request.toString());
			if(custcount==1)
			{
				
				status="FAIL";
				
			}
			else
			{
				connection = ConnectionHelper.getConnection();
				connection.setAutoCommit(false);
				
				pstmt = connection.prepareStatement(Query);
				pstmt.setString(1, payref);
				pstmt.setString(2, dbmAcccountNumber);
				pstmt.setString(3, username);
				pstmt.setString(4, channel);
				pstmt.setString(5, amount);
				pstmt.setString(6, productid);
				pstmt.setString(7, cust_id);
				pstmt.setString(8, SessionManger.getcustomername(username));
				count = pstmt.executeUpdate();
				if(count>0)
				{
					status="SUCCESS";
				}
			}
				
			connection.commit();
			System.out.println("username:"+username+"|"+"final status: "+status);
			return status;
		} catch (SQLException ex) {
			try {
				connection.rollback();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
			return status;
		}
		finally
		{
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}

	}
	public static String getcustid(String userid) {
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs=null;
		String cust_id=null;
		String Query = "select CUST_ID from MOB_CONTACT_INFO where MOBILE_NUMBER=?";
		try {
			connection = ConnectionHelper.getConnection();
			connection.setAutoCommit(false);
			
			
			System.out.println("Username"+"|"+userid);
			
			pstmt = connection.prepareStatement(Query);
			pstmt.setString(1, userid);
			rs = pstmt.executeQuery();
			if(rs.next())
			{
				cust_id=rs.getString("CUST_ID");
			}
			connection.commit();
			System.out.println("cust_id:"+cust_id);
			return cust_id;
		} catch (SQLException ex) {
			try {
				connection.rollback();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
			return cust_id;
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}

	}
	public static int getcustidcount(String custid) {
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs=null;
		int custidcount=0;
		String Query = "select count(*) from SUPER_SAVER_DET where CUST_ID=?";
		try {
			connection = ConnectionHelper.getConnection();
			connection.setAutoCommit(false);
			
			
			System.out.println("custid"+"|"+custid);
			
			pstmt = connection.prepareStatement(Query);
			pstmt.setString(1, custid);
			rs = pstmt.executeQuery();
			if(rs.next())
			{
				custidcount=rs.getInt(1);
			}
			connection.commit();
			System.out.println("custidcount:"+custidcount);
			return custidcount;
		} catch (SQLException ex) {
			try {
				connection.rollback();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
			return custidcount;
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}

	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		JSONObject json=new JSONObject();
		
		try {
			json.put("payref", "12345673456");
			json.put("username", "2348077632629");
			json.put("channel", "USSD");
			json.put("amount", "100");
			json.put("dbmAcccountNumber", "000334532");
			json.put("productid", "XXXX");
			System.out.println(supersaverInsert(json));
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//System.out.println(supersaverInsert("2348036010740"));
		
	}

}
