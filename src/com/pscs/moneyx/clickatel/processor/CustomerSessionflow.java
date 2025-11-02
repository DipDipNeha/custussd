package com.pscs.moneyx.clickatel.processor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.log4j.Logger;

import com.pscs.moneyx.util.ConnectionHelper;
import com.pscs.ussd.util.CoreConstants;

public class CustomerSessionflow  implements CoreConstants{
	static Logger logger = Logger.getLogger(CustomerSessionflow.class);
	
	public static  boolean updateCustomerflow(org.codehaus.jettison.json.JSONObject requestparams,String flowtype) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		ResultSet rs = null;
		boolean bool=false;
		try {
			conn = ConnectionHelper.getConnection();
			String selectQuery = "select CUSTOMER_FLOW from MOB_USSD_ACTIVITIES WHERE SESSIONID =? AND MSISDN=?";
			String Query = "UPDATE MOB_USSD_ACTIVITIES SET CUSTOMER_FLOW=? WHERE SESSIONID =? AND MSISDN=?";
			pstmt = conn.prepareStatement(selectQuery);
			
				try {
					
					pstmt.setString(1, requestparams.getString(REQUEST_KEY_SESSIONID));
					pstmt.setString(2, requestparams.getString(REQUEST_KEY_MSISDN));
					rs = pstmt.executeQuery();
				
					if(rs.next()) 
					{

						ConnectionHelper.closeResultSet(rs);
						ConnectionHelper.closeStatement(pstmt);
						
						String flow=rs.getString("CUSTOMER_FLOW")+"["+flowtype+"]";
						logger.debug("FLOW TYPE UPDATION: "+flow);
						pstmt1 = conn.prepareStatement(Query);
						try {
							pstmt1.setString(1, flow);
							pstmt1.setString(2, requestparams.getString(REQUEST_KEY_SESSIONID));
							pstmt1.setString(3, requestparams.getString(REQUEST_KEY_MSISDN));
							int i =pstmt1.executeUpdate();
							conn.commit();
							bool = true;
						} catch (org.codehaus.jettison.json.JSONException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						
						
					}
				} catch (org.codehaus.jettison.json.JSONException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			
		} catch (SQLException  ex) {

			ex.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeStatement(pstmt1);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}
	public static void main(String args[])
	{
		System.out.println("hello");
	}

}
