package com.pscs.moneyx.clickatel.processor;

import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.clickatel.bean.ResponseBean;
/*
 * {"userdata":" Select Account Type:\n1. Savings \n2. Current\n3. Fixed
Deposit","endofsession":"false","msisdn":"2348134197143�
}
 */
public class Vas2NetResponseGenerator {
	public static String call(ResponseBean responseBean)
	{
		String response ="";
		try {
			JSONObject json = new JSONObject();
			json.put("userdata", responseBean.getUserdata());
			json.put("endofsession", responseBean.getEndofsession());
			json.put("msisdn", responseBean.getMsisdn());
			response= json.toString();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}
}
