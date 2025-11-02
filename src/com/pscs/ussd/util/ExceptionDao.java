package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.apache.log4j.Logger;
import org.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;


public class ExceptionDao {
	
	private static Logger logger = Logger.getLogger(ExceptionDao.class);
	
	public  static JSONObject trackExceptions(Exception exp , String serClassName)
	{

		Connection connection = null;
		PreparedStatement pstmt = null ;
		String expQry=null ;
		int i=0;
		JSONObject responseJson = new JSONObject();

		String expMsg=null , expClass=null , expStr = null , expStckTrace=null;
		try {

			connection = ConnectionHelper.getConnection();

			expQry= "INSERT INTO JAVA_EXP_DATA( ID,SERVICE_CLASS_METHOD,EXP_MSG,EXP_CLASS, "+
					" EXP_STR,EXP_STCK_TRACE,EXP_DATE_TIME) " +
					" values(JAVA_EXP_DATA_SEQ.NEXTVAL,?,?,?,?,?,sysdate) ";

			logger.info("trackExceptions  Query ["+expQry+"]");
			expMsg = exp.getMessage();
			expClass = exp.getClass().getName();
			expStr = exp.toString();
			expStckTrace = org.apache.commons.lang3.exception.ExceptionUtils.getStackTrace(exp);

			if(expStckTrace.length()>4000)
			{
				expStckTrace = expStckTrace.substring(0, 3999);
			}
			
			if(expStr.length()>4000)
			{
				expStr = expStr.substring(0, 3999);
			}
			
			
			pstmt = connection.prepareStatement(expQry);
			pstmt.setString(1, serClassName );
			pstmt.setString(2, expMsg);
			pstmt.setString(3, expClass );
			pstmt.setString(4, expStr);
			pstmt.setString(5, expStckTrace);
			i = pstmt.executeUpdate();
			connection.commit();


			if (i == 1 ) {

				responseJson.put("status", "S");
				responseJson.put("message", "Successfully Inserted" );
				logger.debug(" Successfully Inserted ");


			} else {

				responseJson.put("status", "E");
				responseJson.put("message", "Insertion failed due to some error" );

				logger.debug("insertion failed due to some error ");

			}



		} catch (Exception ex) {

			ex.printStackTrace();

			try {

				if(connection!=null)
					connection.rollback();
				responseJson.put("status", "E");
				responseJson.put("message","Internal Error Occured While Executing.");
				logger.error("Error Occured..!" + ex.getLocalizedMessage());

			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}

		} finally {

			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
			pstmt = null;
			connection = null;

		}

		return responseJson;

	}
	
	
	public  static String  trackExceptionsrecharge(Exception exp , String serClassName)
	{

		Connection connection = null;
		PreparedStatement pstmt = null ;
		String expQry=null ;
		int i=0;
		JSONObject responseJson = new JSONObject();

		String expMsg=null , expClass=null , expStr = null , expStckTrace=null;
		try {

			connection = ConnectionHelper.getConnection();

			expMsg = exp.getMessage();
			expClass = exp.getClass().getName();
			expStr = exp.toString();
			expStckTrace = org.apache.commons.lang3.exception.ExceptionUtils.getStackTrace(exp);

			if(expStckTrace.length()>4000)
			{
				expStckTrace = expStckTrace.substring(0, 3999);
			}
			
			if(expStr.length()>4000)
			{
				expStr = expStr.substring(0, 3999);
			}
			
			responseJson.put("expMsg", expMsg);
			responseJson.put("expClass", expClass);
			responseJson.put("expStr", expStr);
			responseJson.put("expStckTrace", expStckTrace);
			

		} catch (Exception ex) {

			ex.printStackTrace();

			try {

				if(connection!=null)
					connection.rollback();

			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}

		} finally {

			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
			pstmt = null;
			connection = null;

		}

		return responseJson.toString();

	}
	

}
