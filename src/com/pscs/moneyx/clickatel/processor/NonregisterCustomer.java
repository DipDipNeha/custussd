package com.pscs.moneyx.clickatel.processor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import java.util.UUID;

import org.apache.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.pscs.moneyx.clickatel.bean.ReserveFundRequest;
import com.pscs.moneyx.util.ConnectionHelper;

public class NonregisterCustomer {

	static Logger logger = Logger.getLogger(NonregisterCustomer.class);
	
	public static String insertnonregreserfunds(ReserveFundRequest request,long starttime)
	{
		
		Connection connection = null;
		PreparedStatement pstmt = null;
		JSONObject response=null;
		JSONObject resp=null;
		String uniqueID=null;
		JSONObject checkdata=null;
		String transactionID=null;
		String payref=null;
		String qry="INSERT INTO RESER_FUND_TRANFER(SLO,CLIENTTXNREF,RAASTXNREF,PRODUCTID,PRODUCTTYPE,PURCHASEAMOUNT,SOURCEIDENTIFIER,TARGETIDENTIFIER,"
				+ "CHANNELID,CHANNELNAME,CHANNELSESSIONID,AUTHCODE,TIMESTAMP,RESPCODE,TRANSREFNO,STATUS,TRANSTIMESTAMP,DEBIT_REF_NO)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		// int i = 0;
		JSONObject respon=null;
		try
		{
			response=new JSONObject();
			respon=new JSONObject();
			checkdata=new JSONObject();
			//logger.debug("Josn String: "+request);respcode
				payref="U"+String.valueOf(Math.abs(new Random().nextLong()));
			 	uniqueID = UUID.randomUUID().toString().substring(12);
			 	Timestamp timestamp = new Timestamp(System.currentTimeMillis());
				connection = ConnectionHelper.getConnection();
				pstmt = connection.prepareStatement(qry);
				pstmt.setString(1, getUniqeID());
				pstmt.setString(2, request.getClientTxnRef());
				pstmt.setString(3, request.getRaasTxnRef());
				pstmt.setInt(4, request.getProductId());
				pstmt.setInt(5, request.getProductType());
				pstmt.setString(6,getAmount(request.getAmount()));
				pstmt.setString(7, request.getSourceIdentifier());
				pstmt.setString(8, request.getTargetIdentifier());
				pstmt.setInt(9, request.getChannelId());
				pstmt.setString(10, request.getChannelName());
				pstmt.setString(11, request.getChannelSessionId());
				//pstmt.setString(12, request.getAuthCode());
				pstmt.setString(12, "XXXX");
				pstmt.setString(13, request.getTimestamp());
				pstmt.setString(14, "");
				//pstmt.setString(15, uniqueID);
				pstmt.setString(15, payref);
				pstmt.setString(16, "P");
				pstmt.setTimestamp(17, timestamp);
				//pstmt.setString(18, payref);
				pstmt.setString(18, payref);
				int result=pstmt.executeUpdate();
				connection.commit();
				
				ConnectionHelper.closePreparedStatement(pstmt);
				ConnectionHelper.closeConnection(connection);
				
				if(result>0)
				{
					logger.debug("Insert Non registerd Customer Data");
					transactionID=request.getClientTxnRef()+"|"+request.getRaasTxnRef();
					checkdata.put("SourceIdentifier", request.getSourceIdentifier());
					checkdata.put("Amount", request.getAmount());
					checkdata.put("AuthCode", request.getAuthCode());
					checkdata.put("transactionID", transactionID);
					checkdata.put("payref", payref);
					checkdata.put("ChannelSessionId", request.getChannelSessionId());
					checkdata.put("starttime", starttime);
					checkdata.put("TargetIdentifier", request.getTargetIdentifier());
					checkdata.put("clicktellreq", request.toString());	
					checkdata.put("clientid", request.getClientTxnRef());
					checkdata.put("raasid", request.getRaasTxnRef());
					
					if(IsnonRegCustomer(request.getSourceIdentifier()))
					{
						logger.debug("Existing non Reg Customer ");
						resp=nonregcustomerExistrecharge(checkdata);
					}else
					{
						logger.debug("non Reg Customer");
						resp=nonregcustomertrecharge(checkdata);
					}
					
					response.put("responseCode", resp.getString("respcode"));
					response.put("reserveFundsTxnRef", payref);
					
					
				}
			
			
		}
		catch(SQLException e)
		{
			logger.debug("GET DUBLICATED REQUEST");
			try {
				response.put("responseCode", "GET DUBLICATED REQUEST");
				response.put("reserveFundsTxnRef", payref);
			} catch (JSONException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
		catch(Exception e)
		{
			try {
				response.put("responseCode", "DUBLICATED REQUEST");
				response.put("reserveFundsTxnRef", payref);
			} catch (JSONException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return response.toString();
		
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
	private static String getAmount(int amount)
	{
		String amt = "0";
		
		String samount= String.valueOf(amount);
		amt = samount.substring(0, samount.length()-2)+"."+samount.substring(samount.length()-2);
		
		return amt;
	}
	
	public static  boolean IsnonRegCustomer(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		int count=0;
		try {
			conn = ConnectionHelper.getConnection();
			String Query="SELECT COUNT(*) AS COUNT FROM NON_REG_CUSTOMER WHERE  USERID=?";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if(rs.next()) 
			{
				count=rs.getInt("COUNT");
				if(count>0)
				{
					bool=true;
				}
				
			}
		} catch (SQLException  ex) {

			ex.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		logger.debug("Boolean values::"+bool);
		return bool;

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
	
	public static JSONObject nonregcustomertrecharge(JSONObject reqData)
	{
		Connection connection = null;
		PreparedStatement pstmt = null;
		
		
		ResultSet rs=null;
		JSONObject response=null;
		String accountNo=null;
		JSONObject withrequest=null;
		String  bal=null;
		String balturnuptime=null;
		String sttime=null;
		String actname=null;
		JSONObject respon=null;
		JSONObject actreq=null;
		try
		{
			response=new JSONObject();
			//connection = ConnectionHelper.getConnection();
			JSONObject request = new JSONObject();
			
							
							request.put("phoneNumber", reqData.getString("SourceIdentifier"));
							logger.debug("ACCOUNT REQUEST :"+request);
							respon=ServiceRequestClient.getaccfornonreg(request);
							logger.debug("ACCOUNT RESPONCE:"+respon);
							reqData.put("getaccreq", request.toString());
							reqData.put("getaccres", respon.toString());
							
						if(isGoodString(respon.toString()))
						{
							if("00".equals(respon.getString("rescode")))
							{
								
								actreq=getrequiredData(respon);
								accountNo=actreq.getString("account");
								reqData.put("accountNo", accountNo);
								logger.debug("FINAL JSON :"+reqData);
							long stime = System.currentTimeMillis();
							//JSONObject resp=ServiceRequestClient.getcustomerBalance(accountNo);
						 logger.info("TURN-UP-TIME: [FUNDTRANS_REQUEST]" +" FUNDTRNS TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
						 long custbalturnup=System.currentTimeMillis()-stime;
						 
									actname=actreq.getString("actname");
									//actname="NA";
									balturnuptime=String.valueOf(custbalturnup);
									sttime=String.valueOf(reqData.getLong("starttime"));
									logger.debug("transactionID: "+reqData.getString("transactionID")+"]Account Name: ["+actname+"] baltrunuptime: ["+balturnuptime+"] sttime :["+sttime+"]");
									if(isAvailableExceedAmount(reqData.getInt("Amount")))
									{
									  bal=actreq.getString("actwithbal");//withdrawbal//bal
									  //bal=resp.getString("bal");
									  	if(reqData.getInt("Amount")>=5000)
											{
									  		
											if(isAccountAvailableBalance(bal))
												{
		
												
													if(isAvailableAmount(bal,reqData.getInt("Amount")))
													{
															
														
															withrequest=  null;//ServiceRequestClient.NgcashwithDrawalrecharge(accountNo, getAmount(reqData.getInt("Amount")), reqData.getString("SourceIdentifier"),reqData.getString("transactionID"),reqData.getString("payref"),reqData.getString("TargetIdentifier"),actname,balturnuptime,sttime);
															if(withrequest != null && "00".equals(withrequest.getString("respcode")))
															{
																	logger.debug("SUCCESS");
																	response.put("respcode", "0000");
															}
															else if("51".equals(withrequest.getString("respcode")))
															{
																logger.debug("INSUFICENT FUNDS");
																response.put("respcode", "2010");
															}
															else
															{
																//here getting large amount.
																//Thread.sleep(12000);
																response.put("respcode", "2060");
															}
														
								
													}
													
												else
												{
													logger.debug("Insufficient funds");
													response.put("respcode", "2010");
												}
												
										}else
											{
												//logger.debug("Insufficient funds");
												response.put("respcode", "2010");
											}
								}
									else
									{
										logger.debug("Below minimum amount");
										response.put("respcode", "2050");
									}
									
									  	
									  	
								}
									else
									{
										logger.debug("amount exceed");
										response.put("respcode", "2040");
									}
									
							
							}
							else
							{
								logger.debug("getting Exception from service");
								response.put("respcode", "2060");
							}
									
						}
						else
						{
							logger.debug("getting Exception from service");
							response.put("respcode", "2060");
						}
				
						insertresernonregcust(reqData);
			
		}catch(Exception e)
		{
			try {
				response.put("respcode", "01");
				logger.debug("Exception Flow:"+e.getMessage());
			} catch (JSONException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return response;
		
	}
	
	public static JSONObject nonregcustomerExistrecharge(JSONObject req)
	{
		Connection connection = null;
		PreparedStatement pstmt = null;
		
		ResultSet rs=null;
		JSONObject response=null;
		String accountNo=null;
		JSONObject withrequest=null;
		String  bal=null;
		String balturnuptime=null;
		String sttime=null;
		String actname=null;
	
		try
		{
			response=new JSONObject();
			//connection = ConnectionHelper.getConnection();
				
				accountNo=getaccountofnonreg(req.getString("SourceIdentifier"));
					
						String status=getaccountofnonregstatus(accountNo);
						if("A".equals(status))
							{
						
							long stime = System.currentTimeMillis();
							JSONObject resp=null;//ServiceRequestClient.getcustomerBalance(accountNo);
						 logger.info("TURN-UP-TIME: [FUNDTRANS_REQUEST]" +" FUNDTRNS TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
						 long custbalturnup=System.currentTimeMillis()-stime;
						if("00".equals(resp.getString("respcode")))
								{
									actname=resp.getString("actname");
									//actname="NA";
									balturnuptime=String.valueOf(custbalturnup);
									sttime=String.valueOf(req.getLong("starttime"));
									logger.debug("transactionID: +"+req.getString("transactionID")+"]Account Name: ["+actname+"] baltrunuptime: ["+balturnuptime+"] sttime :["+sttime+"]");
									if(isAvailableExceedAmount(req.getInt("Amount")))
									{
									  bal=resp.getString("withdrawbal");//withdrawbal//bal
									  	if(req.getInt("Amount")>=5000)
											{
									  		
											if(isAccountAvailableBalance(bal))
												{
												
													if(isAvailableAmount(bal,req.getInt("Amount")))
													{
															
														
															withrequest=null;//ServiceRequestClient.NgcashwithDrawalrecharge(accountNo, getAmount(req.getInt("Amount")), req.getString("SourceIdentifier"),req.getString("transactionID"),req.getString("payref"),req.getString("TargetIdentifier"),actname,balturnuptime,sttime);
															if(withrequest != null && "00".equals(withrequest.getString("respcode")))
															{
																	logger.debug("SUCCESS");
																	response.put("respcode", "0000");
															}
															else if("51".equals(withrequest.getString("respcode")))
															{
																logger.debug("INSUFICENT FUNDS");
																response.put("respcode", "2010");
															}
															else
															{
																//here getting large amount.
																//Thread.sleep(12000);
																logger.debug("EXCEPTION CASE");
																response.put("respcode", "2060");
															}
														
								
													}
													
												else
												{
													logger.debug("Insufficient funds");
													response.put("respcode", "2010");
												}
												
										}else
											{
												//logger.debug("Insufficient funds");
												response.put("respcode", "2010");
											}
								}
									else
									{
										logger.debug("Below minimum amount");
										response.put("respcode", "2050");
									}
									
									  	
									  	
								}
									else
									{
										logger.debug("amount exceed");
										response.put("respcode", "2040");
									}
									
							}
							else
							{
								//Thread.sleep(120000);
								//logger.debug("Server Shut Down");need requir to add if server is down
								response.put("respcode", "2060");
							}
									
						}
					//else
					
						else
						{
							logger.debug("Blacklisted");
							response.put("respcode", "2070");
						}
				
				
			
		}catch(Exception e)
		{
			try {
				response.put("respcode", "01");
				logger.debug("Exception Flow:"+e.getMessage());
			} catch (JSONException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return response;
		
	}
	public static  String getaccountofnonreg(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String prim_acc=null;
		try {
			conn = ConnectionHelper.getConnection();
			String Query="SELECT PRIM_ACCOUNT  FROM NON_REG_CUSTOMER WHERE  USERID=? AND CUST_STATUS='A'";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if(rs.next()) 
			{
				prim_acc=rs.getString("PRIM_ACCOUNT");
			}
			logger.debug("primary account for non register customer::"+prim_acc);
		} catch (SQLException  ex) {

			ex.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		logger.debug("Boolean values::"+prim_acc);
		return prim_acc;

	}
	public static  String getaccountofnonregstatus(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String prim_acc=null;
		try {
			conn = ConnectionHelper.getConnection();
			String Query="SELECT CUST_STATUS  FROM NON_REG_CUSTOMER WHERE  PRIM_ACCOUNT=?";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if(rs.next()) 
			{
				prim_acc=rs.getString("CUST_STATUS");
			}
			logger.debug("primary account for non register customer::"+prim_acc);
		} catch (SQLException  ex) {

			ex.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		logger.debug("Boolean values::"+prim_acc);
		return prim_acc;

	}
	public static boolean isAvailableAmount(String accBal, long rechargeAmt)
	{
	 boolean bool = false;
	 accBal=(accBal.indexOf(",")>0)?(accBal.replaceAll(",", "")):accBal;
	 accBal=(accBal.indexOf(".")>0)?(accBal.replaceAll("\\.", "")):accBal;
	 if(new Long(accBal).longValue()>=new Long(rechargeAmt).longValue())
	 {
	  bool = true;
	 }
	 return bool;
	}
	
	public static boolean isAccountAvailableBalance(String accBal)
	{
	 boolean bool = false;
	 accBal=(accBal.indexOf(",")>0)?(accBal.replaceAll(",", "")):accBal;
	 accBal=(accBal.indexOf(".")>0)?(accBal.replaceAll("\\.", "")):accBal;
	 logger.debug("account bal:"+accBal);
	 if(new Long(accBal).longValue()>=5000)
	 {
	  bool = true;
	 }
	 return bool;
	}
	public static boolean isAvailableExceedAmount(long rechargeAmt)
	{
	 boolean bool = false;
	 
	 if(2000000>=new Long(rechargeAmt).longValue())
	 {
	  bool = true;
	 }
	 return bool;
	}
	public static boolean isGoodString(String str)
	{
		if(str == null )
		{
			return false;
		}
		if(str.trim().length()==0 || "null".equals(str))
		{
			return false;
		}
		return true;
	}
	
	public static JSONObject getrequiredData(JSONObject request)
	{
	 JSONArray jsarry=null;
	 String account=null;
	 String accname=null;
	 JSONObject requ=null;
	 String actwithbal=null;
	 try {
		//recivereq=request.getJSONObject("Accounts");
		 //JSONObject checkrep=ServiceRequestClient.getaccfornonreg("2348033808725");
		 requ=new JSONObject();
		jsarry=request.getJSONArray("Accounts");
		//jsarry=checkrep.getJSONArray("Accounts");
		for(int i = 0; i < jsarry.length(); i++)
		{
		      JSONObject objects = jsarry.getJSONObject(i);
		     if((objects.getString("product")).contains("SA"))
		     {
		    	 logger.debug(objects.getString("account")+"=="+objects.getString("product"));
		    	 account=objects.getString("account");
		    	 accname=objects.getString("actname");
		    	 actwithbal=objects.getString("actwithbal");
		    	 break;
		    	 
		     }
		    
		}
		requ.put("account", account);
		requ.put("actname", accname);
		requ.put("actwithbal", actwithbal);
		logger.debug(requ);
		
	} catch (JSONException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	 
	 return requ;
	}
	
	public static  boolean insertresernonregcust(JSONObject reqDataInsert)
	{

		int userid=-1;
		Connection connection = null;
		PreparedStatement pstmt = null;
		JSONObject request=null;
		String payref=null;
		boolean status=false;
		String qry=" insert into  NON_REG_CUSTOMER (NREGID,USERID,ONBOARD,GETACCOUNT_REQ,GETACCOUNT_RESP,PRIM_ACCOUNT,AMOUNT,PAYMENTREFNO,CLIENT_ID,RAASID,AIRTIME_REQ,AIRTIME_RESP)"+
				" values(?,?,SYSDATE,?,?,?,?,?,?,?,?,?)";
		//logger.debug("QRY: "+qry);
		try
		{
			logger.debug("reqDataInsert>>>>"+reqDataInsert);
			payref=String.valueOf(Math.abs(new Random().nextLong()));
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, payref);
			pstmt.setString(2, reqDataInsert.getString("SourceIdentifier"));
			pstmt.setString(3, reqDataInsert.getString("getaccreq"));
			pstmt.setString(4, reqDataInsert.getString("getaccres"));
			pstmt.setString(5, reqDataInsert.getString("accountNo"));
			pstmt.setString(6, getAmount(reqDataInsert.getInt("Amount")));//reqData.getInt("Amount")
			pstmt.setString(7, reqDataInsert.getString("payref"));
			pstmt.setString(8, reqDataInsert.getString("clientid"));
			pstmt.setString(9, reqDataInsert.getString("raasid"));
			pstmt.setString(10, reqDataInsert.getString("clicktellreq"));
			pstmt.setString(11, "");
			
			int count=pstmt.executeUpdate();
			connection.commit();
			if(count>0)
			{
				status=true;
			}
			logger.debug("RESER FUND STATUS INSERTION:"+status);
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return status;
		
	}
	
	public static void main(String args[])
	{
		JSONObject request=new JSONObject();
		logger.debug(getrequiredData(request));
	}
}
