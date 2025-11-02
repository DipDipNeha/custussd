package com.pscs.ussd.customerservicesDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;


public class OtherservicesDAO {

	static org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(OtherservicesDAO.class);
	static JSONObject responseJson=null;
	public static int inserttransResult(JSONObject request)
	{
		Connection connection = null;
		PreparedStatement pstmt = null;
		
		ResultSet rs=null;
		String qry="INSERT INTO DRAFT_REQUEST(SLNO,ACCOUNTNO,BENFICIARYNAME,AMOUNT,SECURITYWORD,TOKEN,MODIFYDATA,USER_NAME,CHANNEL,STATUS)VALUES(?,?,?,?,?,?,sysdate,?,?,'S')";
		// int i = 0;
		String seq_ORDER_REF_NUMBER=null;
		int count = 0;
		try
		{
			connection = ConnectionHelper.getConnection();
			System.out.println("Josn String: "+request);
			pstmt=connection.prepareStatement("select lpad ( DRAFT_REQ_SEQ.nextval, 6, '0' ) id from dual");
			rs=pstmt.executeQuery();
			while(rs.next()){
				seq_ORDER_REF_NUMBER=rs.getString(1);
			}
			logger.debug(" inside [seq_ORDER_REF_NUMBER:"+seq_ORDER_REF_NUMBER+"]");
			pstmt.close();rs.close();
			
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, seq_ORDER_REF_NUMBER);
			pstmt.setString(2, request.getString("accountNo"));
			pstmt.setString(3, request.getString("benificaryName"));
			pstmt.setString(4, request.getString("amount"));
			pstmt.setString(5, request.getString("securtyWord"));
			pstmt.setString(6, request.getString("token"));
			pstmt.setString(7, request.getString("username"));
			pstmt.setString(8, request.getString("channel"));
			count=pstmt.executeUpdate();
			connection.commit();
			logger.debug("Count for Draft Request Insert: "+count);
          //reserveFundsResponse
			//resultJson.put("reserveFundsResponse", response);
		}catch(Exception e)
		{
			e.printStackTrace();
		}finally {
			
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return count;
		
	}
	public static int insertcheqeBookRequest(JSONObject request)
	{
		Connection connection = null;
		PreparedStatement pstmt = null;
		
		ResultSet rs=null;
		String qry="INSERT INTO CHEQUE_BOOK_REQUEST(SLNO,ACCOUNTNO,SELECT_BOOKLET,DELIVERY_OPTION,CHOOSE_BRANCH,ADDRESS,MODIFY_DATE,SECURITY_WORD,TOKEN,USER_NAME,CHANNEL,STATUS)VALUES(?,?,?,?,?,?,sysdate,?,?,?,?,'R')";
		// int i = 0;
		String seq_ORDER_REF_NUMBER=null;
		int count = 0;
		try
		{
			connection = ConnectionHelper.getConnection();
			System.out.println("Josn String: "+request);
			pstmt=connection.prepareStatement("select lpad ( DRAFT_REQ_SEQ.nextval, 6, '0' ) id from dual");
			rs=pstmt.executeQuery();
			while(rs.next()){
				seq_ORDER_REF_NUMBER=rs.getString(1);
			}
			logger.debug(" inside [seq_ORDER_REF_NUMBER:"+seq_ORDER_REF_NUMBER+"]");
			pstmt.close();rs.close();
			
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, seq_ORDER_REF_NUMBER);
			pstmt.setString(2, request.getString("accountNo"));
			pstmt.setString(3, request.getString("selectBooklet"));
			pstmt.setString(4, request.getString("deliveryoption"));
			pstmt.setString(5, request.getString("chooseBranch"));
			pstmt.setString(6, request.getString("address"));
			pstmt.setString(7, request.getString("securityword"));
			pstmt.setString(8, request.getString("token"));
			pstmt.setString(9, request.getString("username"));
			pstmt.setString(10, request.getString("channel"));
			count=pstmt.executeUpdate();
			connection.commit();
			logger.debug("Count for CHEQUE Request Insert: "+count);
          //reserveFundsResponse
			//resultJson.put("reserveFundsResponse", response);
		}catch(Exception e)
		{
			e.printStackTrace();
		}finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return count;
		
	}
	public static int insertCardRequest(JSONObject request)
	{
		Connection connection = null;
		PreparedStatement pstmt = null;
		
		ResultSet rs=null;
		String qry="INSERT INTO INSERT_CARD_REQUEST(SLNO,ACCOUNTNUM,CUST_NAME,CUST_PHONE,EMAIL,CARD_TYPE,REL_MANAGER,BRANCH,USER_NAME,CHANNEL,MODIFY_DATE,STATUS)VALUES(?,?,?,?,?,?,?,?,?,?,sysdate,'S')";
		// int i = 0;
		String seq_ORDER_REF_NUMBER=null;
		int count = 0;
		try
		{
			connection = ConnectionHelper.getConnection();
			System.out.println("Josn String: "+request);
			pstmt=connection.prepareStatement("select lpad ( DRAFT_REQ_SEQ.nextval, 6, '0' ) id from dual");
			rs=pstmt.executeQuery();
			while(rs.next()){
				seq_ORDER_REF_NUMBER=rs.getString(1);
			}
			logger.debug(" inside [seq_ORDER_REF_NUMBER:"+seq_ORDER_REF_NUMBER+"]");
			pstmt.close();rs.close();
			
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, seq_ORDER_REF_NUMBER);
			pstmt.setString(2, request.getString("accountNo"));
			pstmt.setString(3, request.getString("custName"));
			pstmt.setString(4, request.getString("custPhone"));
			pstmt.setString(5, request.getString("email"));
			pstmt.setString(6, request.getString("cardType"));
			pstmt.setString(7, request.getString("relaionManger"));
			pstmt.setString(8, request.getString("branch"));
			pstmt.setString(9, request.getString("username"));
			pstmt.setString(10, request.getString("channel"));
			count=pstmt.executeUpdate();
			connection.commit();
			logger.debug("Count for card Request Insert: "+count);
          //reserveFundsResponse
			//resultJson.put("reserveFundsResponse", response);
		}catch(Exception e)
		{
			e.printStackTrace();
		}finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return count;
		
	}
	
	public static int insertMakeinvestment(JSONObject request)
	{
		Connection connection = null;
		PreparedStatement pstmt = null;
		
		ResultSet rs=null;
		String qry="INSERT INTO MAKE_INVESTMENT(SLNO,SOURCEACCOUNT,DEPOSIT_PRODUCT,DEPOSIT_AMOUNT,TENOR,DEPOSIT_RATE,MATURITY_DATE,CONTRACT_NUM,SECURITY_WORD,ENTER_TOKEN,MATURITY_INSTRUCT,USER_NAME,CHANNEL,STATUS,MADIFY_DATE)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,'R',sysdate)";
		// int i = 0;
		String seq_ORDER_REF_NUMBER=null;
		int count = 0;
		try
		{
			connection = ConnectionHelper.getConnection();
			System.out.println("Josn String: "+request);
			pstmt=connection.prepareStatement("select lpad ( DRAFT_REQ_SEQ.nextval, 6, '0' ) id from dual");
			rs=pstmt.executeQuery();
			while(rs.next()){
				seq_ORDER_REF_NUMBER=rs.getString(1);
			}
			logger.debug(" inside [seq_ORDER_REF_NUMBER:"+seq_ORDER_REF_NUMBER+"]");
			pstmt.close();rs.close();
			
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, seq_ORDER_REF_NUMBER);
			pstmt.setString(2, request.getString("sourceAcount"));
			pstmt.setString(3, request.getString("depositproduct"));
			pstmt.setString(4, request.getString("depositamount"));
			pstmt.setString(5, request.getString("tenor"));
			pstmt.setString(6, request.getString("depositrate"));
			pstmt.setString(7, request.getString("matrutydata"));
			pstmt.setString(8, request.getString("contractnum"));
			pstmt.setString(9, request.getString("securityword"));
			pstmt.setString(10, request.getString("token"));
			pstmt.setString(11, request.getString("maturityinstruction"));
			pstmt.setString(12, request.getString("username"));
			pstmt.setString(13, request.getString("channel"));
			count=pstmt.executeUpdate();
			connection.commit();
			logger.debug("Count for card Request Insert: "+count);
          //reserveFundsResponse
			//resultJson.put("reserveFundsResponse", response);
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return count;
		
	}
	public static int loanReypayment(JSONObject request)
	{
		Connection connection = null;
		PreparedStatement pstmt = null;
		
		ResultSet rs=null;
		String qry="INSERT INTO LOAN_REYPAYMENT(SLNO,SOURCE_ACC,DEST_ACC,TRANS_AMOUNT,CURRENCY,SECURITY_WORD,TOKEN,USER_NAME,CHANNEL,STATUS,MODIFY_DATE)VALUES(?,?,?,?,?,?,?,?,?,'R',sysdate)";
		// int i = 0;
		String seq_ORDER_REF_NUMBER=null;
		int count = 0;
		try
		{
			connection = ConnectionHelper.getConnection();
			System.out.println("Josn String: "+request);
			pstmt=connection.prepareStatement("select lpad ( DRAFT_REQ_SEQ.nextval, 6, '0' ) id from dual");
			rs=pstmt.executeQuery();
			while(rs.next()){
				seq_ORDER_REF_NUMBER=rs.getString(1);
			}
			logger.debug(" inside [seq_ORDER_REF_NUMBER:"+seq_ORDER_REF_NUMBER+"]");
			pstmt.close();rs.close();
			
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, seq_ORDER_REF_NUMBER);
			pstmt.setString(2, request.getString("sourceAccount"));
			pstmt.setString(3, request.getString("distinationacc"));
			pstmt.setString(4, request.getString("transamount"));
			pstmt.setString(5, request.getString("currency"));
			pstmt.setString(6, request.getString("security"));
			pstmt.setString(7, request.getString("token"));
			pstmt.setString(8, request.getString("username"));
			pstmt.setString(9, request.getString("channel"));
			count=pstmt.executeUpdate();
			connection.commit();
			logger.debug("Count for card Request Insert: "+count);
          //reserveFundsResponse
			//resultJson.put("reserveFundsResponse", response);
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return count;
		
	}
	public static JSONObject stopdraftRequest(JSONObject request)
	{
		Connection connection = null;
		PreparedStatement pstmt = null;
		responseJson = new JSONObject();
		ResultSet rs=null;
		String qry="INSERT INTO STOPE_DRAFT_REQUEST(SLNO,ACCOUNTNO,DRAFTNO,AMOUNT,CHANNEL,USERNAME,MOBILE,STATUS,MODIFYDATE)VALUES(?,?,?,?,?,?,?,'R',sysdate)";
		// int i = 0;
		String seq_ORDER_REF_NUMBER=null;
		int count = 0;
		try
		{
			connection = ConnectionHelper.getConnection();
			System.out.println("Josn String: "+request);
			pstmt=connection.prepareStatement("select lpad ( DRAFT_REQ_SEQ.nextval, 6, '0' ) id from dual");
			rs=pstmt.executeQuery();
			while(rs.next()){
				seq_ORDER_REF_NUMBER=rs.getString(1);
			}
			logger.debug(" inside [seq_ORDER_REF_NUMBER:"+seq_ORDER_REF_NUMBER+"]");
			pstmt.close();rs.close();
			
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, seq_ORDER_REF_NUMBER);
			pstmt.setString(2, request.getString("acountNo"));
			pstmt.setString(3, request.getString("draftNo"));
			pstmt.setString(4, request.getString("amount"));
			pstmt.setString(5, request.getString("channel"));
			pstmt.setString(6, request.getString("username"));
			pstmt.setString(7, request.getString("mobile"));
			count=pstmt.executeUpdate();
			connection.commit();
			logger.debug("Count for card Request Insert: "+count);
          //reserveFundsResponse
			if (count == 1 ) {

			    responseJson.put("respcode", "00");
			    responseJson.put("respdesc", "SUCCESS" );
			    logger.debug(" Successfully Inserted ");


			   } else {

			    responseJson.put("respcode", "01");
			    responseJson.put("respdesc", "FAIL" );

			    logger.debug("insertion failed due to some error ");

			   }
	}catch(Exception e1)
	{
		e1.printStackTrace();
		try {

		    if(connection!=null)
		     connection.rollback();
		    responseJson.put("respcode", "02");
		    responseJson.put("respdesc","Internal Error Occured While Executing.");

		   } catch (SQLException e) {
		    // TODO Auto-generated catch block
		    e.printStackTrace();
		   } catch (Exception e) {
		    // TODO: handle exception
		    e.printStackTrace();
		   }
	}
	finally
	{
		ConnectionHelper.closeResultSet(rs);
		ConnectionHelper.closeStatement(pstmt);
		ConnectionHelper.closeConnection(connection);
	}
	return responseJson;
		
	}
	
	public static JSONObject stopchequeRequest(JSONObject request)
	{
		Connection connection = null;
		PreparedStatement pstmt = null;
		responseJson = new JSONObject();
		ResultSet rs=null;
		String qry="INSERT INTO STOPE_CHEQUE_REQUEST(SLNO,ACCOUNTNO,CHEQENO,AMOUNT,CHANNEL,USERNAME,MOBILE,STATUS,MODIFYDATE)VALUES(?,?,?,?,?,?,?,'R',sysdate)";
		// int i = 0;
		String seq_ORDER_REF_NUMBER=null;
		int count = 0;
		try
		{
			connection = ConnectionHelper.getConnection();
			System.out.println("Josn String: "+request);
			pstmt=connection.prepareStatement("select lpad ( DRAFT_REQ_SEQ.nextval, 6, '0' ) id from dual");
			rs=pstmt.executeQuery();
			while(rs.next()){
				seq_ORDER_REF_NUMBER=rs.getString(1);
			}
			logger.debug(" inside [seq_ORDER_REF_NUMBER:"+seq_ORDER_REF_NUMBER+"]");
			pstmt.close();rs.close();
			
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, seq_ORDER_REF_NUMBER);
			pstmt.setString(2, request.getString("acountNo"));
			pstmt.setString(3, request.getString("chequeNo"));
			pstmt.setString(4, request.getString("amount"));
			pstmt.setString(5, request.getString("channel"));
			pstmt.setString(6, request.getString("username"));
			pstmt.setString(7, request.getString("mobile"));
			count=pstmt.executeUpdate();
			connection.commit();
			logger.debug("Count for cheque Request Insert: "+count);
          //reserveFundsResponse
			//resultJson.put("reserveFundsResponse", response);
			 if (count == 1 ) {

				    responseJson.put("respcode", "00");
				    responseJson.put("respdesc", "SUCCESS" );
				    logger.debug(" Successfully Inserted ");


				   } else {

				    responseJson.put("respcode", "01");
				    responseJson.put("respdesc", "FAIL" );

				    logger.debug("insertion failed due to some error ");

				   }
		}catch(Exception e1)
		{
			e1.printStackTrace();
			try {

			    if(connection!=null)
			     connection.rollback();
			    responseJson.put("respcode", "02");
			    responseJson.put("respdesc","Internal Error Occured While Executing.");

			   } catch (SQLException e) {
			    // TODO Auto-generated catch block
			    e.printStackTrace();
			   } catch (Exception e) {
			    // TODO: handle exception
			    e.printStackTrace();
			   }
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return responseJson;
		
	}
	
	public static  JSONObject getAccNo(String mobNo)
	{

		
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs=null;
		String qry="select ACCOUNT_NUMBER from MERCHANT_MASTER where MERCHANT_ID=(select AGENT_ID from AGENT_INFO_COMMON where MOBILE_NO=?)";
		//System.out.println("QRY: "+qry);
		JSONObject json=null;
		try
		{
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, mobNo);
			rs=pstmt.executeQuery();
			
			if(rs.next())
			{
				json=new JSONObject();
				json.put("AccNo", rs.getString(1)==null?"0":rs.getString(1));
			}
			
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return json;
		
	}
	
}
