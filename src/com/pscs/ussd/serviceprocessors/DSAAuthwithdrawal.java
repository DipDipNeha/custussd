package com.pscs.ussd.serviceprocessors;

import java.util.Hashtable;
import java.util.ResourceBundle;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.Utilities;

public class DSAAuthwithdrawal extends Utilities implements CoreConstants {

	org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(DSAAuthwithdrawal.class);
	
	public Hashtable<String, String> Authwithdrawal(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			logger.debug("Input ["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "DSA_SERV", input);
			System.out.println(getJsonData(storeData, "DSA_SERV"));
			toreturn = new Hashtable<>();
			if(!isMenuCode09(input))
			{
				storeData =storeInput(storeData, "INV_INPUT", "0");
				response = StringEscapeUtils.unescapeJava(promptsmap
						.get("DSA_CDP_ACC_NUMBER"))+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response, explodedsessionstring[3],
						explodedsessionstring[4], explodedsessionstring[5],storeData }, PIPE_DELIMITER);
				
				toReturn(toreturn, response, CONTINUE, DSA_CDP, "ENTER_AMOUNT", sessionstring);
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
			sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response,
							explodedsessionstring[3], explodedsessionstring[4],
							explodedsessionstring[5] }, storeData);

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
		}

		return toreturn;
	}

}
