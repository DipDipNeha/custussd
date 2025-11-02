package com.pscs.moneyx.clickatel.processor;

import org.json.JSONException;
import org.json.JSONObject;

public class CallService {

	public static void main(String[] args) {
		
	}
	
	public void ldaptest()
	{
		JSONObject request = new JSONObject();
		try {
			request.put("reqtype", "LDAP_AUTH");
			request.put("user", "ceva");
			request.put("pwd", "Union123");
			
			String response =ServiceRequestSender.postRequest("", request);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
