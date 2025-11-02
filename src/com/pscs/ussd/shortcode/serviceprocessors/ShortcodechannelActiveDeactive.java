package com.pscs.ussd.shortcode.serviceprocessors;

import java.util.Hashtable;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;
import org.codehaus.jettison.json.JSONObject;
import org.json.JSONArray;

import com.pscs.moneyx.clickatel.processor.CustomerSessionflow;
import com.pscs.moneyx.clickatel.processor.ServiceRequestClient;
import com.pscs.moneyx.clickatel.processor.SessionManger;
import com.pscs.ussd.util.CommonServiceDao;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.GetuserID;
import com.pscs.ussd.util.Mtnfeefeeinsert;
import com.pscs.ussd.util.Utilities;
import com.pscs.ussd.util.customeraccounts;

public class ShortcodechannelActiveDeactive extends Utilities implements CoreConstants  {
	static org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(ShortcodechannelActiveDeactive.class);
	
	public static Hashtable<String, String> validatestatus(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring) {
		String response = null;
		Hashtable<String, String> toreturn = null;
		String username=null;
		String resp=null;
		org.json.JSONObject custdet=null;
		JSONArray requestaccountarry=null;
		
		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			
			logger.debug("Input [ShortcodeLoanEligibility][getaccounts]["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null,"CUST_SERV", input);
			storeData = storeInput(storeData, "CUST_SERV", getExistValue(storeData, "CUST_SERV", requestparams.getBoolean(REQUEST_KEY_NEW_SESSION)));
			toreturn = new Hashtable<>();
			if(!isMenuCode09(input))
			{
				String custstatus=SessionManger.getCustomerchannelstatus(requestparams.getString(REQUEST_KEY_MSISDN));
				StringBuilder sb  = new StringBuilder();
				if("L".equals(custstatus))
				{
					
					logger.debug("CHECK CHANNEL STATUS L TO CHANGE A");
					sb.append("Enter Pin for Active Your USSD Channel");
					storeData =storeInput(storeData, "USSD_STATUS", custstatus);
					response = StringEscapeUtils.unescapeJava(sb.toString())+NEXT_LINE+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response,storeData }, PIPE_DELIMITER);
					
					toReturn(toreturn, response, CONTINUE, SHORT_CODE_CHANNEL_ACTIVE_DEACTIVE, "ENTER_PIN", sessionstring);
					
				}
				else if("A".equals(custstatus))
				{
					
					logger.debug("CHECK CHANNEL STATUS A TO CHANGE L");
					sb.append("Enter pin to deactivate your ussd channel");
					storeData =storeInput(storeData, "USSD_STATUS", custstatus);
					response = StringEscapeUtils.unescapeJava(sb.toString())+NEXT_LINE+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response,storeData }, PIPE_DELIMITER);
					
					toReturn(toreturn, response, CONTINUE, SHORT_CODE_CHANNEL_ACTIVE_DEACTIVE, "ENTER_PIN", sessionstring);
				}
				
				 else
				 {
					 	response = "Invalid Customer";

						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response,storeData }, PIPE_DELIMITER);
						
						toReturn(toreturn, response, END, "END", "-", sessionstring);
				 }
			}
				
			
	else
	{
		if("0".equals(input))
		{
			storeData =storeInput(storeData, "INV_INPUT", "0");
			toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
		}
		else
		{
			response = promptsmap.get("LOGOUT_MESSAGE");
			sessionstring = StringUtils.join(new String[] {
					explodedsessionstring[0], explodedsessionstring[1],
					response,storeData }, PIPE_DELIMITER);

			toReturn(toreturn, response, END, "END", "-", sessionstring);
		}

	}
			

		} catch (Exception e) {
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE,
					ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} finally {
			
			 resp=null;
			 custdet=null;
			 requestaccountarry=null;
		}

		return toreturn;
	}
	
	
	public static Hashtable<String, String> enterPin(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring) {
		String response = null;
		Hashtable<String, String> toreturn = null;
		String username=null;
		String resp=null;
		org.json.JSONObject custdet=null;
		JSONArray requestaccountarry=null;
		
		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String input = CommonServiceDao.genaratePassword(requestparams.getString(REQUEST_KEY_INPUT));
			
		
			String storeData = explodedsessionstring[explodedsessionstring.length-1];
			storeData = updateStoreData(storeData, "PIN", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "PIN");
			logger.debug("After Continue Logic Input ["+input+"]");
			toreturn = new Hashtable<>();
			int count=0;
			String mobileNo=requestparams.getString(REQUEST_KEY_MSISDN);
			if(!isMenuCode09(input))
			{
				//String pwd=CommonServiceDao.genaratePassword(input);
				if((isGoodString(input)) && (input.equals(SessionManger.IsValidCustomerPin(mobileNo))))
				{
					storeData =storeInput(storeData, "INV_INPUT", "0");
					count=SessionManger.updatechanellstatus(mobileNo);
					if(count>0)
					{
						response = "You have successfully deactivated your USSD Channel";
						response=checkLengthall(response, requestparams.getString(REQUEST_KEY_MSISDN));
						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response,storeData }, PIPE_DELIMITER);
						
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					
					}
					else
					{
						response = "Your Request is Failed";
						response=checkLengthall(response, requestparams.getString(REQUEST_KEY_MSISDN));
						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response,storeData }, PIPE_DELIMITER);
						
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
						
				}
				else
				{
					
						response = "Your Enter Wrong Pin.Please Correct Pin and try again!";
						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response,storeData }, PIPE_DELIMITER);
						
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					
				}
			}
				
			
	else
	{
		if("0".equals(input))
		{
			storeData =storeInput(storeData, "INV_INPUT", "0");
			toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
		}
		else
		{
			response = promptsmap.get("LOGOUT_MESSAGE");
			sessionstring = StringUtils.join(new String[] {
					explodedsessionstring[0], explodedsessionstring[1],
					response,storeData }, PIPE_DELIMITER);

			toReturn(toreturn, response, END, "END", "-", sessionstring);
		}

	}
			

		} catch (Exception e) {
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE,
					ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} finally {
			
			 resp=null;
			 custdet=null;
			 requestaccountarry=null;
		}

		return toreturn;
	}
	

}
