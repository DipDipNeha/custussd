package com.pscs.moneyx.clickatel.shortcode;

import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import org.json.JSONArray;

import com.pscs.moneyx.clickatel.processor.ServiceRequestClient;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.GetuserID;
import com.pscs.ussd.util.Utilities;

public class ShortCodeProcessor extends Utilities implements CoreConstants {

	static Logger logger = Logger.getLogger(ShortCodeProcessor.class);
	public static JSONObject getbalance(JSONObject request)
	{
		JSONObject response=null;
		String username=null;
		org.json.JSONObject custdet=null;
		JSONArray requestaccountarry=null;
		String finalmeg=null;
		String user=null;
		try
		{
		response = new JSONObject();
		System.out.println("REQUEST: ["+request+"]");
		   if(request.getBoolean(ISVALID))
			{
			   System.out.println("getbalance Method");
			   //ShortCodeRequestInsert.insertBalanceEnquiryRequest(request);
			   username=GetuserID.getmobileUser(request.getString("msisdn"));
			   if(username!=null)
			   {
				custdet=ServiceRequestClient.getaccountbyUsername(username);
				if(custdet!=null)
				{
					requestaccountarry=ShortCoderequiredUtility.getaccounts(custdet);
					StringBuilder sb = new StringBuilder();
					if(requestaccountarry.length()>0)
					{
						for (int i = 0; i < requestaccountarry.length(); i++) {
							sb.append((i+1)+"."+requestaccountarry.get(i)).append(NEXT_LINE);
						}
						
					}
					   finalmeg="Welcome to UnionMobile"+NEXT_LINE+NEXT_LINE+sb.toString();
					   response.put(RESPONSE_KEY_MESSAGE, finalmeg);
				}
				else
				{
					   finalmeg="Getting Error  form Service"+NEXT_LINE+NEXT_LINE;
					   response.put(RESPONSE_KEY_MESSAGE, finalmeg);
				}
			   }
			   else
			   {
				   finalmeg="Welcome to UnionMobile"+NEXT_LINE+NEXT_LINE+getBalancebayMobile(request.getString("msisdn"));
				   response.put(RESPONSE_KEY_MESSAGE, finalmeg);
			   }
			       
		   }
		   else
		   {
		    response.put(RESPONSE_KEY_MESSAGE, "Invalid Arguments");
		   }
		   response.put(REQUEST_KEY_SESSIONID, request.getString(REQUEST_KEY_SESSIONID));
		   response.put(REQUEST_KEY_MSISDN, request.getString(REQUEST_KEY_MSISDN));
		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return response;
	}
	
	public static JSONObject fundTransferUnion(JSONObject request)
	{
		org.json.JSONObject reque=null;
		JSONObject response=null;
		org.json.JSONObject getreq=null;
		String finalmeg=null;
		try
		{
			response = new JSONObject();
			logger.debug("REQUEST: ["+request+"]");
			 ShortCodeRequestInsert.insertBalanceEnquiryRequest(request);
			   if(request.getBoolean(ISVALID))
				{
					reque=new org.json.JSONObject();
					
					reque.put("mobno", request.getString("msisdn"));
					reque.put("amount", request.getString("amount"));
					reque.put("otheracc", request.getString("otheracc"));
					reque.put("pin", request.getString("pin"));
					getreq=ShortCoderequiredUtility.fundtransferprocess(reque);
					System.out.println("getreq: "+getreq);
					if("00".equals(getreq.getString("respcode")))
					{
						finalmeg=getreq.getString("msg")+NEXT_LINE+NEXT_LINE;
						String message = "Fund Transfer Sucess.Your Batch  No ["+getreq.getString("BatchId")+"]";
						//ServiceRequestClient.sms(request.getString("msisdn"),message);
					}
					else if("09".equals(getreq.getString("respcode")))
					{
						finalmeg="Fund Transfer Fail"+NEXT_LINE+getreq.getString("msg");
						
					}
					else
					{
						finalmeg="Fund Transfer Fail"+NEXT_LINE+getreq.getString("respdesc");
						String message = "Fund Transfer Fail"+getreq.getString("msg");
						//ServiceRequestClient.sms(request.getString("msisdn"),message);
					}
					response.put(RESPONSE_KEY_MESSAGE, finalmeg);
				 }
			   else
			   {
			    response.put(RESPONSE_KEY_MESSAGE, "Invalid Arguments");
			   }
			   response.put(REQUEST_KEY_SESSIONID, request.getString(REQUEST_KEY_SESSIONID));
			   response.put(REQUEST_KEY_MSISDN, request.getString(REQUEST_KEY_MSISDN));
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return response;
	}
	
	public static JSONObject fundTransferOther(JSONObject request)
	{
		org.json.JSONObject reque=null;
		JSONObject response=null;
		org.json.JSONObject getreq=null;
		String finalmeg=null;
		try
		{
			response = new JSONObject();
			logger.debug("REQUEST: ["+request+"]");
		   if(request.getBoolean(ISVALID))
			{
				reque=new org.json.JSONObject();
				reque.put("mobno", request.getString("msisdn"));
				reque.put("amount", request.getString("amount"));
				reque.put("otheracc", request.getString("otheracc"));
				reque.put("pin", request.getString("pin"));
				getreq=ShortCoderequiredUtility.fundtransferotherBankprocess(reque);
				System.out.println("getreq: "+getreq);
				if("00".equals(getreq.getString("respcode")))
				{
					finalmeg=getreq.getString("responseMessage")+NEXT_LINE+NEXT_LINE;
					String message = "Fund Transfer Sucess.Your Batch  No ["+getreq.getString("BatchId")+"]";
					//ServiceRequestClient.sms(request.getString("msisdn"),message);
				}
				else if("09".equals(getreq.getString("respcode")))
				{
					finalmeg="Fund Transfer Fail"+NEXT_LINE+getreq.getString("msg");
					
				}
				else
				{
					finalmeg="Fund Transfer Fail"+NEXT_LINE+getreq.getString("respdesc");
					String message = "Fund Transfer Sucess.Your Batch  No ["+getreq.getString("BatchId")+"]";
					//ServiceRequestClient.sms(request.getString("msisdn"),message);
				}
				response.put(RESPONSE_KEY_MESSAGE, finalmeg);
			}
		   else
		   {
		    response.put(RESPONSE_KEY_MESSAGE, "Invalid Arguments");
		   }
		   response.put(REQUEST_KEY_SESSIONID, request.getString(REQUEST_KEY_SESSIONID));
		   response.put(REQUEST_KEY_MSISDN, request.getString(REQUEST_KEY_MSISDN));
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return response;
	}
	
	public static JSONObject airtimeRechargeSelf(JSONObject request)
	{
		org.json.JSONObject reque=null;
		JSONObject response=null;
		org.json.JSONObject getreq=null;
		try
		{
			reque=new org.json.JSONObject();
			reque.put("mobno", request.getString("mobno"));
			reque.put("amount", request.getString("amount"));
			getreq=ShortCoderequiredUtility.airtimeself(reque);
			System.out.println("getreq: "+getreq);
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return response;
	}
	public static JSONObject airtimeRechargeThirdParty(JSONObject request)
	{
		JSONObject response = new JSONObject();
		
		return response;
	}
	public static void main(String args[])
	{
		JSONObject request=new JSONObject();
		JSONObject response=new JSONObject();
		/*response=getbalance(request);
		System.out.println("GET BALANCE: :"+response);*/
		
		/*========================*/
		try {
			request.put("mobno", "2348036010740");
			request.put("amount", "100");
			request.put("otheracc", "0000790887");
			request.put("pin", "1234");
			fundTransferUnion(request);
			//System.out.println("Fund transfer responce:"+response);
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static String getBalancebayMobile(String mob)
	{
		org.json.JSONObject respvalues=null;
		String finalString="";
		try
		{
			String resp =ServiceRequestClient.getacc(mob);
			org.json.JSONObject received = new org.json.JSONObject(resp); 
			JSONArray accounts = received.getJSONArray("Accounts");
			StringBuilder sb = new StringBuilder();
			if(accounts.length()>0)
			{
			
			if(resp !=null && accounts.length()>0)
			{
				
				for (int i = 0; i < accounts.length(); i++) {
					System.out.println("AccountNo: "+accounts.getString(i));
					respvalues=ServiceRequestClient.getcustInfo(accounts.getString(i));
					sb.append((i+1)+"."+accounts.getString(i)+"-"+respvalues.getString("bal")).append(NEXT_LINE);
				}
				
			}
			finalString=sb.toString();
			
		}
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return finalString;
	}
	
	
}
