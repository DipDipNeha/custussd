package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.ServiceRequestClient;
import com.pscs.moneyx.util.ConnectionHelper;

public class Customervalidation implements CustomervalidationQry{
	static Logger logger = Logger.getLogger(Customervalidation.class);
	public static  JSONObject IsValidCustomerformobile(String userid,String Channel) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		PreparedStatement pstmt1 = null;
		ResultSet rs1 = null;
		boolean bool = false;
		int count=0;
		String Query=null;
		String getcustdet=null;
		JSONObject jresponse=null;
		String cust_type=null;
		String mobile_cust_status=null;
		String wallet_cust_status=null;
		String ussd_channel_status=null;
		String mobile_channel_status=null;
		String w_ussd_channel_status=null;
		String w_mobile_channel_status=null;
		String getvalue="";
		try {
			jresponse=new JSONObject();
			System.out.println("userid |"+userid +"| channel|"+Channel);
			try {
				jresponse.put("respcode", "98");
				jresponse.put("respdesc", E98);
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			conn = ConnectionHelper.getConnection();
			if("USSD".equals(Channel))
			{
				Query=CUST_EXIST_USSD;
				pstmt = conn.prepareStatement(Query);
				pstmt.setString(1, userid);
			}
			else
			{
				Query=CUST_EXIST_MOBILE;
				pstmt = conn.prepareStatement(Query);
				pstmt.setString(1, userid);
			}
			
			rs = pstmt.executeQuery();

			if(rs.next()) 
			{
				
				count=rs.getInt("COUNT");
				if(count>0)
				{
					
					bool=true;
					
				}
				
				
			}
			System.out.println("userid |"+userid +"| channel|"+Channel+"| exist|"+bool);
			if(bool)
			{
				if("USSD".equals(Channel))
				{
				getcustdet=GET_CUST_DET_USSD;
				System.out.println("QRY:"+getcustdet);
				pstmt1 = conn.prepareStatement(getcustdet);
				pstmt1.setString(1, userid);
				}
				else
				{
					getcustdet=GET_CUST_DET_MOBILE;
					System.out.println("QRY:"+getcustdet);
					pstmt1 = conn.prepareStatement(getcustdet);
					pstmt1.setString(1, userid);
				}
				
				rs1 = pstmt1.executeQuery();
				if(rs1.next())
				{
					try {
						jresponse.put("respcode", "00");
						jresponse.put("respdesc", "SUCCESS");
						jresponse.put("status", rs1.getString("STATUS")==null?"NA":rs1.getString("STATUS"));
						jresponse.put("customer_code", rs1.getString("CUSTOMER_CODE")==null?"NA":rs1.getString("CUSTOMER_CODE"));
						jresponse.put("ussd_status", rs1.getString("USSD_STATUS")==null?"NA":rs1.getString("USSD_STATUS"));
						jresponse.put("mobile_status", rs1.getString("MOBILE_STATUS")==null?"NA":rs1.getString("MOBILE_STATUS"));
						jresponse.put("w_ussd_status", rs1.getString("W_USSD_STATUS")==null?"NA":rs1.getString("W_USSD_STATUS"));
						jresponse.put("w_mobile_status", rs1.getString("W_MOBILE_STATUS")==null?"NA":rs1.getString("W_MOBILE_STATUS"));
						jresponse.put("cust_type", rs1.getString("CUST_TYPE")==null?"NA":rs1.getString("CUST_TYPE"));
						jresponse.put("w_status", rs1.getString("W_STATUS")==null?"NA":rs1.getString("W_STATUS"));
						
						
					} catch (JSONException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
				}
				System.out.println("userid |"+userid +"|| getcustomer_det |"+jresponse);
				cust_type=jresponse.getString("cust_type");
				mobile_cust_status=jresponse.getString("status");
				wallet_cust_status=jresponse.getString("w_status");
				ussd_channel_status=jresponse.getString("ussd_status");
				mobile_channel_status=jresponse.getString("mobile_status");
				w_ussd_channel_status=jresponse.getString("w_ussd_status");
				w_mobile_channel_status=jresponse.getString("w_mobile_status");
				System.out.println("cust_type|"+cust_type+"|mobile_cust_status"
				+mobile_cust_status+"|wallet_cust_status"+wallet_cust_status+"|ussd_channel_status"
						+ussd_channel_status+"|mobile_channel_status"+mobile_channel_status+"|w_ussd_channel_status"+w_ussd_channel_status+
						"|w_mobile_channel_status"+w_mobile_channel_status);
				switch (cust_type) {
				case "M":
				{
					if("USSD".equals(Channel))
					{
						if(!"L".equals(ussd_channel_status))
						{
							jresponse.put("respcode", "00");
							jresponse.put("respdesc", "SUCCESS");
							
							if(!"L".equals(mobile_cust_status))
							{
								jresponse.put("respcode", "00");
								jresponse.put("respdesc", "SUCCESS");
							}
							else
							{
								jresponse.put("respcode", "03");
								jresponse.put("respdesc", "Mobile banking Deactivated");
							}
						}
						else
						{
							jresponse.put("respcode", "01");
							jresponse.put("respdesc", "Mobile banking ussd channel is Locked");
						}
					}
					else
					{
						if(!"L".equals(mobile_channel_status))
						{
							jresponse.put("respcode", "00");
							jresponse.put("respdesc", "SUCCESS");
							if(!"L".equals(mobile_cust_status))
							{
								jresponse.put("respcode", "00");
								jresponse.put("respdesc", "SUCCESS");
							}
							else
							{
								jresponse.put("respcode", "03");
								jresponse.put("respdesc", "Mobile banking Deactivated");
							}
						}
						else
						{
							jresponse.put("respcode", "02");
							jresponse.put("respdesc", "Mobile banking App channel is Locked");
						}
					}
				}
					break;
				case "B":
				{
					jresponse.put("respcode", "00");
					jresponse.put("respdesc", "SUCCESS");
				}
					break;
				case "W":
				{
					if("USSD".equals(Channel))
					{
						if(!"L".equals(w_ussd_channel_status))
						{
							jresponse.put("respcode", "00");
							jresponse.put("respdesc", "SUCCESS");
							
							if(!"L".equals(wallet_cust_status))
							{
								jresponse.put("respcode", "00");
								jresponse.put("respdesc", "SUCCESS");
							}
							else
							{
								jresponse.put("respcode", "03");
								jresponse.put("respdesc", "Customer Wallet Deactivated");
							}
						}
						else
						{
							jresponse.put("respcode", "01");
							jresponse.put("respdesc", "Wallet ussd channel is Locked");
						}
					}
					else
					{
						if(!"L".equals(w_mobile_channel_status))
						{
							jresponse.put("respcode", "00");
							jresponse.put("respdesc", "SUCCESS");
							if(!"L".equals(wallet_cust_status))
							{
								jresponse.put("respcode", "00");
								jresponse.put("respdesc", "SUCCESS");
							}
							else
							{
								jresponse.put("respcode", "03");
								jresponse.put("respdesc", "Customer Wallet Deactivated");
							}
						}
						else
						{
							jresponse.put("respcode", "02");
							jresponse.put("respdesc", "Wallet App channel is Locked");
						}
					}
				}
					break;

				default:
					break;
				}
			}
			
			System.out.println("jresponse: "+jresponse);
			
			
		} catch (SQLException | JSONException  ex) {

			ex.printStackTrace();
		}
		finally
		{
			 mobile_cust_status=null;
			 wallet_cust_status=null;
			 ussd_channel_status=null;
			 mobile_channel_status=null;
			 w_ussd_channel_status=null;
			 w_mobile_channel_status=null;
			 
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeResultSet(rs1);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeStatement(pstmt1);
			ConnectionHelper.closeConnection(conn);
			
		}
		
		return jresponse;

	}
	
	public static  String ValidCustomercustType(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String cust_type=null;
		try {
			conn = ConnectionHelper.getConnection();
			String Query="SELECT  CUST_TYPE FROM MOB_CUSTOMER_MASTER WHERE ID=(SELECT CUST_ID FROM MOB_CONTACT_INFO WHERE  MOBILE_NUMBER=?)";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if(rs.next()) 
			{
				cust_type=rs.getString(1)==null?"NA":rs.getString(1);
				
				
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
		return cust_type;

	}
	
	
	public static  String checkmobileuserornot(String mobileNo) {
		String cust_type=null;
		JSONObject json=null;
		
				String resp=ServiceRequestClient.getacc(mobileNo);
				 try {
					json=new JSONObject(resp);
				
				System.out.println(">>>>>>>>>>>>>>    "+json);
				
				if(Utilities.isGoodString(json.toString()))
				{
					JSONArray  jsonarry=json.getJSONArray("Accounts");
					if(Utilities.isGoodString(jsonarry.toString()) && jsonarry.length()>0)
					{
						 System.out.println("****************");
						 cust_type="UNION_USER";
					}
					else
					{
						 System.out.println("*******$$$$$$$$$$$$$$$$$**********");
						 cust_type="NOT_UNION_USER";
					}
				}
				else
				{
					 System.out.println("hello test1");
					 cust_type="NOT_UNION_USER";
				}
		 } catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				 
				 return cust_type;
			
		}
		
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(ValidCustomercustType("2348028999295"));
	}

}
