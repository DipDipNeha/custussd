package com.pscs.ussd.shortcode.serviceprocessors;

import java.util.Hashtable;

import org.apache.commons.lang3.StringUtils;
import org.codehaus.jettison.json.JSONObject;
import org.json.JSONArray;

import com.pscs.moneyx.clickatel.processor.ServiceRequestClient;
import com.pscs.moneyx.clickatel.shortcode.ShortCoderequiredUtility;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.GetuserID;
import com.pscs.ussd.util.Utilities;

public class ShortcodegetAccounts extends Utilities implements CoreConstants  {
	static org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(ShortcodegetAccounts.class);
	
	public static Hashtable<String, String> getAccounts(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring) {
		String response = null;
		Hashtable<String, String> toreturn = null;
		org.json.JSONObject respvalues=null;
		org.json.JSONObject custdet=null;
		JSONArray requestaccountarry=null;
		String username=null;
		try {
			
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			
			logger.debug("Input [ShortcodegetAccounts][input]["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "CUST_SERV", input);
			storeData = storeInput(storeData, "CUST_SERV", getExistValue(storeData, "CUST_SERV", requestparams.getBoolean(REQUEST_KEY_NEW_SESSION)));
			toreturn = new Hashtable<>();
		
				StringBuilder sb = new StringBuilder();
				username=GetuserID.getmobileUser(requestparams.getString(REQUEST_KEY_MSISDN));
				if(username!=null)
				   {
					custdet=ServiceRequestClient.getaccountbyUsername(username);
					if(custdet!=null)
					{
						requestaccountarry=ShortCoderequiredUtility.getaccountswithuser(custdet);
						if(requestaccountarry.length()>0)
						{
							for (int i = 0; i < requestaccountarry.length(); i++) {
								sb.append((i+1)+"."+requestaccountarry.get(i)).append(NEXT_LINE);
							}
						}
						logger.debug("inside: "+sb.toString());
					}
					else
					{
						response = "getting error from service!!";

						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response,storeData }, PIPE_DELIMITER);
						
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
				   }
				else
				{
					String resp1 =ServiceRequestClient.getacc(requestparams.getString(REQUEST_KEY_MSISDN));
					org.json.JSONObject received = new org.json.JSONObject(resp1); 
					JSONArray accounts = received.getJSONArray("Accounts");
					
					if(accounts.length()>0)
					{
						for (int i = 0; i < accounts.length(); i++) {
							logger.debug("AccountNo: "+accounts.getString(i));
							respvalues=ServiceRequestClient.getcustInfo(accounts.getString(i));
							sb.append((i+1)+"."+accounts.getString(i)).append(NEXT_LINE);
						}
						logger.debug("inside: "+sb.toString());
					}
				}
				logger.debug("bal"+sb.toString());
				//storeData =storeInput(storeData, "ACCOUNTS_BALANCE", sb.toString());
					response=sb.toString();
					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, storeData }, PIPE_DELIMITER);
				
				toReturn(toreturn, response, END, "END", "-", sessionstring);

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
