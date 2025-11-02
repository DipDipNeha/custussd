package com.pscs.ussd.serviceprocessors;

import java.util.Hashtable;
import java.util.ResourceBundle;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.ServiceRequestClient;
import com.pscs.moneyx.clickatel.processor.SessionManger;
import com.pscs.ussd.util.CommonServiceDao;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.Utilities;

public class PinChange extends Utilities implements CoreConstants {
	org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(PinChange.class);

	public Hashtable<String, String> enterOldPin(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);

			String input = requestparams.getString(REQUEST_KEY_INPUT);

			logger.debug("Input ["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1].endsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "DSA_SER", input);

			toreturn = new Hashtable<>();

			if(!isMenuCode09(input))
			{
				response = StringEscapeUtils.unescapeJava(promptsmap
						.get("DSA_CHNG_PIN_OLD"))+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response, explodedsessionstring[3],
						explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

				toreturn.put(RESPONSE_KEY_MESSAGE, response);
				toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
				toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
				toreturn.put(RESPONSE_KEY_NEXTPAGE, "DSA_PINCHANGE");
				toreturn.put(RESPONSE_KEY_NEXTSERVICE, "ENTER_NEW_PIN");
			}
			else
			{
				System.out.println("Menu Recieved :"+input);
				if("0".equals(input))
				{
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
	public Hashtable<String, String> enterNewPin(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);

			String input = requestparams.getString(REQUEST_KEY_INPUT);

			/*logger.debug("Input ["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1], "OLD_PIN", input);*/
			String storeData = explodedsessionstring[explodedsessionstring.length-1];
			storeData = updateStoreData(storeData, "OLD_PIN", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "OLD_PIN");
			logger.debug("After Continue Logic Input ["+input+"]");

			toreturn = new Hashtable<>();
			if(!isMenuCode09(input))
			{
				String pwd = SessionManger.IsValidCustomerPin(explodedsessionstring[0]);
				
				if(CommonServiceDao.genaratePassword(input).equals(pwd))
				{
					storeData =storeInput(storeData, "INV_INPUT", "0");
					response = StringEscapeUtils.unescapeJava(promptsmap
							.get("DSA_CHNG_PIN_NEW"))+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					toreturn.put(RESPONSE_KEY_MESSAGE, response);
					toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
					toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
					toreturn.put(RESPONSE_KEY_NEXTPAGE, "DSA_PINCHANGE");
					toreturn.put(RESPONSE_KEY_NEXTSERVICE, "CONFIRM_NEW_PIN");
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
								.get("INVALID_PIN"))+NEXT_LINE+promptsmap
								.get("DSA_CHNG_PIN_OLD")+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData },PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, "CUSTOMER_PIN_CHANGE", "ENTER_NEW_PIN", sessionstring);
					}
				}
				
			}
			else
			{
				if("0".equals(input))
			{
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

			String input = requestparams.getString(REQUEST_KEY_INPUT);

			/*logger.debug("Input ["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1], "NEW_PIN", input);*/
			String storeData = explodedsessionstring[explodedsessionstring.length-1];
			storeData = updateStoreData(storeData, "NEW_PIN", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "NEW_PIN");

			toreturn = new Hashtable<>();
			if(!isMenuCode09(input))
			{
				if(!getJsonData(storeData, "OLD_PIN").equals(input))
				{
				storeData =storeInput(storeData, "INV_INPUT", "0");
				response = StringEscapeUtils.unescapeJava(promptsmap
						.get("DSA_CHNG_PIN_CONF"))+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response, explodedsessionstring[3],
						explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

				toreturn.put(RESPONSE_KEY_MESSAGE, response);
				toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
				toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
				toreturn.put(RESPONSE_KEY_NEXTPAGE, "DSA_PINCHANGE");
				toreturn.put(RESPONSE_KEY_NEXTSERVICE, "PIN_FINAL");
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
								.get("DSA_CHNG_PIN_NEW")+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData },PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, "DSA_PINCHANGE", "CONFIRM_NEW_PIN", sessionstring);
					}
				}
				
				
			}
			else
			{
				if("0".equals(input))
				{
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
	public Hashtable<String, String> pinFinal(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);

			String input = requestparams.getString(REQUEST_KEY_INPUT);

			/*logger.debug("Input ["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1], "CONF_PIN", input);*/
			String storeData = explodedsessionstring[explodedsessionstring.length-1];
			storeData = updateStoreData(storeData, "CONF_PIN", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "CONF_PIN");

			toreturn = new Hashtable<>();
			String message=null;
			if(!isMenuCode09(input))
			{
				logger.debug("storeData ["+storeData+"]");
				logger.debug("New Pin ["+getJsonData(storeData, "NEW_PIN")+"]");

				if(!getJsonData(storeData, "NEW_PIN").equals(input))
				{
					
					/*response = StringEscapeUtils.unescapeJava(promptsmap.get("DSA_CHNG_WRONG_PIN")+"\n"+promptsmap.get("DSA_CHNG_PIN_NEW"))+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					toreturn.put(RESPONSE_KEY_MESSAGE, response);
					toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
					toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
					toreturn.put(RESPONSE_KEY_NEXTPAGE, "DSA_PINCHANGE");
					toreturn.put(RESPONSE_KEY_NEXTSERVICE, "CONFIRM_NEW_PIN");*/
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
								.get("DSA_CHNG_PIN_CONF")+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData },PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, "DSA_PINCHANGE", "PIN_FINAL", sessionstring);
					}
				}
				else
				{
					/*String otp=getotp();
					storeData =storeInput(storeData, "OTP", otp);
					 message="Your Transaction otp is [" + otp + "] .Have a Nice Day. Union Bank Team";
					//ServiceRequestClient.sms(explodedsessionstring[0], message);
					ServiceRequestClient.sms(requestparams.getString(REQUEST_KEY_MSISDN),message);
					response = StringEscapeUtils.unescapeJava(promptsmap
							.get("ENTER_OTP"))+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					toreturn.put(RESPONSE_KEY_MESSAGE, response);
					toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
					toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
					toreturn.put(RESPONSE_KEY_NEXTPAGE, "DSA_PINCHANGE");
					toreturn.put(RESPONSE_KEY_NEXTSERVICE, "ENTER_OTP");*/
					
					String pin=getJsonData(storeData, "NEW_PIN");
					System.out.println("pin::"+pin);
					boolean bool =SessionManger.updatePin(explodedsessionstring[0], pin);
					
					System.out.println("is pin Update ["+bool+"]");
							
					response = StringEscapeUtils.unescapeJava(promptsmap
							.get("DSA_CHNG_PIN_CHNG_SUCCESS"));
					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}
			}
			else
			{
				if("0".equals(input))
				{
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
	
	public Hashtable<String, String> enterOtp(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);

			String input = requestparams.getString(REQUEST_KEY_INPUT);

			/*logger.debug("Input ["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1], "CONF_OTP", input);*/
			String storeData = explodedsessionstring[explodedsessionstring.length-1];
			storeData = updateStoreData(storeData, "CONF_OTP", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "CONF_OTP");

			toreturn = new Hashtable<>();

			if(!isMenuCode09(input))
			{
				logger.debug("storeData ["+storeData+"]");
				

				if(!getJsonData(storeData, "OTP").equals(input))
				{
					response = "INVALID_OTP"+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("ENTER_OTP")+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT")));
					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					toreturn.put(RESPONSE_KEY_MESSAGE, response);
					toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
					toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
					toreturn.put(RESPONSE_KEY_NEXTPAGE, "DSA_PINCHANGE");
					toreturn.put(RESPONSE_KEY_NEXTSERVICE, "ENTER_OTP");
				}
				else
				{
					String pin=getJsonData(storeData, "NEW_PIN");
					System.out.println("pin::"+pin);
					boolean bool =SessionManger.updatePin(explodedsessionstring[0], pin);
					
					System.out.println("is pin Update ["+bool+"]");
							
					response = StringEscapeUtils.unescapeJava(promptsmap
							.get("DSA_CHNG_PIN_CHNG_SUCCESS"));
					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}
			}
			else
			{
				if("0".equals(input))
				{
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
