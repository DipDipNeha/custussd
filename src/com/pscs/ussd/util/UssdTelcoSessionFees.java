package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.ResourceBundle;
import java.util.UUID;

import org.apache.log4j.Logger;
import org.json.JSONException;
import org.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.SessionManger;
import com.pscs.moneyx.util.ConnectionHelper;

public class UssdTelcoSessionFees extends Utilities implements CoreConstants {
	
private static Logger logger = Logger.getLogger(UssdTelcoSessionFees.class);

	public static boolean telcosessiofeeinsertion(org.json.JSONObject request) {
		boolean bool =false;
		Connection connection = null;
		PreparedStatement pstmt = null;
		int rs = 0;
		boolean status = false;
		String username=null;
		String payref=null;
		String channel=null;
		String flowid=null;
		String oType=null;
		String amount=null;
		String fromAcccountNumber=null;
		String branchCode=null;
		String description=null;
		String servicecode=null;
		//String BAL_FEE="7.51";
		
		String BAL_FEE="6.98"; //new fee

		try {
			connection = ConnectionHelper.getConnection();
			connection.setAutoCommit(false);
			
			try {
				 username = request.getString("username");
				// payref = request.getString("payref");
				 payref=UUID.randomUUID().toString().replaceAll("-", "").substring(0, 20);
				 channel = request.getString("channel");
				 flowid = request.getString("flowid");
				 oType =request.has("otype")?request.getString("otype"):"";
				 amount =request.has("amount")?request.getString("amount"):"";
				 fromAcccountNumber =request.has("fromAcccountNumber")?request.getString("fromAcccountNumber"):"";
				 branchCode =request.has("branchCode")?request.getString("branchCode"):"";
				 description =request.has("description")?request.getString("description"):"";
				 servicecode=request.has("servicecode")?request.getString("servicecode"):"";
			} catch (org.json.JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			System.out.println(username+"|"+flowid+"| Request:"+request.toString());
			String Query = "insert into TELCO_FEE_SESSIONS (PAYMET_REF_NO,BRANCH_CODE,AMOUNT,FEE,SERVICECODE,CHANNEL"
					+ ",SERVICEID,FROMMOBILE,TOMOBILE,ACCCOUNTNUMBER,USERNAME,TRANS_DTTM,CALLERDESC,STATUS,REQUEST,RESPONSE,"
					+ "RESPCODE,RESDESC,FLOW_ID,OTYPE,RECEIVED_FROM,RETRY_COUNT) VALUES(?,?,?,?,?,?,?,?,?,?,?,sysdate,?,?,?,?,?,?,?,?,?,?)";
			pstmt = connection.prepareStatement(Query);
			pstmt.setString(1, payref);
			pstmt.setString(2, branchCode);
			pstmt.setString(3, amount);
			pstmt.setString(4, BAL_FEE);
			pstmt.setString(5, servicecode);
			pstmt.setString(6, channel);
			pstmt.setString(7, "");
			pstmt.setString(8, "");
			pstmt.setString(9, "");
			pstmt.setString(10, fromAcccountNumber);
			pstmt.setString(11, username);
			//pstmt.setString(12, description);
			pstmt.setString(12, getTelco(oType)+" USSD charge for "+getDate());
			pstmt.setString(13, "O");
			pstmt.setString(14, "");
			pstmt.setString(15, "");
			pstmt.setString(16, "");
			pstmt.setString(17, "");
			pstmt.setString(18, flowid);
			pstmt.setString(19, oType);
			pstmt.setString(20, "D");
			pstmt.setString(21, "0");
			status = !pstmt.execute();
			connection.commit();
			System.out.println("Final Status ["+status+"]");
			return bool;
		} catch (SQLException ex) {
			try {
				connection.rollback();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
			return bool;
		}
		finally
		{
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}

	}
	
	
	public static String getTelco(String input)
	{
		String prdcode="";
		HashMap map = new HashMap();
		map.put("OPID1", "Etisalat");
		map.put("OPID2", "Glo");
		map.put("OPID3", "Airtel");
		map.put("OPID4", "MTN");
		prdcode=(String)map.get(input);
		return prdcode;
		
	}
	
	 public static String getDate()
	 {
		 
		  Date date = new Date();
		  
		  SimpleDateFormat formate = new SimpleDateFormat("ddMMyyyy");
		  
		  return formate.format(date);
		  
	 }
	public static void main(String[] args) {
		
		JSONObject request1=new JSONObject();
		
		try {
			request1.put("servicecode", "CL_OB_GETSTATUS");
			request1.put("channel", "USSD");
			request1.put("otype", "OPID1");
			request1.put("fromAcccountNumber", SessionManger.getacc("2348028512049"));
			request1.put("amount", "0");
			request1.put("branchCode", SessionManger.getprimaryAcBranchcode("2348028512049"));
			request1.put("username", "2348028512049");
			request1.put("flowid", "23123123");
			request1.put("description", "charging fee for CARDLESS CASH TOKEN STATUS");//FORCE_DEBIT
			request1.put("payref", Utilities.getfundtransferPayRef());
			System.out.println(telcosessiofeeinsertion(request1));
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println(getTelco("OPID3"));
	}
	
	
}
