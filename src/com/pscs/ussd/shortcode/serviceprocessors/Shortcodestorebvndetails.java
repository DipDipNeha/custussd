package com.pscs.ussd.shortcode.serviceprocessors;

import java.util.Hashtable;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.CustomerSessionflow;
import com.pscs.moneyx.clickatel.processor.ServiceRequestClient;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.InitialProduct;
import com.pscs.ussd.util.StorebvnDetails;
import com.pscs.ussd.util.Utilities;

public class Shortcodestorebvndetails extends Utilities implements CoreConstants  {
	static org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(Shortcodestorebvndetails.class);
	
	public static Hashtable<String, String> storeBvnDetails(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring) {
		String response = null;
		Hashtable<String, String> toreturn = null;
		try {
			logger.debug("sessionstring:::::::::::::"+sessionstring);
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			
			logger.debug("Input [Shortcodereypayment][varifyrefnum]["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "CUST_SERV", input);
			storeData = storeInput(storeData, "CUST_SERV", getExistValue(storeData, "CUST_SERV", requestparams.getBoolean(REQUEST_KEY_NEW_SESSION)));
			toreturn = new Hashtable<>();
			org.json.JSONObject jrequest=null;
			
			logger.debug("requestparams: bvn:"+requestparams.getString("bvn"));//amount
			
				storeData =storeInput(storeData, "BVN", requestparams.getString("bvn"));
			   
				   /*org.json.JSONObject bvnInfo = new org.json.JSONObject();
					bvnInfo.put("bvn", requestparams.getString("bvn"));
					org.json.JSONObject bvnData = ServiceRequestClient.bvnInfo(bvnInfo);*/
					org.json.JSONObject request=new org.json.JSONObject();
					logger.debug("requestparams: bvn:"+requestparams.getString("bvn"));//amount
					
					storeData =storeInput(storeData, "BVN", requestparams.getString("bvn"));
				   
					   /*org.json.JSONObject bvnInfo = new org.json.JSONObject();
						bvnInfo.put("bvn", requestparams.getString("bvn"));
						org.json.JSONObject bvnData = ServiceRequestClient.bvnInfo(bvnInfo);*/
					//	org.json.JSONObject request=new org.json.JSONObject();

						   request.put("mobile", requestparams.getString(REQUEST_KEY_MSISDN));
						   request.put("bvn", requestparams.getString("bvn"));
						   
						if(StorebvnDetails.IsMobileExist(requestparams.getString(REQUEST_KEY_MSISDN)))
						{
							   
							response = "your request is Already Received.Thank you";
							
							sessionstring = StringUtils.join(new String[] {
									explodedsessionstring[0], explodedsessionstring[1],
									response,storeData }, PIPE_DELIMITER);
							
							toReturn(toreturn, response, END, "END", "-", sessionstring);
						}
						   
					   else
					   {
						   
							
							if(StorebvnDetails.insertbvndetails(request))
							{
								response = "Thanks for Using UnionBank.";
								sessionstring = StringUtils.join(new String[] { 
										explodedsessionstring[0], explodedsessionstring[1],
										response, storeData }, PIPE_DELIMITER);
								
								toReturn(toreturn, response, END, "END", "-", sessionstring);
							}
							else
							{
								response = "your request is faild.Thanks for Using UnionBank..";
								sessionstring = StringUtils.join(new String[] {
										explodedsessionstring[0], explodedsessionstring[1],
										response, storeData }, PIPE_DELIMITER);
								
								toReturn(toreturn, response, END, "END", "-", sessionstring);
							}
					 }
			 	
			


		} catch (Exception e) {
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE,
					ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} finally {
		}

		return toreturn;
	}

}
