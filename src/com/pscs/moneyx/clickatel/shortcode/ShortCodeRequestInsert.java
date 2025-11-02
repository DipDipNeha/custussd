package com.pscs.moneyx.clickatel.shortcode;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;

public class ShortCodeRequestInsert {
	
	static org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(ShortCodeRequestInsert.class);
	public static boolean insertBalanceEnquiryRequest(JSONObject request) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		int count=0;
		Boolean status=false;
		String requestString="";
		try {
			logger.debug("JSON REQUEST: "+request);
			
			requestString=request.getString("msisdn")+"|"+request.getString("sessionid")+"|"+request.getString("shortcode");
			conn = ConnectionHelper.getConnection();
			Timestamp timestamp = new Timestamp(System.currentTimeMillis());
			String Query = 	"INSERT INTO MOB_USSD_SHORTCODE_ACTIVITIES(ID,MSISDN,SESSIONID,REQUEST_STRING,DATE_CREATED,OPERATORID,SHORTCODE,CURRENTSERVICE)"
							+ "VALUES(?,?,?,?,?,?,?,?)";
			pstmt = conn.prepareStatement(Query);
			conn.setAutoCommit(false);
			pstmt.setString(1, getUniqeID());
			pstmt.setString(2, request.getString("msisdn"));
			pstmt.setString(3, request.getString("sessionid"));
			pstmt.setString(4, requestString);
			pstmt.setTimestamp(5, timestamp);
			pstmt.setString(6, request.getString("mnoid"));
			pstmt.setString(7, request.getString("shortcode"));
			pstmt.setString(8, request.getString("scode"));
			count = pstmt.executeUpdate();
			if(count>0)
			{
				status=true;
			}
			conn.commit();
			logger.debug("Count: ["+count+"]");
		} catch (SQLException ex) {

			ex.printStackTrace();
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return status;

	}
	
	public static String getUniqeID()
	{
		String refID=null;
		try
		{
			String dateAndTime = getYear("yyddMMHmmss");
			Random rnd = new Random();
			int n = 1000 + rnd.nextInt(9000);
			refID = dateAndTime + n;
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return refID;
		
	}
	public static String getYear(String inPattern) {
		SimpleDateFormat outformat = new SimpleDateFormat(inPattern);
		try {
			String year = outformat.format(new Date());

			return year;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return null;
	}

}
