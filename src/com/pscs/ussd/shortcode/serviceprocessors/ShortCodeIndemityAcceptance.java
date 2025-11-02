package com.pscs.ussd.shortcode.serviceprocessors;

import java.util.Hashtable;
import java.util.ResourceBundle;

import org.apache.commons.lang3.StringUtils;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.IndeminityrequestAccept;
import com.pscs.ussd.util.Utilities;

public class ShortCodeIndemityAcceptance extends Utilities implements CoreConstants  {
	org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(ShortCodeIndemityAcceptance.class);
	
	
	public Hashtable<String, String> toacceptsofindemity(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			
			String storeData = explodedsessionstring[explodedsessionstring.length-1];
			storeData = updateStoreData(storeData, "INDEMITY_REQ", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "INDEMITY_REQ");
			logger.debug("After Continue Logic Input ["+input+"]");
			toreturn = new Hashtable<>();
			if(!isMenuCode09(input))
			{
				
				if("1".equals(input))
				{
				if(IndeminityrequestAccept.customeraccept(requestparams.getString(REQUEST_KEY_MSISDN)))
				{
					
					 response="Customer Successfully Accepted Indemity.Thanku ";
					 sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response,storeData }, PIPE_DELIMITER);
						
					 toReturn(toreturn, response, END, "END", "-", sessionstring);
				}else
				{
					
				storeData =storeInput(storeData, "INV_INPUT", "0");
				response = "Indemity acceptance failed.Please try again";

				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response,storeData }, PIPE_DELIMITER);
				
				 toReturn(toreturn, response, END, "END", "-", sessionstring);
				}
				}
				else
				{
					response = "Thanks for Rejecting Indemity.Thanku";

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
			if(response!=null)
			{
				response=null;
			}
		}

		return toreturn;
	}

	

}
