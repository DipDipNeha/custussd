package com.pscs.ussd.util;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class customeraccounts {

	public static JSONArray getaccounts(JSONObject resp)
	{
		
		 JSONArray json;
		 JSONArray responce=null;
		try {
			json = resp.getJSONArray("balInfo");
			JSONObject getreal=new JSONObject();
			  JSONArray test=new JSONArray();
			  JSONObject test2=new JSONObject();
			  String actype="";
			  responce=new JSONArray();
			   for(int i=0;i<json.length();i++)
			   {
				   getreal=json.getJSONObject(i);
				   test=getreal.getJSONArray("custAcctInfo");
				   for(int j=0;j<test.length();j++)
				   {
					   test2=test.getJSONObject(j);
					   if(test2.getString("accountproduct").contains("CURRENT"))
					   {
						   actype="CA";
					   }
					   else if(test2.getString("accountproduct").contains("SAVINGS"))
					   {
						   actype="SA";
					   }
					   else if(test2.getString("accountproduct").contains("UNION"))
					   {
						   actype="SA";
					   }
					  
					   responce.put(test2.getString("accountNo")+"-"+actype);
					   //System.out.println(test2.getString("accountNo")+"-"+actype);
				   }
			   }
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		   
		return responce;
		
	}

	public static JSONArray getaccountsOnlyNGN(JSONObject resp)
	{
		
		 JSONArray json;
		 JSONArray responce=null;
		try {
			json = resp.getJSONArray("balInfo");
			JSONObject getreal=new JSONObject();
			  JSONArray test=new JSONArray();
			  JSONObject test2=new JSONObject();
			  String actype="";
			  responce=new JSONArray();
			   for(int i=0;i<json.length();i++)
			   {
				   getreal=json.getJSONObject(i);
				   test=getreal.getJSONArray("custAcctInfo");
				   for(int j=0;j<test.length();j++)
				   {
					   test2=test.getJSONObject(j);
					   if(test2.getString("accountproduct").contains("CURRENT"))
					   {
						   actype="CA";
					   }
					   else if(test2.getString("accountproduct").contains("SAVINGS"))
					   {
						   actype="SA";
					   }
					   else if(test2.getString("accountproduct").contains("UNION"))
					   {
						   actype="SA";
					   }
					  if("NGN".equals(test2.getString("accountcurrency"))) {
					   responce.put(test2.getString("accountNo")+"-"+actype);
					  }
					   //System.out.println(test2.getString("accountNo")+"-"+actype);
				   }
			   }
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		   
		return responce;
		
	}
}
