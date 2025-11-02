package com.pscs.ussd.util;

import org.json.JSONException;
import org.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.ServiceRequestSender;

public class ClickatalRecharge {
	
	private static final String URL ="http://172.16.10.207:5979/UBNserviceintegrator/ServiceRequestReciever";
	public static void main(String args[])
	{

	getcustInfo("0005534521");
	

	/*JSONObject resp=cashwithDrawalrecharge("0005534521", "100.00", "329", "CEVA");
	System.out.println(resp);*/
	
	/*JSONObject resp=cashdepositrecharge("0005534521", "100", "329", "CEVA");
	System.out.println(resp);*/
	}
	
	public static JSONObject  getcustInfo(String acctnumber)
	 {
	  JSONObject request = new JSONObject();
	  JSONObject resp=null;
	  try {
	   request.put("reqtype", "BALBYACC");
	   //request.put("acctnumber", acctnumber);
	   request.put("acctnumber", acctnumber);
	   System.out.println("Request ["+request+"]");
	   String response =ServiceRequestSender.postRequest(URL, request);
	   System.out.println("Response ["+response+"]");
	   resp=new JSONObject(response);
	  } catch (JSONException e) {
	   e.printStackTrace();
	  }
	  return resp;
	 }
	
	public static JSONObject  cashwithDrawalrecharge(String accno, String amt, String branchCode,String username)
	{
		JSONObject request = new JSONObject();
		JSONObject response = null;
		try {
			System.out.println("Cashwithdrawal..auth."+accno+ " "+amt +" "+" "+username );
			request.put("reqtype", "RECHARGE");
			request.put("acccountNumber", accno);
			request.put("amount", amt);
			request.put("branchCode", branchCode);
			request.put("username", username);
			request.put("channel", "USSD");
			request.put("reversalStatus", "N");
			System.out.println("Request ["+request+"]");
			String resp =ServiceRequestSender.postRequest(URL, request);
			response = new JSONObject(resp);
			System.out.println("Response ["+response.toString()+"]");
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return response;
	}
	
	public static JSONObject  cashdepositrecharge(String accno, String amt, String branchCode,String username)
	{
		JSONObject request = new JSONObject();
		JSONObject response = null;
		try {
			System.out.println("cash deposit recharge..auth."+accno+ " "+amt +" "+" "+username );
			request.put("reqtype", "RECHARGE");
			request.put("acccountNumber", accno);
			request.put("amount", amt);
			request.put("branchCode", branchCode);
			request.put("username", username);
			request.put("channel", "USSD");
			request.put("reversalStatus", "Y");
			System.out.println("Request ["+request+"]");
			String resp =ServiceRequestSender.postRequest(URL, request);
			response = new JSONObject(resp);
			System.out.println("Response ["+response.toString()+"]");
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return response;
	}
}
