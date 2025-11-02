package com.pscs.ussd.util;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;

import com.pscs.moneyx.util.ConnectionHelper;

public class FroudValidation {

	private static Logger logger = Logger.getLogger(FroudValidation.class);
	
	public static boolean fraudinsertion(String username,String channel , String txnAmt ,
			String serviceCode ,String refno , String txnDate ,String prdcrcy) 
	{

			Connection connection = null;
			CallableStatement cstmt = null;
			boolean status = false;

			try {
				
				username = username.toUpperCase();
				
				logger.info("PTXNAGGR_FRAUD(?,?,?,?,?,?,?,?,?)");
				logger.info("username ["+username+"] channel ["+channel+"] txnAmt ["+txnAmt+"]" +
						" serviceCode ["+serviceCode+"] refno ["+refno+"] txnDate ["+txnDate+"] prdcrcy ["+prdcrcy+"]");
				
				connection = ConnectionHelper.getConnection();
				cstmt = connection.prepareCall("{call PTXNAGGR_FRAUD(?,?,?,?,?,?,?,?,?)}");

				cstmt.setString(1, username);
				cstmt.setString(2, channel ); //channel
				cstmt.setString(3, serviceCode);
				cstmt.setString(4, refno);
				cstmt.setString(5, txnDate);
				cstmt.setString(6, txnAmt);
				cstmt.setString(7, prdcrcy);
				cstmt.registerOutParameter(8, Types.VARCHAR); //RetVal
				cstmt.registerOutParameter(9, Types.VARCHAR); //ErrorMsg
				
				cstmt.executeQuery();
				
				int retVal = Integer.parseInt(cstmt.getString(8)) ;
				String errorMsg = cstmt.getString(9);
				
				logger.info("retVal ["+retVal+"] errorMsg ["+errorMsg+"]");
				//System.out.println("retVal ["+retVal+"] errorMsg ["+errorMsg+"]");
				
				if(retVal<0)
					status=false;	
				else
					status=true;
				
				logger.debug("|recharge fraud insertion| Successfully exit from ...");
				
			} catch (SQLException sqle) {
				sqle.printStackTrace();
				logger.error("|rechargefraudinsertion| Exception occured..", sqle);
			} catch (Exception e) {
				e.printStackTrace();
				logger.error("|rechargefraudinsertion| Exception occured..", e);
			} finally {
				
				ConnectionHelper.closeCallableStatement(cstmt);
				ConnectionHelper.closeConnection(connection);
			}
			return status;
	}
	
	public static String getDate(String formate)
	{
		
		DateFormat df = new SimpleDateFormat(formate);
		Date today = Calendar.getInstance().getTime(); 
		return df.format(today);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	/*	AccountOpeningDao.txnAggregateIsert(username,channel , amt,  RECHARGE 
				, paymentReference ,AccountOpeningDao.getDate("dd-MM-yyyy HH:mm:ss"),"NGN");*/

		FroudValidation.fraudinsertion("2348077632629", "USSD", "100", "RECHARGE", "12312313212", getDate("dd-MM-yyyy HH:mm:ss"), "NGN");
	}

}
