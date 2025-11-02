package com.pscs.ussd.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.CustomervalidationQry;
import com.pscs.ussd.util.Utilities;

public class Functions implements CustomervalidationQry{
	
	public static String DBTYPE = ConnectionHelper.DBTYPE;
	
	public static JSONObject getServicePacksMain(String productId, String coreBank, String mnoid) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		JSONArray details = null;
		JSONObject json = null;
		JSONObject responseJSON = null;
		ResultSet rs = null;
		String Query =null;
		try {
			System.out.println("productId:"+productId+" coreBank:"+coreBank+" mnoid:"+mnoid);
			
			conn = ConnectionHelper.getConnection();
			details = new JSONArray();
			responseJSON = new JSONObject();
			
			String operatorId = Utilities.getTelco(mnoid);
			System.out.println("operatorId:" + operatorId);
			
			
			if (DBTYPE.equals("ORACLE")) {
				Query=CustomervalidationQry.MainMenu_Query_oracle;
			}	if (DBTYPE.equals("MYSQL")) {
				Query=CustomervalidationQry.MainMenu_Query_mysql;
			}else {
				Query=CustomervalidationQry.MainMenu_Query_postgress;
			}
			
			System.out.println(Query);
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, operatorId);
			pstmt.setString(2, productId);
			pstmt.setString(3, coreBank);
			rs = pstmt.executeQuery();
			int count = 0;
			while (rs.next()) {
				json = new JSONObject();

				json.put("MENU_TYPE", rs.getString(1));
				json.put("DISPLAY_NAME", rs.getString(2));
				json.put("TITLE", rs.getString(3));
				json.put("MENU_CODE", rs.getString(4));
				json.put("MENU_ORDER", rs.getString(5));
				json.put("USSD_PROCESSOR", rs.getString(6));
				json.put("PROCESSOR_METHOD", rs.getString(7));
				details.put(json);
				json = null;
				count++;
			}

			if (count < 1) {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");
			} else {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "1");
				
			}

			rs.close();
			responseJSON.put("spdetails", details);
			System.out.println("Response JSON: " + responseJSON.toString());
		} catch (SQLException | JSONException ex) {

			ex.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return responseJSON;

	}
}
