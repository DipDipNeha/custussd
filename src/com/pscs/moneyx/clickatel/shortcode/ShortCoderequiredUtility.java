package com.pscs.moneyx.clickatel.shortcode;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.ServiceRequestClient;
import com.pscs.moneyx.clickatel.processor.SessionManger;
import com.pscs.ussd.util.CommonServiceDao;
import com.pscs.ussd.util.GetuserID;

public class ShortCoderequiredUtility {

	public static JSONArray getaccounts(JSONObject resp)
	{
		
		 JSONArray json;
		 JSONArray responce=null;
		try {
			json = resp.getJSONArray("balInfo");
			JSONObject getreal=new JSONObject();
			  JSONArray test=new JSONArray();
			  JSONObject balancearry=new JSONObject();
			  responce=new JSONArray();
			   for(int i=0;i<json.length();i++)
			   {
				   getreal=json.getJSONObject(i);
				   test=getreal.getJSONArray("custAcctInfo");
				   for(int j=0;j<test.length();j++)
				   {
					   balancearry=test.getJSONObject(j);
					   responce.put(balancearry.getString("accountNo")+"-"+balancearry.getString("totalbalance"));
				   }
			   }
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		   
		return responce;
		
	}
	
	public static JSONArray getaccountswithuser(JSONObject resp)
	{
		
		 JSONArray json;
		 JSONArray responce=null;
		try {
			json = resp.getJSONArray("balInfo");
			JSONObject getreal=new JSONObject();
			  JSONArray test=new JSONArray();
			  JSONObject balancearry=new JSONObject();
			  responce=new JSONArray();
			   for(int i=0;i<json.length();i++)
			   {
				   getreal=json.getJSONObject(i);
				   test=getreal.getJSONArray("custAcctInfo");
				   for(int j=0;j<test.length();j++)
				   {
					   balancearry=test.getJSONObject(j);
					   responce.put(balancearry.getString("accountNo"));
					   System.out.println("getaccounts: "+responce);
				   }
			   }
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		   
		return responce;
		
	}
	public static JSONObject fundtransferprocess(JSONObject request)
	{
		JSONObject resp=new JSONObject();
		org.json.JSONObject serviceresp=null;
		
		try
		{
			String pwd=CommonServiceDao.genaratePassword(request.getString("pin"));
			String getpassword=SessionManger.IsValidCustomerPin(request.getString("mobno"));
			if(pwd.equals(getpassword))
			{
		//	String userid=GetuserID.getmobileUser(request.getString("mobno"));
			org.json.JSONObject resp1= ServiceRequestClient.getcustInfo(request.getString("otheracc"));
			request.put("mobno", request.getString("mobno"));
			request.put("amount", request.getString("amount"));
			request.put("toacccountNumber", request.getString("otheracc"));
			request.put("fromAcccountNumber", SessionManger.getacc(request.getString("mobno")));
			request.put("branchCode", resp1.getString("branchcode")==null?"yy":resp1.getString("branchcode"));
			//request.put("username", userid==null?request.getString("mobno"):userid);
			request.put("username", request.getString("mobno"));
			request.put("channel", "USSD");
			request.put("description", "FUND TRANSFER  DIERACT CODE");
//			serviceresp=ServiceRequestClient.fundtranssameacc(request);
			System.out.println("resp: "+serviceresp);
			if("00".equals(serviceresp.getString("respcode")))
			{
				resp.put("msg", serviceresp.getString("responseMessage"));//respcode
				resp.put("respcode", serviceresp.getString("respcode"));//BatchId
				resp.put("BatchId", serviceresp.getString("BatchId"));
			}
			else
			{
				resp.put("msg", serviceresp.getString("respdesc"));//respdesc
				resp.put("respdesc", serviceresp.getString("respdesc"));//respdesc
				
			}
			}
			else
			{
				resp.put("msg", "INVALID_PIN");
				resp.put("respcode", "09");
				
			}
		}catch(JSONException e)
		{
			e.printStackTrace();
		}
		return resp;
	}
	
	public static JSONObject fundtransferotherBankprocess(JSONObject request)
	{
		JSONObject resp=new JSONObject();
		org.json.JSONObject serviceresp=null;
		try
		{
			String pwd=CommonServiceDao.genaratePassword(request.getString("pin"));
			String getpassword=SessionManger.IsValidCustomerPin(request.getString("mobno"));
			if(pwd.equals(getpassword))
			{
			org.json.JSONObject resp1= ServiceRequestClient.getcustInfo(request.getString("otheracc"));
			request.put("mobno", request.getString("mobno"));
			request.put("amount", request.getString("amount"));
			request.put("toacccountNumber", request.getString("otheracc"));
			request.put("fromAcccountNumber", SessionManger.getacc(request.getString("mobno")));
			request.put("branchCode", resp1.getString("branchcode")==null?"yy":resp1.getString("branchcode"));
			request.put("username", GetuserID.getmobileUser(request.getString("mobno")));
			request.put("channel", "USSD");
			request.put("description", "FUND TRANSFER  OTHER BANK");
			serviceresp=shortcoderequestclient.fundtransOtheracc(request);
			System.out.println("resp: "+serviceresp);
			if("00".equals(serviceresp.getString("respcode")))
			{
				resp.put("msg", serviceresp.getString("responseMessage"));//respcode
				resp.put("respcode", serviceresp.getString("respcode"));//BatchId
				resp.put("BatchId", serviceresp.getString("BatchId"));
			}
			else
			{
				resp.put("msg", serviceresp.getString("respdesc"));//respdesc
				resp.put("respcode", serviceresp.getString("respcode"));
			}
			}
			else
			{
				resp.put("msg", "INVALID_PIN");
				resp.put("respcode", "09");
			}
		}catch(JSONException e)
		{
			e.printStackTrace();
		}
		return resp;
	}
	
	//
	
	public static JSONObject airtimeself(JSONObject request)
	{
		JSONObject resp=new JSONObject();
		org.json.JSONObject serviceresp=null;
		try
		{
			
			
			 	request.put("userid", GetuserID.getmobileUser(request.getString("mobno")) );
			    request.put("reqtype", "PAY_BILL" );
			    request.put("channel", "USSD");
			    request.put("amount", request.getString("amount"));
			    request.put("paymentcode", "123123");
			    request.put("mobile", request.getString("mobno"));
			    request.put("custid", request.getString("mobno"));
			    request.put("account", SessionManger.getacc(request.getString("mobno")));
			    request.put("fee", "");
			    request.put("pin", "");
			    request.put("billername", "");
			    request.put("authtype", "");
			    request.put("transdesc", "AIRTIME SELF");
			    request.put("authvalue", "");
			serviceresp=shortcoderequestclient.airtimeselfrecharge(request);
			System.out.println("resp: "+serviceresp);
			
			
		}catch(JSONException e)
		{
			e.printStackTrace();
		}
		return serviceresp;
	}
}
