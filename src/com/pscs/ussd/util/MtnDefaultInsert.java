package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.SessionManger;
import com.pscs.moneyx.util.ConnectionHelper;

public class MtnDefaultInsert extends Utilities implements CoreConstants {

	private static Logger logger = Logger.getLogger(MtnDefaultInsert.class);
	public static boolean insertmtndefaultinsert(JSONObject requestparams) {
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
		try {
			connection = ConnectionHelper.getConnection();
			connection.setAutoCommit(false);
			
			try {
				String barnch=SessionManger.getprimaryAcBranchcode(requestparams.getString(REQUEST_KEY_MSISDN));
				username = requestparams.getString(REQUEST_KEY_MSISDN);
				payref = Utilities.getfundtransferPayRef();
				 channel = "USSD";
				 flowid = requestparams.getString(REQUEST_KEY_SESSIONID);
				 //oType =requestparams.has("otype")?requestparams.getString("otype"):"";
				 oType =requestparams.getString(REQUEST_KEY_MNOID);
				 amount ="0";
				 fromAcccountNumber =SessionManger.getacc(requestparams.getString(REQUEST_KEY_MSISDN));
				 branchCode =barnch==null?"NA":barnch;
				 description ="first request of the MTN operator";
				 servicecode="DEFAILT";
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			String txnAmt=null;
			System.out.println(username+"|"+flowid+"| Request:"+requestparams.toString());
			String Query = "insert into CONDITIONAL_DEBIT_TBL (PAYMET_REF_NO,BRANCH_CODE,AMOUNT,FEE,SERVICECODE,CHANNEL"
					+ ",SERVICEID,FROMMOBILE,TOMOBILE,ACCCOUNTNUMBER,USERNAME,TRANS_DTTM,CALLERDESC,STATUS,REQUEST,RESPONSE,"
					+ "RESPCODE,RESDESC,FLOW_ID,OTYPE,RECEIVED_FROM) VALUES(?,?,?,?,?,?,?,?,?,?,?,sysdate,?,?,?,?,?,?,?,?,?)";
			pstmt = connection.prepareStatement(Query);
			pstmt.setString(1, payref);
			pstmt.setString(2, branchCode);
			pstmt.setString(3, amount);
			pstmt.setString(4, "");
			pstmt.setString(5, servicecode);
			pstmt.setString(6, channel);
			pstmt.setString(7, "");
			pstmt.setString(8, "");
			pstmt.setString(9, "");
			pstmt.setString(10, fromAcccountNumber);
			pstmt.setString(11, username);
			pstmt.setString(12, description);
			pstmt.setString(13, "O");
			pstmt.setString(14, "");
			pstmt.setString(15, "");
			pstmt.setString(16, "");
			pstmt.setString(17, "");
			pstmt.setString(18, flowid);
			pstmt.setString(19, oType);
			pstmt.setString(20, "D");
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
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
