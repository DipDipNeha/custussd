package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;

public class MerchantResponceData {

	
	private static Logger logger = Logger.getLogger(MtnDefaultInsert.class);
	public static boolean insertresponceofsamemerchant(JSONObject request) {
		boolean bool =false;
		Connection connection = null;
		PreparedStatement pstmt = null;
		int rs = 0;
		boolean status = false;
		String username=null;
		String payref=null;
		String channel=null;
		String flowid=null;
		String oType=null;
		String amount=null;
		String fromAcccountNumber=null;
		String branchCode=null;
		String description=null;
		String servicecode=null;
		try {
			connection = ConnectionHelper.getConnection();
			connection.setAutoCommit(false);
			
			
			String txnAmt=null;
			//System.out.println(username+"|"+flowid+"| Request:"+requestparams.toString());
			String Query = "insert into CONDITIONAL_DEBIT_TBL (PAYMET_REF_NO,BRANCH_CODE,AMOUNT,FEE,SERVICECODE,CHANNEL"
					+ ",SERVICEID,FROMMOBILE,TOMOBILE,ACCCOUNTNUMBER,USERNAME,TRANS_DTTM,CALLERDESC,STATUS,REQUEST,RESPONSE,"
					+ "RESPCODE,RESDESC,FLOW_ID,OTYPE,RECEIVED_FROM) VALUES(?,?,?,?,?,?,?,?,?,?,?,sysdate,?,?,?,?,?,?,?,?,?)";
			pstmt = connection.prepareStatement(Query);
			pstmt.setString(1, payref);
			pstmt.setString(2, branchCode);
			pstmt.setString(3, amount);
			pstmt.setString(4, "");
			pstmt.setString(5, servicecode);
			pstmt.setString(6, channel);
			pstmt.setString(7, "");
			pstmt.setString(8, "");
			pstmt.setString(9, "");
			pstmt.setString(10, fromAcccountNumber);
			pstmt.setString(11, username);
			pstmt.setString(12, description);
			pstmt.setString(13, "O");
			pstmt.setString(14, "");
			pstmt.setString(15, "");
			pstmt.setString(16, "");
			pstmt.setString(17, "");
			pstmt.setString(18, flowid);
			pstmt.setString(19, oType);
			pstmt.setString(20, "D");
			status = !pstmt.execute();
			connection.commit();
			System.out.println("Final Status ["+status+"]");
			return bool;
		} catch (SQLException ex) {
			try {
				connection.rollback();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
			return bool;
		}
		finally
		{
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}

	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*String str="{\DebitCustomerCreditMerchantResponse\:{\CustomerPhoneNumber\:8035715616,\ResponseCode\:\00\,\MerchantAccountNumber\:\0003334394\,\PaymentReference\:\00530ZifN\,\Narration\:\USSD/Paybills:000*****20/IP"
				+"INMOYE O E MRS:000*****94/Onuorah Josiah N\,\MerchantCode\:3200649,\TotalAmount\:40,\CustomerAccountNumber\:\0004117220\,\SessionID\:\99903217121212004951307
6449258\,\MerchantPhoneNumber\:8035322251,\ResponseDesc\:\Approved and completed successfully\,\RequestorID\:999032}}"
*/
	}

}
