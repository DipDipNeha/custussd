package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.json.JSONArray;
import org.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;

public class GetBanksList {
	
	public static  JSONArray getlist()
	{
		
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs=null;
		JSONObject json=null;;
		String qry="SELECT SHORTNAME,NIBSSCODE FROM BANKS_DATA";
		//System.out.println("QRY: "+qry);
		JSONArray arrayjson=null;
		JSONObject req=null;
		try
		{
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(qry);
			rs=pstmt.executeQuery();
			arrayjson=new JSONArray();
			req=new JSONObject();
			while(rs.next())
			{
				
				json=new JSONObject();
				json.put("BANK_SHAORT_NAME", rs.getString("SHORTNAME"));
				json.put("NIBSSCODE", rs.getString("NIBSSCODE"));
				arrayjson.put(json);
				
			}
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
	
	public static void mian(String args[])
	{
		JSONArray json=getlist();
		//System.out.println("json::");
	}

}
