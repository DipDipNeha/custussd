package com.pscs.ussd.shortcode.serviceprocessors;

import java.util.Hashtable;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.Utilities;


	
	public class ShortcodeActiveDeactive extends Utilities implements CoreConstants  {
		static org.apache.log4j.Logger logger = org.apache.log4j.Logger
				.getLogger(ShortcodeActiveDeactive.class);
	
	
	public static Hashtable<String, String> selectTypeofTransaction(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring) {
		String response = null;
		Hashtable<String, String> toreturn = null;
		try {
			logger.debug("Input [selectTypeofTransaction][requestparams]["+requestparams+"]");
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			
			logger.debug("Input [selectTypeofTransaction][selectType]["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "CUST_SERV", input);
			storeData = storeInput(storeData, "CUST_SERV", getExistValue(storeData, "CUST_SERV", requestparams.getBoolean(REQUEST_KEY_NEW_SESSION)));
			toreturn = new Hashtable<>();
			StringBuilder sb  = new StringBuilder();
				
			if(!isMenuCode09(input))
			{

				logger.debug("ShortcodeActiveDeactive|selectTypeofTransaction|input|sessionstring|CUST_SERV--->"+input+"|"+sessionstring);
				
				   response = StringEscapeUtils.unescapeJava(promptsmap.get("CARD_ACTIVE_DEACTIVE"));

					sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response,storeData }, PIPE_DELIMITER); //note we've added account class selected in session string index 6

					toReturn(toreturn, response, CONTINUE, CARD_ACTIVE_DEACTIVE, "SELECT_CARD_TYPE", sessionstring);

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
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} finally {
		}

		return toreturn;
	}
	
}
