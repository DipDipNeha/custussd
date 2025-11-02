package com.pscs.ussd.serviceprocessors;

import java.util.Hashtable;
import java.util.ResourceBundle;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.SessionManger;
import com.pscs.ussd.util.CommonServiceDao;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.Utilities;

public class DSARegisteration  extends Utilities implements CoreConstants {
	org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(DSARegisteration.class);

	public Hashtable<String, String> enterPin(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			logger.debug("Input ["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "REG_TYPE", input);
			if(!isMenuCode09(input))
			{
				storeData =storeInput(storeData, "INV_INPUT", "0");
				response = StringEscapeUtils.unescapeJava(promptsmap
						.get("DSA_CDP_DSA_REG_PIN"))+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response, explodedsessionstring[3],
						explodedsessionstring[4], explodedsessionstring[5], storeData },PIPE_DELIMITER);
				toReturn(toreturn, response, CONTINUE, DSAREG, "CONFIRM_NEW_PIN", sessionstring);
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
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} finally {
		}
		return toreturn;
	}

	public Hashtable<String, String> confirmPin(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			logger.debug("Input ["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1], "REG_PIN", input);
			if(!isMenuCode09(input))
			{
				if(isValidDSAPin(input))
				{
					storeData =storeInput(storeData, "INV_INPUT", "0");
					response = StringEscapeUtils.unescapeJava(promptsmap
							.get("DSA_CDP_DSA_REG_CONF_PIN"))+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData },PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
					toReturn(toreturn, response, CONTINUE, DSAREG, "PIN_FINAL", sessionstring);
				}
				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count=count+1;
					logger.debug("Invalid Count ["+count+"]");
					if(count>=3)
					{
						storeData =storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap
								.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData =storeInput(explodedsessionstring[explodedsessionstring.length-1], "INV_INPUT", String.valueOf(count));
						response = StringEscapeUtils.unescapeJava(promptsmap
								.get("INVALID_INPUT"))+NEXT_LINE+promptsmap
								.get("DSA_CDP_DSA_REG_PIN")+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData },PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, DSAREG, "CONFIRM_NEW_PIN", sessionstring);
					}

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
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} finally {
		}

		return toreturn;
	}

/*	public Hashtable<String, String> enterrmCode(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;
		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			logger.debug("Input ["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1], "CONF_PIN", input);
			if(!isMenuCode09(input))
			{
				if(getJsonData(storeData, "REG_PIN").equals(input))
				{
					storeData =storeInput(storeData, "INV_INPUT", "0");
					response = StringEscapeUtils.unescapeJava(promptsmap
							.get("DSA_CDP_DSA_REG_RMCODE"))+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData },PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong

					toReturn(toreturn, response, CONTINUE, DSAREG, "CONF_RMCODE", sessionstring);
				}
				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count=count+1;
					logger.debug("Invalid Count ["+count+"]");
					if(count>=3)
					{
						storeData =storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap
								.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData =storeInput(storeData, "INV_INPUT", String.valueOf(count));
						response = StringEscapeUtils.unescapeJava(promptsmap
								.get("INVALID_INPUT"))+NEXT_LINE+promptsmap
								.get("DSA_CDP_DSA_REG_CONF_PIN")+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData },PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, DSAREG, "PIN_FINAL", sessionstring);
					}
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
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} finally {
		}
		return toreturn;
	}

	public Hashtable<String, String> confirmrmCode(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;
		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			logger.debug("Input ["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1], "RM_CODE", input);
			if(!isMenuCode09(input))
			{
				if(isValidRMCode(input))// check RM COde and Get Details from the backend and show in Confirmation..//TODO:
				{
					storeData =storeInput(storeData, "INV_INPUT", "0");
					response = StringEscapeUtils.unescapeJava(promptsmap
							.get("DSA_CDP_DSA_REG_CONF_RMCODE"))+NEXT_LINE+ input+ NEXT_LINE+ NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData },PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong

					toReturn(toreturn, response, CONTINUE, DSAREG, "PIN_FINAL", sessionstring);
				}
				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count=count+1;
					logger.debug("Invalid Count ["+count+"]");
					if(count>=3)
					{
						storeData =storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap
								.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData =storeInput(explodedsessionstring[explodedsessionstring.length-1], "INV_INPUT", String.valueOf(count));
						response = StringEscapeUtils.unescapeJava(promptsmap
								.get("INVALID_INPUT"))+NEXT_LINE+promptsmap
								.get("DSA_CDP_DSA_REG_RMCODE")+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData },PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, DSAREG, "CONF_RMCODE", sessionstring);
					}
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
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} finally {
		}

		return toreturn;
	}*/
	public Hashtable<String, String> registrationFinal(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;
		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			logger.debug("Input ["+input+"]");
			String rmName="-";
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1], "CONF_PIN", input);
			if(!isMenuCode09(input))
			{
				String mobileNo = requestparams.getString(REQUEST_KEY_MSISDN);
				String pwd = CommonServiceDao.genaratePassword(getJsonData(storeData, "REG_PIN"));
				String rmCode = "";
				if(SessionManger.updateDSAPINnStatus(mobileNo, "A", pwd, rmCode,rmName))
				{
					storeData =storeInput(storeData, "INV_INPUT", "0");
					response = StringEscapeUtils.unescapeJava(promptsmap
							.get("DSA_CDP_DSA_REG_FINAL"));

					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData },PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong

					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}
				else
				{
					response = StringEscapeUtils.unescapeJava("Sorry Desired Pin Not Updated Succesfully.");
					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData },PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong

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
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} finally {
		}
		return toreturn;
	}
}
