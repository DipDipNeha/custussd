package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;

public class getbillerReq {
	
	public static String getBillerrequest(String infoRequired)
	{
		String billerReq="";
		try
		{
			Map<String,String> dictionary = new HashMap<>();
			dictionary.put("1","AIRTIME");
			dictionary.put("2","CABLE");
			dictionary.put("3","");
			dictionary.put("4","DATARCHG");
			dictionary.put("5","BETPAY");

			billerReq=(String)dictionary.get(infoRequired);
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return billerReq;
	}
	
	public static String getwalletBillerrequest(String infoRequired)
	{
		String billerReq="";
		try
		{
			Map<String,String> dictionary = new HashMap<>();
			dictionary.put("1","CABLE");
			dictionary.put("2","");
			dictionary.put("3","DATARCHG");
			billerReq=(String)dictionary.get(infoRequired);
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return billerReq;
	}
	
	public static  JSONArray getbillerDetaisl(String billrreq)
	{
		
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs=null;
		JSONObject json=null;;
		String qry="SELECT BILLERNAME,BILL_PAYMENTS,BILLER_ID,CUSTOMFIELDNAME FROM BILLER_DATA_PRD WHERE SHORTNAME=?";
		//System.out.println("QRY: "+qry);
		JSONArray arrayjson=null;
		JSONObject req=null;
		try
		{
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, billrreq);
			rs=pstmt.executeQuery();
			arrayjson=new JSONArray();
			req=new JSONObject();
			while(rs.next())
			{
				
				json=new JSONObject();
				json.put("BILLERNAME", rs.getString("BILLERNAME"));
				json.put("BILL_PAYMENTS", rs.getString("BILL_PAYMENTS"));
				json.put("BILLER_ID", rs.getString("BILLER_ID"));
				json.put("CUSTOMFIELDNAME", rs.getString("CUSTOMFIELDNAME"));
				arrayjson.put(json);
				
			}
			System.out.println("JSon object"+json);
			System.out.println("JSon arrayjson"+arrayjson);
			req.put("LIST_BANKS", arrayjson);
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
		return arrayjson;
		
	}
	
	public static  JSONArray getwalletbillerDetaisl(String billrreq)
	{
		
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs=null;
		JSONObject json=null;;
		String qry="SELECT BILLERNAME,BILL_PAYMENTS,BILLER_ID,CUSTOMFIELDNAME FROM WALLAT_BILLER_DATA WHERE SHORTNAME=?";
		//System.out.println("QRY: "+qry);
		JSONArray arrayjson=null;
		JSONObject req=null;
		try
		{
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, billrreq);
			rs=pstmt.executeQuery();
			arrayjson=new JSONArray();
			req=new JSONObject();
			while(rs.next())
			{
				
				json=new JSONObject();
				json.put("BILLERNAME", rs.getString("BILLERNAME"));
				json.put("BILL_PAYMENTS", rs.getString("BILL_PAYMENTS"));
				json.put("BILLER_ID", rs.getString("BILLER_ID"));
				json.put("CUSTOMFIELDNAME", rs.getString("CUSTOMFIELDNAME"));
				arrayjson.put(json);
				
			}
			System.out.println("JSon object"+json);
			System.out.println("JSon arrayjson"+arrayjson);
			req.put("LIST_BANKS", arrayjson);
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
		return arrayjson;
		
	}
	
	public static String getbillercode(String infoRequired)
	{
		String billerReq="";
		try
		{
			Map<String,String> dictionary = new HashMap<>();
			dictionary.put("1","109");
			dictionary.put("2","901");
			dictionary.put("3","908");
			dictionary.put("4","913");
			billerReq=(String)dictionary.get(infoRequired);
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return billerReq;
	}
	public static String getbillername(String infoRequired)
	{
		String billername="";
		try
		{
			Map<String,String> dictionary = new HashMap<>();
			dictionary.put("1","MTN");
			dictionary.put("2","AIRTEL");
			dictionary.put("3","ETISALAT");
			dictionary.put("4","GLO");
			billername=(String)dictionary.get(infoRequired);
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return billername;
	}
	/*public static void mian(String args[])
	{
		System.out.println(getbillerDetaisl("AIRTIME"));
	}*/

}
