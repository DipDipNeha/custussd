package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;
public class GetBanksListV2
{

    static Logger logger = Logger.getLogger(GetBanksListV2.class);

    public static JSONObject getBanksSearch(String searchstring)
    {
	JSONObject responseJSON = null;

	/*
	 * String sql =
	 * "SELECT BANK_NAME,SHORTNAME,CBNBANKCODE,NIBSSCODE from banks_data where  SUBSTR(BANK_NAME,0,1) IN "
	 * + nibssSearchString(searchstring) + " order by BANK_NAME ";
	 */
	String sql = "SELECT BANK_NAME,SHORTNAME,CBNBANKCODE,NIBSSCODE from banks_data where  upper(BANK_NAME) like '"+searchstring+'%'+"' order by BANK_NAME ";

	Connection connection = null;
	PreparedStatement pstmt = null;
	JSONObject json = null;
	ResultSet rs = null;
	JSONArray details = null;

	try
	{
	    logger.debug("|getBanks| Inside Get Banks.");
	    responseJSON = new JSONObject();
	    details = new JSONArray();
	    connection = ConnectionHelper.getConnection();
	    pstmt = connection.prepareStatement(sql);

	    rs = pstmt.executeQuery();
	    responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");
	    int count = 0;
	    while (rs.next())
	    {
		json = new JSONObject();
		json.put("sname", rs.getString("SHORTNAME"));//SHORTNAME
		json.put("cbncode", rs.getString("CBNBANKCODE"));
		json.put("nibscode", rs.getString("NIBSSCODE"));
		details.put(json);
		json = null;
		count++;
	    }

	    if (count < 1)
	    {
		responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");
	    }
	    else
	    {
		responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "1");
	    }

	    responseJSON.put("banks", details);
	    logger.debug("|getBanks| successfully executed.");
	    System.out.println("Testing----------->"+responseJSON);
	}
	catch (SQLException sqle)
	{
	    sqle.printStackTrace();
	    logger.error("|getBanks| SQLException in Get Banks.....", sqle);
	}
	catch (Exception e)
	{
	    e.printStackTrace();
	    logger.error("|getBanks| Exception in Get Banks .....", e);
	}
	finally
	{

	    ConnectionHelper.closeResultSet(rs);
	    ConnectionHelper.closeStatement(pstmt);
	    ConnectionHelper.closeConnection(connection);
	}
	return responseJSON;
    }

    public static String nibssSearchString(String input)
    {

	String searchstring = null;
	switch (input)
	{
	case "1":
	    searchstring = "('A','B','C','D')";
	    break;
	case "2":
	    searchstring = "('E','F','G','H')";
	    break;
	case "3":
	    searchstring = "('I','J','K','L')";
	    break;
	case "4":
	    searchstring = "('M','N','O','P')";

	    break;
	case "5":
	    searchstring = "('Q','R','S','T')";
	    break;
	case "6":
	    searchstring = "('U','V','W','X')";
	    break;
	case "7":
	    searchstring = "('Y','Z')";

	    break;

	}
	return searchstring;
    }

    public static JSONArray getlist()
    {

	Connection connection = null;
	PreparedStatement pstmt = null;
	ResultSet rs = null;
	JSONObject json = null;
	;
	String qry = "SELECT BANK_NAME,SHORTNAME,CBNBANKCODE,NIBSSCODE from banks_data";

	JSONArray arrayjson = null;
	JSONObject req = null;
	try
	{
	    connection = ConnectionHelper.getConnection();
	    pstmt = connection.prepareStatement(qry);
	    rs = pstmt.executeQuery();
	    arrayjson = new JSONArray();
	    req = new JSONObject();
	    while (rs.next())
	    {

	    	json = new JSONObject();
			json.put("sname", rs.getString("SHORTNAME"));//SHORTNAME
			json.put("cbncode", rs.getString("CBNBANKCODE"));
			json.put("nibscode", rs.getString("NIBSSCODE"));
		arrayjson.put(json);

	    }
	    req.put("LIST_BANKS", arrayjson);
	}
	catch (Exception e)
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
	//JSONArray json = GetBanksList.getlist();
	//System.out.println("json::" + json);

	//JSONObject responseJSON = getBanksSearch("1");
	//.out.println("responseJSON ::" + responseJSON);


	//JSONObject responseJSON = getBanksSearch("1");
	//System.out.println("responseJSON ::" + responseJSON);
		/*
		 * JSONObject responseJSON =fetchSavedCardDetalis("2348124166286");
		 * System.out.println("responseJSON ::" + responseJSON);
		 */
    	
    	String str="abc";
    	System.out.println("");
    	str=(str.equalsIgnoreCase("")) ? null :  "'"+str+"'";
    	str=(str.equalsIgnoreCase("")) ? null :  "'"+str+"'";
    	System.out.println("str=="+str);
    }


}
