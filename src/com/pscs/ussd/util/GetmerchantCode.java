package com.pscs.ussd.util;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONObject;
import org.json.JSONArray;

import com.pscs.moneyx.util.ConnectionHelper;
public class GetmerchantCode {
	
	static Logger logger = Logger.getLogger(GetmerchantCode.class);
	
	public static   org.json.JSONObject fetchMerchants(String mobileno)
	 {

	  Connection connection = null;
	  PreparedStatement pstmt = null , pstmt2 = null;
	  String mrchntQry=null;
	  ResultSet rs = null;
	  org.json.JSONObject response = new org.json.JSONObject();

	  try {

	 

	   logger.info("userid ["+mobileno+"]");
	   JSONObject obj = new JSONObject();
	   connection = ConnectionHelper.getConnection();

	   mrchntQry="select ORGANIGATION_ID,ORGANIGATION_NAME from ORG_MASTER "
	     + " where MERCHANT_TYPE='Payment_merchant'  AND STATUS='C'";

	   logger.info("fetchMerchants Query ["+mrchntQry+"]");

	   pstmt2 = connection.prepareStatement(mrchntQry);
	   rs = pstmt2.executeQuery();
	   while (rs.next()) {

	   
		   response.put("MERCHANT_CODE", rs.getString(1));
		   response.put("MERCHANT_NAME", rs.getString(2));
	    

	   }

	  
	   //logger.info("Count ["+count+"]");

	  } catch (Exception ex) {

	   ex.printStackTrace();

	  
	  

	  } finally {

	   ConnectionHelper.closeResultSet(rs);
	   ConnectionHelper.closePreparedStatement(pstmt2);
	   ConnectionHelper.closeConnection(connection);
	   pstmt = null;
	   connection = null;

	  }

	  logger.info("Response ["+response+"]");

	  return response;

	 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
