package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;

import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;

public class TrackException {
	
	 public  static String  trackExceptionsrecharge(Exception exp)
		{

			Connection connection = null;
			PreparedStatement pstmt = null ;

			String  expStckTrace=null;
			try {


				expStckTrace = org.apache.commons.lang3.exception.ExceptionUtils.getStackTrace(exp);

				if(expStckTrace.length()>4000)
				{
					expStckTrace = expStckTrace.substring(0, 3999);
				}
				
				
				//responseJson.put("expStckTrace", expStckTrace);
				

			} catch (Exception ex) {

				ex.printStackTrace();


			} finally {

				ConnectionHelper.closePreparedStatement(pstmt);
				ConnectionHelper.closeConnection(connection);
				pstmt = null;
				connection = null;

			}

			return expStckTrace;

		}

}
