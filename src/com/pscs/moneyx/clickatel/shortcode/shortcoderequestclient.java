package com.pscs.moneyx.clickatel.shortcode;

import java.util.ResourceBundle;

import org.json.JSONException;
import org.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.ServiceRequestClient;
import com.pscs.moneyx.clickatel.processor.ServiceRequestSender;

public class shortcoderequestclient {

	static ResourceBundle resourceBundle = ResourceBundle.getBundle("configs/service");	
	private static final String URL=resourceBundle.getString("URL");
		static org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(ServiceRequestClient.class);
		
	public static void main(String[] args) {
		
	}
	
	
	
	public static JSONObject  getaccountbyUsername(String username)
	 {
	  
	  JSONObject resp=null;
	  JSONObject request=null;
	  try {
		  request=new JSONObject();
		   request.put("reqtype", "BAL");
		  request.put("username", username);
		   request.put("channel", "USSD");
		   logger.debug("[shortcoderequestclient][getaccountbyUsername][REQUEST:] ["+request+"]");
		   logger.debug("[shortcoderequestclient][getaccountbyUsername][URL:] ["+URL+"]");
		   String response =ServiceRequestSender.postRequest(URL, request);
		   logger.debug("[ServiceRequestClient][getaccountbyUsername][RESPONSE:] ["+response+"]");
		   resp=new JSONObject(response);
		
	  } catch (JSONException e) {
	   e.printStackTrace();
	  }
	  return resp;
	 }
	public static JSONObject  fundtranssameacc(JSONObject request)
	 {
	  
	  JSONObject resp=null;
	  try {
	   //request.put("reqtype", "FUNDTRSSAMEACC");
	   request.put("reqtype", "FUND_TRANS");//FUND_TRANS
	   logger.debug("[shortcoderequestclient][fundtranssameacc][REQUEST:] ["+request+"]");
	   logger.debug("[shortcoderequestclient][fundtranssameacc][URL:] ["+URL+"]");
	   String response =ServiceRequestSender.postRequest(URL, request);
	   logger.debug("[shortcoderequestclient][fundtranssameacc][RESPONSE:] ["+response+"]");
	   resp=new JSONObject(response);
	  } catch (JSONException e) {
	   e.printStackTrace();
	  }
	  return resp;
	 }
	
	public static JSONObject  fundtransOtheracc(JSONObject request)
	 {
	  
	  JSONObject resp=null;
	  try {
	   //request.put("reqtype", "FUNDTRSSAMEACC");
	   request.put("reqtype", "FUND_TRNS_OTHR");//FUND_TRANS
	   logger.debug("[shortcoderequestclient][fundtransOtheracc][REQUEST:] ["+request+"]");
	   logger.debug("[shortcoderequestclient][fundtransOtheracc][URL:] ["+URL+"]");
	   String response =ServiceRequestSender.postRequest(URL, request);
	   logger.debug("Response ["+response+"]");
	   logger.debug("[shortcoderequestclient][fundtransOtheracc][RESPONSE:] ["+response+"]");
	   resp=new JSONObject(response);
	  } catch (JSONException e) {
	   e.printStackTrace();
	  }
	  return resp;
	 }
	public static JSONObject  airtimeselfrecharge(JSONObject request)
	 {
	  
	  JSONObject resp=null;
	  try {
	   //request.put("reqtype", "FUNDTRSSAMEACC");
	   
	   logger.debug("[shortcoderequestclient][fundtranssameacc][REQUEST:] ["+request+"]");
	   logger.debug("[shortcoderequestclient][fundtranssameacc][URL:] ["+URL+"]");
	   String response =ServiceRequestSender.postRequest(URL, request);
	   logger.debug("[shortcoderequestclient][fundtranssameacc][RESPONSE:] ["+response+"]");
	   resp=new JSONObject(response);
	  } catch (JSONException e) {
	   e.printStackTrace();
	  }
	  return resp;
	 }
}
