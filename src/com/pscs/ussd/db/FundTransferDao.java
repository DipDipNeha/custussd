package com.pscs.ussd.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.apache.log4j.Logger;

import com.pscs.moneyx.util.ConnectionHelper;

import net.sf.json.JSONObject;


public class FundTransferDao {


	private static Logger logger = Logger.getLogger(FundTransferDao.class);
	private static JSONObject responseJson=null;


	public static JSONObject fundTransferInsert(JSONObject requestJSON)
	{

		Connection connection = null;
		PreparedStatement pstmt = null;
		String fndQry=null;
		int i=0;		
		responseJson = new JSONObject();

		try {

			connection = ConnectionHelper.getConnection();

			logger.info("Request Json ["+requestJSON+"]");

			String accountno = requestJSON.containsKey("accountno")?requestJSON.getString("accountno"):"";
			String accountname = requestJSON.containsKey("accountname")?requestJSON.getString("accountname"):"";
			String amount = requestJSON.containsKey("amount")?requestJSON.getString("amount"):"";
			String makerid = requestJSON.containsKey("makerid")?requestJSON.getString("makerid"):"";
			String mobileno = requestJSON.containsKey("mobileno")?requestJSON.getString("mobileno"):"";
			String status= requestJSON.containsKey("status")?requestJSON.getString("status"):"";
			String trasnactioncode= requestJSON.containsKey("trasnactioncode")?requestJSON.getString("trasnactioncode"):"";
			String seeionid=  requestJSON.containsKey("seeionid")?requestJSON.getString("seeionid"):"";



			fndQry= "INSERT INTO FUND_TRANSFER(ID,ACCOUNTNO,ACCOUNTNAME,AMOUNT,MAKERID,MOBILENO,STATUS,TRANSACTIONCODE,TRANSACTIONDATE,SEEIONID) "+
					" VALUES (FUND_TRANSFER_SEQ.NEXTVAL,?,?,?,?,?,?,?,sysdate,?)";


			logger.info("fundTransferInsert Query ["+fndQry+"]");

			pstmt = connection.prepareStatement(fndQry);
			pstmt.setString(1,accountno); 
			pstmt.setString(2,accountname);
			pstmt.setString(3, amount);
			pstmt.setString(4, makerid); 
			pstmt.setString(5, mobileno); 
			pstmt.setString(6,status);
			pstmt.setString(7,trasnactioncode);
			pstmt.setString(8,seeionid);

			i = pstmt.executeUpdate();
			connection.commit();

			if (i == 1) {

				responseJson.put("status", "S");
				responseJson.put("message", "Successfully Inserted" );

				logger.debug(" Successfully Inserted ");


			} else {

				responseJson.put("status", "E");
				responseJson.put("message", "Insertion failed due to some error" );

				logger.debug("insertion failed due to some error ");


			}



		} catch (Exception ex) {

			try {

				if(connection!=null)
					connection.rollback();

			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			logger.error("Error Occured..!" + ex.getLocalizedMessage());
			responseJson.put("status", "E");
			responseJson.put("message","Internal Error Occured While Executing.");

		} finally {

			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
			pstmt = null;
			connection = null;

		}

		return responseJson;

	}


	public static JSONObject fundTransferUpdate(String mobileno,String sessionid,String status) {

		Connection connection = null;
		PreparedStatement frndps = null;

		String query = null;
		responseJson = new JSONObject();

		try {

			connection = ConnectionHelper.getConnection();

			logger.info("mobileno ["+mobileno+"] sessionid["+sessionid+"] status ["+status+"]");

			query = "UPDATE FUND_TRANSFER SET STATUS=? WHERE SEEIONID=? AND MOBILENO=?";

			logger.info("fundTransferUpdate Query ["+query+"]");

			frndps = connection.prepareStatement(query);
			frndps.setString(1, status);
			frndps.setString(2, sessionid);
			frndps.setString(3, mobileno);

			int count = frndps.executeUpdate();
			connection.commit();

			responseJson.put("status", "S");

			if(count==0)
				responseJson.put("message", "No Records to Update" );
			else
				responseJson.put("message", "Successfully Updated" );


		} catch (Exception e) {
			
			try {

				if(connection!=null)
					connection.rollback();

			} catch (SQLException sq) {
				// TODO Auto-generated catch block
				sq.printStackTrace();
			}

			e.printStackTrace();
			responseJson.put("status", "E");
			responseJson.put("message","Internal Error Occured While Executing.");

		} finally {
			try {

				if (frndps != null) {
					frndps.close();
				}

				if (connection != null) {
					connection.close();
				}
				query = null;

			} catch (Exception e) {
				logger.info(e.getMessage());
			}
		}

		return responseJson;

	}



	public static void main(String[] args) {


		try
		{


			/*JSONObject json	 = new JSONObject();

			json.put("accountno", "123456");
			json.put("accountname", "account name");
			json.put("amount", "12");
			json.put("makerid", "sravan");
			json.put("mobileno", "9502188246");
			json.put("status", "A");
			json.put("trasnactioncode", "11111111111111111");
			json.put("seeionid", "2222222222222222222");


			JSONObject response =  FundTransferDao.fundTransferInsert(json);

			System.out.println("Response ["+response+"]");*/

			//insertNewAccountInfo

			JSONObject response =  FundTransferDao.fundTransferUpdate("91-9502188246", "2222222222222222222", "B");
			//System.out.println("Response ["+response+"]");

		}catch(Exception e)
		{

			e.printStackTrace();

		}

	}

}
