package com.pscs.ussd.util;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Cardsfilter {

	
	public static JSONArray  getDeactiveDebitcards(JSONArray request)
	{
		String strvalue="";

		JSONArray resultjson=null;
		//JSONObject jsondata=null;
		JSONArray js2arry=null;
		try {

			 js2arry=new JSONArray();
			for (int i = 0; i < request.length(); i++) {
				org.json.JSONObject respjson=request.getJSONObject(i);
				// js2arry=new JSONArray();
				JSONObject jsondata=new JSONObject();
				if("D".equals(respjson.getString("status")))
				{
					jsondata.put("pan", respjson.getString("pan"));
					jsondata.put("cardProgram", respjson.getString("cardProgram"));
					js2arry.put(jsondata);
				}



			}


			System.out.println(js2arry);


		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return js2arry;
	}

	public static JSONArray  getactiveDebitcards(JSONArray request)
	{
		String strvalue="";

		JSONArray resultjson=null;
		//JSONObject jsondata=null;
		JSONArray js2arry=null;
		try {

			 js2arry=new JSONArray();
			for (int i = 0; i < request.length(); i++) {
				org.json.JSONObject respjson=request.getJSONObject(i);
				// js2arry=new JSONArray();
				JSONObject jsondata=new JSONObject();
				if("A".equals(respjson.getString("status")))
				{
					jsondata.put("pan", respjson.getString("pan"));
					jsondata.put("cardProgram", respjson.getString("cardProgram"));
					js2arry.put(jsondata);
				}



			}


			System.out.println(js2arry);


		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return js2arry;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
