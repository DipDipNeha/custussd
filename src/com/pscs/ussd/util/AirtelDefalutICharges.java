package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.SessionManger;
import com.pscs.moneyx.util.ConnectionHelper;

public class AirtelDefalutICharges extends Utilities implements CoreConstants {

	
	private static Logger logger = Logger.getLogger(MtnDefaultInsert.class);
	public static boolean insertAirtedefaultchardge(JSONObject requestparams) {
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
				 description ="first request of the Airtel operator";
				 servicecode="DEFAILT";
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			connection = ConnectionHelper.getConnection();
			connection.setAutoCommit(false);
			
			String txnAmt=null;
			System.out.println(username+"|"+flowid+"| Request:"+requestparams.toString());
			String Query = "insert into CONDITIONAL_DEBIT_TBL (PAYMET_REF_NO,BRANCH_CODE,AMOUNT,FEE,SERVICECODE,CHANNEL"
					+ ",SERVICEID,FROMMOBILE,TOMOBILE,ACCCOUNTNUMBER,USERNAME,TRANS_DTTM,CALLERDESC,STATUS,REQUEST,RESPONSE,"
					+ "RESPCODE,RESDESC,FLOW_ID,OTYPE,RECEIVED_FROM) VALUES(?,?,?,?,?,?,?,?,?,?,?,sysdate,?,?,?,?,?,?,?,?,?)";
			pstmt = connection.prepareStatement(Query);
			pstmt.setString(1, payref);
			pstmt.setString(2, branchCode);
			pstmt.setString(3, amount);
			pstmt.setString(4, "5");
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
	
	
	
	public static boolean insertAirtelFeeDetatilsFinancial(org.json.JSONObject request) {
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
				 username = request.getString("username");
				 payref = request.getString("payref");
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
			
			String txnAmt=null;
			System.out.println(username+"|"+flowid+"| Request:"+request.toString());
			String Query = "insert into CONDITIONAL_DEBIT_TBL (PAYMET_REF_NO,BRANCH_CODE,AMOUNT,FEE,SERVICECODE,CHANNEL"
					+ ",SERVICEID,FROMMOBILE,TOMOBILE,ACCCOUNTNUMBER,USERNAME,TRANS_DTTM,CALLERDESC,STATUS,REQUEST,RESPONSE,"
					+ "RESPCODE,RESDESC,FLOW_ID,OTYPE) VALUES(?,?,?,?,?,?,?,?,?,?,?,sysdate,?,?,?,?,?,?,?,?)";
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
			pstmt.setString(13, "U");
			pstmt.setString(14, "");
			pstmt.setString(15, "");
			pstmt.setString(16, "");
			pstmt.setString(17, "");
			pstmt.setString(18, flowid);
			pstmt.setString(19, oType);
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
	
	public static boolean insertAirtelFailedFeeDetatilsFinancial(org.json.JSONObject request) {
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
				 username = request.getString("username");
				 payref = request.getString("payref");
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
			
			String txnAmt=null;
			System.out.println(username+"|"+flowid+"| Request:"+request.toString());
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
			pstmt.setString(13, "U");
			pstmt.setString(14, "");
			pstmt.setString(15, "");
			pstmt.setString(16, "");
			pstmt.setString(17, "");
			pstmt.setString(18, flowid);
			pstmt.setString(19, oType);
			pstmt.setString(20, "fail|service");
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
	
	public static boolean updateAirtelFeeDetatils(org.json.JSONObject request) {

		boolean bool =false;
		Connection connection = null;
		PreparedStatement pstmt = null;
		int rs = 0;
		boolean status = false;
		String username=null;
		String flowid=null;
		String amount=null;
		String description=null;
		String servicecode=null;
		try {
			connection = ConnectionHelper.getConnection();
			connection.setAutoCommit(false);
			
			try {
				 username = request.getString("username");
				 flowid = request.getString("flowid");
				 amount =request.has("amount")?request.getString("amount"):"";
				 description =request.has("description")?request.getString("description"):"";
				 servicecode=request.has("servicecode")?request.getString("servicecode"):"";
			} catch (org.json.JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			System.out.println(username+"|"+flowid+"| Request:"+request.toString());
			String Query = "UPDATE CONDITIONAL_DEBIT_TBL SET  AMOUNT = ?,CALLERDESC=?,SERVICECODE=?,RECEIVED_FROM=? WHERE FLOW_ID=? AND USERNAME = ?";
			pstmt = connection.prepareStatement(Query);
			//pstmt.setString(1, username);
			pstmt.setString(1, amount);
			pstmt.setString(2, description);
			pstmt.setString(3, servicecode);
			pstmt.setString(4, "S");
			pstmt.setString(5, flowid);
			pstmt.setString(6, username);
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
	
	public static boolean updateAirtelFeeformaintrasaction(org.json.JSONObject request) {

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
				 username = request.getString("username");
				 payref = request.getString("payref");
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
			
			String txnAmt=null;
			System.out.println(username+"|"+flowid+"| Request:"+request.toString());
			String Query = "UPDATE CONDITIONAL_DEBIT_TBL SET  AMOUNT = ?,CALLERDESC=?,SERVICECODE=?,RECEIVED_FROM=?,STATUS=? WHERE FLOW_ID=? AND USERNAME = ?";
			pstmt = connection.prepareStatement(Query);
			//pstmt.setString(1, username);
			pstmt.setString(1, amount);
			pstmt.setString(2, description);
			pstmt.setString(3, servicecode);
			pstmt.setString(4, "S");
			pstmt.setString(5, "U");
			pstmt.setString(6, flowid);
			pstmt.setString(7, username);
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
	
	public static boolean updatesessionfeeforOtherbank(org.json.JSONObject request) {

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
				 username = request.getString("username");
				 payref = request.getString("payref");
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
			
			String txnAmt=null;
			System.out.println(username+"|"+flowid+"| Request:"+request.toString());
			String Query = "UPDATE CONDITIONAL_DEBIT_TBL SET  AMOUNT = ?,CALLERDESC=?,SERVICECODE=?,RECEIVED_FROM=?,STATUS=? WHERE FLOW_ID=? AND USERNAME = ?";
			pstmt = connection.prepareStatement(Query);
			//pstmt.setString(1, username);
			pstmt.setString(1, amount);
			pstmt.setString(2, description);
			pstmt.setString(3, servicecode);
			pstmt.setString(4, "S");
			pstmt.setString(5, "O");
			pstmt.setString(6, flowid);
			pstmt.setString(7, username);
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
	
	public static boolean updateAirtelFeeFailMainTransaction(org.json.JSONObject request) {
		boolean bool =false;
		Connection connection = null;
		PreparedStatement pstmt = null;
		int rs = 0;
		boolean status = false;
		String username=null;
		String flowid=null;
		String amount=null;
		String description=null;
		String servicecode=null;
		String value=null;
		try {
			connection = ConnectionHelper.getConnection();
			connection.setAutoCommit(false);
			
			try {
				 username = request.getString("username");
				 flowid = request.getString("flowid");
				 amount =request.has("amount")?request.getString("amount"):"";
				 description =request.has("description")?request.getString("description"):"";
				 servicecode=request.has("servicecode")?request.getString("servicecode"):"";
				// value=getserviceFee(servicecode);
				 value="0";
			} catch (org.json.JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			System.out.println(username+"|"+flowid+"| Request:"+request.toString());
			String Query = "UPDATE CONDITIONAL_DEBIT_TBL SET  AMOUNT = ?,CALLERDESC=?,SERVICECODE=?,FEE=?,RECEIVED_FROM=? WHERE FLOW_ID=? AND USERNAME = ?";
			pstmt = connection.prepareStatement(Query);
			pstmt.setString(1, amount);
			pstmt.setString(2, description);
			pstmt.setString(3, servicecode);
			pstmt.setString(4, value);
			pstmt.setString(5, "F");
			pstmt.setString(6, flowid);
			pstmt.setString(7, username);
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
	
	public static boolean insertBalanceEnquiryDetaisl(org.json.JSONObject request) {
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
				 username = request.getString("username");
				 payref = request.getString("payref");
				 channel = request.getString("channel");
				 flowid = request.getString("flowid");
				 oType =request.has("otype")?request.getString("otype"):"";
				 amount =request.has("amount")?request.getString("amount"):"";
				 fromAcccountNumber =request.has("fromAcccountNumber")?request.getString("fromAcccountNumber"):"";
				// branchCode =request.has("branchCode")?request.getString("branchCode"):"";
				 branchCode ="234";
				 description =request.has("description")?request.getString("description"):"";
				 servicecode=request.has("servicecode")?request.getString("servicecode"):"";
			} catch (org.json.JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			String txnAmt=null;
			System.out.println(username+"|"+flowid+"| Request:"+request.toString());
			String Query = "insert into BAL_DEBIT_TBL (PAYMET_REF_NO,BRANCH_CODE,AMOUNT,FEE,SERVICECODE,CHANNEL"
					+ ",SERVICEID,FROMMOBILE,TOMOBILE,ACCCOUNTNUMBER,USERNAME,TRANS_DTTM,CALLERDESC,STATUS,REQUEST,RESPONSE,"
					+ "RESPCODE,RESDESC,FLOW_ID,OTYPE) VALUES(?,?,?,?,?,?,?,?,?,?,?,sysdate,?,?,?,?,?,?,?,?)";
			pstmt = connection.prepareStatement(Query);
			pstmt.setString(1, payref);
			pstmt.setString(2, branchCode);
			pstmt.setString(3, amount);
			pstmt.setString(4, "0");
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
	
	public static boolean updateAirtelFeeFailDetails(org.json.JSONObject request) {
		boolean bool =false;
		Connection connection = null;
		PreparedStatement pstmt = null;
		int rs = 0;
		boolean status = false;
		String username=null;
		String flowid=null;
		String amount=null;
		String description=null;
		String servicecode=null;
		String value=null;
		try {
			connection = ConnectionHelper.getConnection();
			connection.setAutoCommit(false);
			
			try {
				 username = request.getString("username");
				
				 flowid = request.getString("flowid");
				 amount =request.has("amount")?request.getString("amount"):"";
				 description =request.has("description")?request.getString("description"):"";
				 servicecode=request.has("servicecode")?request.getString("servicecode"):"";
				 value=getserviceFee(servicecode);
				 
				 
			} catch (org.json.JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			String txnAmt=null;
			System.out.println(username+"|"+flowid+"| Request:"+request.toString());
			String Query = "UPDATE CONDITIONAL_DEBIT_TBL SET  AMOUNT = ?,CALLERDESC=?,SERVICECODE=?,RECEIVED_FROM=? ,FEE=? WHERE FLOW_ID=? AND USERNAME = ?";
			pstmt = connection.prepareStatement(Query);
			//pstmt.setString(1, username);
			pstmt.setString(1, amount);
			pstmt.setString(2, description);
			pstmt.setString(3, servicecode);
			pstmt.setString(4, "F");
			pstmt.setString(5, value);
			pstmt.setString(6, flowid);
			pstmt.setString(7, username);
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

		//System.out.println("hello");
		org.json.JSONObject request=new org.json.JSONObject();
		try {
			request.put("servicecode", "BAl_DEBIT");//FUND_TRANS_OWN//FUND_TRANS_INTRA//BAL_ENQ
			request.put("channel", "USSD");
			request.put("otype", "OPID4");
			request.put("payref", Utilities.getfundtransferPayRef());
			request.put("fromAcccountNumber", "0005534521");
			request.put("amount", "");
			request.put("branchCode", "234");
			request.put("username", "2348033808725");
			request.put("flowid", "12344565432345561234");
			request.put("description", "charging fee for Balance enquiry");
			insertBalanceEnquiryDetaisl(request);
		} catch (org.json.JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	}
	public static  String getserviceFee(String servicecode) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		int count = 0;
		boolean status=false;
		String Query=null;
		String selQuery=null;
		String amt="0";

		try {
			conn = ConnectionHelper.getConnection();
			selQuery="SELECT VALUE FROM limit_fee_details where  TXN_CODE=? and rownum=1";
			pstmt = conn.prepareStatement(selQuery);

			pstmt.setString(1, servicecode);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				amt = rs.getString(1).trim()==null?"0":rs.getString(1).trim();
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
		return amt;

	}
	

}
