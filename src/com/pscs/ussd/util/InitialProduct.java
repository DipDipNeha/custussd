package com.pscs.ussd.util;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;



public class InitialProduct {


	public static JSONObject recharge4InitialProduct(JSONObject request)
	{
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		JSONObject response = new JSONObject();
		try {
			response.put("resCode", "99");
			response.put("resdesc", "Service System.out.println...");
			String userId=request.getString("userId");
			String channel=request.getString("channel");
			String ownMob=request.getString("ownMob");
			String otherMob=request.getString("otherMob");
			String amount=request.getString("amount");
			if(isSelfRecharge(ownMob, otherMob))
			{


				String limitAmount="";
				String txnCode="";
				String query ="";
				query="select max_amt,TXN_CODE from LIMIT_FEE_DETAILS lfd,LIMIT_FEE_MASTER lfm where lfd.REF_NUM=lfm.REF_NUM and lfm.PRODUCT='INIPRD'";
				System.out.println(query);
				conn = ConnectionHelper.getConnection();
				pstmt = conn.prepareStatement(query);
				rs = pstmt.executeQuery();
				if(rs.next())
				{
					limitAmount = rs.getString(1);
					txnCode = rs.getString(2);
					
				}
				System.out.println(limitAmount+"="+txnCode);
				if(Integer.parseInt(limitAmount)>Integer.parseInt(amount))
				{
					System.out.println("Amount is ok...");
					if(isValidAmount(userId, channel, amount, "SELF_RECHARGE"))
					{
						System.out.println("Caling paybill Services........");

					}
				}
				else
				{
					response.put("resCode", "66");
					response.put("resdesc", "Product Amount Limit Exceeded");
				}

			}
			else
			{
				response.put("resCode", "77");
				response.put("resdesc", "This service is not Allowed.Please contact Bank Adminstration.");
			}
		} catch (JSONException | SQLException e) {
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return response;
	}


	public static int isInitialProduct1(String userid,String channel)
	{
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		int resp =0;
		try {
			conn = ConnectionHelper.getConnection();
			String query ="";
			switch (channel) {

			case "USSD":
			{
				query ="select M_PRD_CODE  from MOB_CUSTOMER_MASTER MCM , MOB_CONTACT_INFO MCI "
						+ "where MCI.CUST_ID=MCM.id  and  MCI.MOBILE_NUMBER=?  and MCI.APP_TYPE='MOBILE'";
			}
			break;

			case "MOBILE":
			{
				query ="select M_PRD_CODE  from MOB_CUSTOMER_MASTER MCM , MOB_CONTACT_INFO MCI "
						+ "where MCI.CUST_ID=MCM.id and upper(MCM.USER_ID)=upper(?)  and APP_TYPE='MOBILE'";
			}
			break;

			default:
				break;
			}
			System.out.println(query);
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, userid);
			rs = pstmt.executeQuery();
			if(rs.next())
			{
				if("INIPRD".equals(rs.getString(1)))
				{
					resp=1;
				}
			}
			else
			{
				// customer does not exists.
				resp=2;
			}
			System.out.println("INIPRD: "+resp);

		} catch (SQLException e) {
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return resp;
	}
	public static boolean isInitialProduct(String userid,String channel)
	{
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool=false;
		try {
			conn = ConnectionHelper.getConnection();
			String query ="";
			switch (channel) {

			case "USSD":
			{
				query ="select M_PRD_CODE  from MOB_CUSTOMER_MASTER MCM , MOB_CONTACT_INFO MCI "
						+ "where MCI.CUST_ID=MCM.id  and  MCI.MOBILE_NUMBER=?  and MCI.APP_TYPE='MOBILE'";
			}
			break;

			case "MOBILE":
			{
				query ="select M_PRD_CODE  from MOB_CUSTOMER_MASTER MCM , MOB_CONTACT_INFO MCI "
						+ "where MCI.CUST_ID=MCM.id and upper(MCM.USER_ID)=upper(?)  and APP_TYPE='MOBILE'";
			}
			break;

			default:
				break;
			}
			System.out.println(query);
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, userid);
			rs = pstmt.executeQuery();
			if(rs.next())
			{
				if("INIPRD".equals(rs.getString(1)))
				{
					//bool=true;
					bool=false;
				}
			}
			System.out.println("INIPRD: "+bool);

		} catch (SQLException e) {
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;
	}


	public static boolean isValidAmount(String username,String channel , String txnAmt , String serviceCode) 
	{

		Connection connection = null;
		CallableStatement cstmt = null;
		boolean status = true;

		try {
			txnAmt = (txnAmt==null)?"0":txnAmt;
			username = username.toUpperCase();
			System.out.println("username ["+username+"] channel ["+channel+"] txnAmt["+txnAmt+"] serviceCode ["+serviceCode+"]");
			System.out.println(" pGetTxnSettings.pLimitCheck(?,?,?,?,?,?)");

			connection = ConnectionHelper.getConnection();
			cstmt = connection.prepareCall("{call pGetTxnSettings.pLimitCheck(?,?,?,?,?,?)}");

			cstmt.setString(1, username);
			cstmt.setString(2, channel ); //channel
			cstmt.setString(3, serviceCode);
			cstmt.setString(4, txnAmt);
			cstmt.registerOutParameter(5, Types.VARCHAR); //RetStr
			cstmt.registerOutParameter(6, Types.NUMERIC); //RetVal

			cstmt.executeQuery();
			int count = cstmt.getInt(6);
			String retstr = cstmt.getString(5);

			System.out.println("count ["+count+"] retstr ["+retstr+"]");
			System.out.println("count ["+count+"] retstr ["+retstr+"]");

			if(count<0)
				status=false;	
			System.out.println("Final Status ["+status+"]");

		} catch (SQLException sqle) {
			sqle.printStackTrace();
			System.out.println("|getServicePacksChildren| Exception occured.."+ sqle);
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("|getServicePacksChildren| Exception occured.."+ e);
		} finally {
			ConnectionHelper.closeCallableStatement(cstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return status;
	}


	public static boolean isSelfRecharge(String ownMob, String OtherMob)
	{
		//boolean bool=false;
		boolean bool=true;

		if(ownMob!=null && ownMob.trim().length()>0 && ownMob.equals(OtherMob))
		{
			bool =true;
		}

		return bool;
	}
	
	public static String isSelfRecharge(String ownMob, String OtherMob,String authcode)
	{
		
		String  returnauthcode="NO-PIN";

		if(!ownMob.equals(OtherMob))
		{
			returnauthcode=CommonServiceDao.genaratePassword(authcode);
		}
		

		return returnauthcode;
	}

	public static void main(String[] args) {
		String userid="xtasyblessing";
		String channel="MOBILE";
		String ownMob="2348023141283";
		String otherMob="2348023141283";
		String amount="200";

		JSONObject request = new JSONObject();
		try {
			request.put("userId", userid);
			request.put("channel", channel);
			request.put("ownMob", ownMob);
			request.put("otherMob", otherMob);
			request.put("amount", amount);
			
			boolean bool =isInitialProduct(userid, channel);
			System.out.println("Is Inital Product ["+bool+"]");;
			if(bool)
			{
			JSONObject response = recharge4InitialProduct(request);
			System.out.println(response);
		}
		} catch (JSONException e) {
			e.printStackTrace();
		}


	}






	/*public static boolean isValidAmount(String userid,String channel, String amount)
	{
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool=false;
		try {
			conn = ConnectionHelper.getConnection();
			String query ="";
			switch (channel) {

			case "USSD":
			{
				query ="";
			}
			break;

			case "MOBILE":
			{
				query ="";
			}
			break;

			default:
				break;
			}

			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, userid);
			rs = pstmt.executeQuery();
			if(rs.next())
			{
				if("INIPRD".equals(rs.getString(1)))
				{
					bool=true;
				}
			}


		} catch (SQLException e) {
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;
	}*/
}
