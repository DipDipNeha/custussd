package com.pscs.xml.utils;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;
import org.json.JSONException;
import org.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;



public class RechargeReversalHelper {
	
	public static final String PROCESS = "P";
	public static final String CLOSED = "C";
	public static final String AIRTIME_CREDITED = "A";
	public static final String REVERSAL_EXSITS = "R";
	
	protected static final Logger logger = Logger
			.getLogger(RechargeReversalHelper.class);
	public static boolean UpdateStatus(String payid, String status)
	{
		Connection connection = null;
		PreparedStatement pstmt=null;
		boolean bool = false;
		String str="update REV_RECHARGE_TRANS set STATUS=? WHERE PAYMET_REF_NO=?";
		try
		{
			connection = ConnectionHelper.getConnection();
			connection.setAutoCommit(false);
			pstmt=connection.prepareStatement(str);
			pstmt.setString(1, status);
			pstmt.setString(2, payid);
			int a=pstmt.executeUpdate();
			connection.commit();
			if(a>0)
			{
				logger.debug(payid+" updated to status "+status);
				bool=true;
			}
			else
			{
				logger.debug(payid+" updated Failed ");
			}
			connection.commit();
		}catch(Exception e)
		{
			try {
				connection.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return bool;
	}
	
	public static Map<String, String> getReversalData()
	{
		Connection connection = null;
		PreparedStatement pstmt=null;
		ResultSet rs=null;
		Map<String, String> map = null;
		String str="SELECT PAYMET_REF_NO,REV_PAYMENT_REF_NO,BRANCH_CODE,"
				+ "AMOUNT,REQ_TYPE,CHANNEL,REVERSALSTATUS,SERVICEID,FROMMOBILE,TOMOBILE,ACCCOUNTNUMBER,USERNAME FROM REV_RECHARGE_TRANS WHERE STATUS='O' AND TRANS_DTTM < (CURRENT_DATE-(10/1440)) AND  ROWNUM<2";
		try
		{
			System.out.println(str);
			map = new HashMap<>();
			connection = ConnectionHelper.getConnection();
			pstmt=connection.prepareStatement(str);
			rs = pstmt.executeQuery();
			if(rs.next())
			{
				map.put("payref", rs.getString("REV_PAYMENT_REF_NO"));
				map.put("orginpayref", rs.getString("PAYMET_REF_NO"));
				map.put("branchCode", rs.getString("BRANCH_CODE"));
				map.put("amount", rs.getString("AMOUNT"));
				map.put("reqtype", rs.getString("REQ_TYPE"));
				map.put("channel", rs.getString("CHANNEL"));
				map.put("reversalStatus", rs.getString("REVERSALSTATUS"));
				map.put("serviceid", rs.getString("SERVICEID"));
				map.put("frommobile", rs.getString("FROMMOBILE"));
				map.put("tomobile", rs.getString("TOMOBILE"));
				map.put("acccountNumber", rs.getString("ACCCOUNTNUMBER"));
				map.put("username", rs.getString("USERNAME"));
				map.put("caller", "poller");
			}
		}catch(Exception e)
		{
			try {
				connection.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
		finally
		{
			str=null;
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
			
		}
		return map;
	}
	public static boolean isAirtimeCredited(String raasid)
	{
		Connection connection = null;
		PreparedStatement pstmt=null;
		ResultSet rs=null;
		boolean bool = false;
		String str="SELECT COUNT(*) FROM RESULT_TRANSACTION WHERE RAASTXNREF=? AND RESPONSECODE='0000'";
		try
		{
			connection = ConnectionHelper.getConnection();
			pstmt=connection.prepareStatement(str);
			pstmt.setString(1, raasid);
			pstmt.executeUpdate();
			rs = pstmt.executeQuery();
			if(rs.next() && (rs.getInt(1)>0))
			{
				bool=true;
			}
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			str=null;
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return bool;
	}
	public static boolean isReversalExists(String rpayid)
	{
		Connection connection = null;
		PreparedStatement pstmt=null;
		ResultSet rs=null;
		boolean bool = false;
		String str="SELECT COUNT(*) FROM FUND_TRANSFER_TBL WHERE PAYMENTREFERENCE=? AND RESPONSECODE='00'";
		try
		{
			connection = ConnectionHelper.getConnection();
			pstmt=connection.prepareStatement(str);
			pstmt.setString(1, rpayid);
			pstmt.executeUpdate();
			rs = pstmt.executeQuery();
			if(rs.next() && (rs.getInt(1)>0))
			{
				bool=true;
			}
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			str=null;
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return bool;
	}
	public static String getServiceid(String rpayid)
	{
		Connection connection = null;
		PreparedStatement pstmt=null;
		ResultSet rs=null;
		String bool = "";
		String str="SELECT SERVICE_ID FROM FUND_TRANSFER_TBL WHERE PAYMENTREFERENCE=?";
		try
		{
			connection = ConnectionHelper.getConnection();
			pstmt=connection.prepareStatement(str);
			pstmt.setString(1, rpayid);
			pstmt.executeUpdate();
			rs = pstmt.executeQuery();
			System.out.println("rpayid "+rpayid);
			if(rs.next())
			{
				bool=rs.getString(1);
			}
			System.out.println("bool "+bool);
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			str=null;
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return bool;
	}
	public static void main(String[] args) {
		/*System.out.println(getReversalData().size());
		System.out.println(UpdateStatus("1", PROCESS));*/
		/*BufferedReader br = null;
		BufferedWriter bw = null;
		try {
		bw = new BufferedWriter(new FileWriter("C:\\Users\\rajku\\Desktop\\REVERSAL\\DUPLICATED_Withraas.csv"));
		br = new BufferedReader(new FileReader("C:\\Users\\rajku\\Desktop\\REVERSAL\\DUPLICATED.csv"));
		String line="";
		int i=0;
					while ((line=br.readLine())!=null) {
						System.out.println(line);
						if(i!=0)
						{
							String payref=line.split(",")[5].split(" ")[0];
							line =line+","+getServiceid(payref);
							bw.write(line);
							bw.newLine();
						System.out.println(i+"-"+line);
						
						
						}
						i++;
						}
					br.close();
					bw.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
		finally {
			try {
				br.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}*/
		/* String branchCode = request.has("branchCode")?request.getString("branchCode"):"";
		   String amount = request.has("amount")?request.getString("amount"):"" ;
		   String revpayref = request.has("payref")?request.getString("payref"):"" ;
		   String payref = revpayref.substring(1);
		   String channel = request.has("channel")?request.getString("channel"):"";
		   String reqtype = request.has("reqtype")?request.getString("reqtype"):"";
		   String reversalStatus = request.has("reversalStatus")?request.getString("reversalStatus"):"";
		   String tomobile = request.has("tomobile")?request.getString("tomobile"):"";
		   String serviceid = request.has("serviceid")?request.getString("serviceid"):"";
		   String frommobile = request.has("frommobile")?request.getString("frommobile"):"";
		   String acccountNumber = request.has("acccountNumber")?request.getString("acccountNumber"):"";
		   String username = request.has("username")?request.getString("username"):"";*/
		   
		JSONObject json=new JSONObject();
		
		try {
			json.put("amount", "5000");
			json.put("branchCode", "123");
			json.put("payref", "R4992900830985793590");
			json.put("channel", "USSD");
			json.put("reqtype", "RECHARGE");
			json.put("reversalStatus", "Y");
			json.put("tomobile", "2349070855568");
			json.put("serviceid", "96eb4099-c849-4a35-9a2c-6e326b1dc700|4992900830985793590");
			json.put("frommobile", "2349070855568");
			json.put("acccountNumber", "0005534521");
			json.put("username", "2349070855568");
			System.out.println(revRechargeTransInset(json));
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
 public static JSONObject revRechargeTransInset(JSONObject request)
 {

  Connection connection = null;
  PreparedStatement pstmt = null;
  String revRechargeQry=null   ;
  int i=0;
  JSONObject responseJson = new JSONObject();

  try
  {
  
   connection = ConnectionHelper.getConnection();
   
   String branchCode = request.has("branchCode")?request.getString("branchCode"):"";
   String amount = request.has("amount")?request.getString("amount"):"" ;
   String revpayref = request.has("payref")?request.getString("payref"):"" ;
   String payref = revpayref.substring(1);
   String channel = request.has("channel")?request.getString("channel"):"";
   String reqtype = request.has("reqtype")?request.getString("reqtype"):"";
   String reversalStatus = request.has("reversalStatus")?request.getString("reversalStatus"):"";
   String tomobile = request.has("tomobile")?request.getString("tomobile"):"";
   String serviceid = request.has("serviceid")?request.getString("serviceid"):"";
   String frommobile = request.has("frommobile")?request.getString("frommobile"):"";
   String acccountNumber = request.has("acccountNumber")?request.getString("acccountNumber"):"";
   String username = request.has("username")?request.getString("username"):"";

   logger.info("Request Json ["+request+"]");
   
   revRechargeQry = "INSERT INTO REV_RECHARGE_TRANS(PAYMET_REF_NO,REV_PAYMENT_REF_NO,BRANCH_CODE,AMOUNT," +
     "REQ_TYPE,CHANNEL,REVERSALSTATUS,SERVICEID,FROMMOBILE,TOMOBILE, "+
     " ACCCOUNTNUMBER,USERNAME,TRANS_DTTM,STATUS)  "+
     " VALUES(?,?,?,?,?,?,?,?,?,?,?,?,SYSDATE,'O') " ;

    logger.info("Reversal Recharge Query ["+revRechargeQry+"]");

    pstmt = connection.prepareStatement(revRechargeQry);
    pstmt.setString(1, payref ); 
    pstmt.setString(2, revpayref );
    pstmt.setString(3, branchCode );
    pstmt.setString(4, amount);
    pstmt.setString(5, reqtype );
    pstmt.setString(6, channel);
    pstmt.setString(7, reversalStatus ); 
    pstmt.setString(8, serviceid );
    pstmt.setString(9, frommobile );
    pstmt.setString(10, tomobile);
    pstmt.setString(11, acccountNumber );
    pstmt.setString(12, username);
    
    i = pstmt.executeUpdate();
    connection.commit();


    if (i == 1 ) {
     
     responseJson.put("respcode", "00");
     responseJson.put("respdesc", "Success" );
     logger.debug(" Successfully Inserted ");

     
    } else {

     responseJson.put("respcode", "01");
     responseJson.put("respdesc", "Fail" );
     logger.debug("insertion failed due to some error ");

    }
   logger.info("responseJson ["+responseJson+"]");

  }catch(Exception e)
  {
   e.printStackTrace();
  } finally {

   ConnectionHelper.closePreparedStatement(pstmt);
   ConnectionHelper.closeConnection(connection);
   pstmt = null;
   connection = null;
  }
  return responseJson;

 }
}
