package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Random;

import org.json.JSONException;
import org.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;

public class DebitCardRequestUtility {

	
	public static String getcardtype(String intput)
	{
		String prdcode="";
		HashMap map = new HashMap();
		map.put("1", "Verve");
		map.put("2", "Mastercard");
		prdcode=(String)map.get(intput);
		return prdcode;
		
	}
	
	public static boolean DebitcardRequestInsert(JSONObject request) {
		boolean bool =false;
		Connection connection = null;
		PreparedStatement pstmt = null;
		boolean status = false;
		String payref=null;
		
		try {
			System.out.println("Debit-card-request-data-->"+request);
			Timestamp timestamp = new Timestamp(System.currentTimeMillis());
			connection = ConnectionHelper.getConnection();
			connection.setAutoCommit(false);
			payref=""+String.valueOf(Math.abs(new Random().nextLong()));
			String Query = "insert into DEBIT_CARD_REQUEST (REQUEST_ID,ACCOUNT_NUMBER,CUSTOMER_NAME,PHONE_NUMBER,CARD_TYPE,CHANNEL,DATE_OF_REQUEST,STATUS,TIME_OF_REQUEST) "
					+ "VALUES(?,?,?,?,?,?,sysdate,?,?)";
			pstmt = connection.prepareStatement(Query);
			
			try {
				pstmt.setString(1, payref);
				pstmt.setString(2, request.getString("accountNumber"));
				pstmt.setString(3, request.getString("accountName"));
				pstmt.setString(4, request.getString("mobilenumber"));
				pstmt.setString(5, request.getString("cardType"));
				pstmt.setString(6, request.getString("channel"));
				pstmt.setString(7, "O");
				pstmt.setTimestamp(8, timestamp);
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			status = !pstmt.execute();
			connection.commit();
			System.out.println("Final Status ["+status+"]");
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
	
	public static  String getcustomername(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String cust_name =null;
		
		try {
			conn = ConnectionHelper.getConnection();
			
			String Query = 	"select FIRST_NAME from  MOB_CUSTOMER_MASTER WHERE ID=(SELECT CUST_ID FROM MOB_CONTACT_INFO WHERE MOBILE_NUMBER=?)";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if(rs.next()) 
			{
				cust_name = rs.getString("FIRST_NAME");

			}
		} catch (SQLException  ex) {

			ex.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return cust_name;

	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		org.json.JSONObject request=new org.json.JSONObject();
		try {
			request.put("accountNumber", "0005534521");
			request.put("accountName", "janaki");
			request.put("mobilenumber", "234000000000");
			request.put("cardType", "Mastercard");
			request.put("channel", "USSD");
			System.out.println(DebitcardRequestInsert(request));
		} catch (org.json.JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//System.out.println(getcardtype("1"));
	}

}
