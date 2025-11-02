package com.pscs.ussd.shortcode.serviceprocessors;

import java.util.Hashtable;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;
import org.codehaus.jettison.json.JSONObject;
import org.json.JSONArray;

import com.pscs.moneyx.clickatel.processor.CustomerSessionflow;
import com.pscs.moneyx.clickatel.processor.ServiceRequestClient;
import com.pscs.moneyx.clickatel.processor.SessionManger;
import com.pscs.ussd.util.CampaignNoteDao;
import com.pscs.ussd.util.CommonServiceDao;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.Mtnfeefeeinsert;
import com.pscs.ussd.util.Utilities;

public class ShortcodeDesirePin extends Utilities implements CoreConstants  {
	static org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(ShortcodeDesirePin.class);
	public static Hashtable<String, String> EnterDesirepin(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring) {
		String response = null;
		Hashtable<String, String> toreturn = null;
		try {
			logger.debug("Input [ShortcodeDesirePin][requestparams]["+requestparams+"]");
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			
			logger.debug("Input [ShortcodeDesirePin][selectType]["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "CUST_SERV", input);
			storeData = storeInput(storeData, "CUST_SERV", getExistValue(storeData, "CUST_SERV", requestparams.getBoolean(REQUEST_KEY_NEW_SESSION)));
			toreturn = new Hashtable<>();
			StringBuilder sb  = new StringBuilder();
			
			String custstatus=SessionManger.getCustomerStatus(requestparams.getString(REQUEST_KEY_MSISDN));
			if("N".equals(custstatus))
			{
				
				CustomerSessionflow.updateCustomerflow(requestparams, "STCODE-DESIREPIN-ACC");
				logger.debug("CHECK STATUS A DN U FOR GOING TO ACOUNT NO PIN THROUGH SHORTCODE");
				sb.append("Enter Account No");
				response = StringEscapeUtils.unescapeJava(sb.toString())+NEXT_LINE+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response,storeData }, PIPE_DELIMITER);
				
				toReturn(toreturn, response, CONTINUE, SHORT_CODE_CREATE_PIN, "VALIDATE_ACC_NO", sessionstring);
				
			}
			else if("A".equals(custstatus) || "U".equals(custstatus))
			{
				
				CustomerSessionflow.updateCustomerflow(requestparams, "STCODE-DESIREPIN");
				logger.debug("CHECK STATUS N FOR GOING TO DESIRE PIN THROUGH SHORTCODE");
				sb.append("Enter Old Pin ");
				response = StringEscapeUtils.unescapeJava(sb.toString())+NEXT_LINE+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response,storeData }, PIPE_DELIMITER);
				
				toReturn(toreturn, response, CONTINUE, SHORT_CODE_CREATE_PIN, "ENTER_OLD_PIN", sessionstring);
			}
			
			 else
			 {
				 	response = "Invalid Customer";

					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response,storeData }, PIPE_DELIMITER);
					
					toReturn(toreturn, response, END, "END", "-", sessionstring);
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
	
	public Hashtable<String, String> ValidateAccountNo(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring) {
		String response = null;
		Hashtable<String, String> toreturn = null;
		String validUser="";
		try {
			logger.debug("sessionstring:"+sessionstring);
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String mobileNo=requestparams.getString(REQUEST_KEY_MSISDN);
			String storeData = explodedsessionstring[explodedsessionstring.length-1];
			logger.debug("storeData2-"+storeData);
			storeData =storeInput(storeData, "ACC_NO", input);
			input = getJsonData(storeData, "ACC_NO");
			logger.debug("After Continue Logic Input ["+input+"]");
			logger.debug("Input [CustomerBalance][enterPin:]["+input+"]");
			toreturn = new Hashtable<>();
				
				StringBuilder sb  = new StringBuilder();
				if(isNumeric(input))
				{
					CustomerSessionflow.updateCustomerflow(requestparams, "ACC-VERIFY");
					logger.debug("GET ACCOUNT NO FROM SHORTCODE");
					String resp =ServiceRequestClient.getacc(requestparams.getString(REQUEST_KEY_MSISDN));
					org.json.JSONObject received = new org.json.JSONObject(resp); 
					JSONArray accounts = received.getJSONArray("Accounts");
					logger.debug("accounts: "+accounts);
					logger.debug("GET ACCOUNTS:"+accounts.length());
					if(accounts.length()>0)
					{
						for (int i = 0; i < accounts.length(); i++) {
							//sb.append((i+1)+"."+accounts.get(i)).append(NEXT_LINE);
							if(input.equals(accounts.get(i)))
							{
								validUser="SUCCESS";
								break;
							}
					}
					if("SUCCESS".equals(validUser))
					{
						logger.debug("GET ACCOUNT NO FROM SHORTCODE IS SUCCESS VALID ACCOUNT NO");
						sb.append("Enter Desired Pin ");
						response = StringEscapeUtils.unescapeJava(sb.toString())+NEXT_LINE+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response,storeData }, PIPE_DELIMITER);
						
						toReturn(toreturn, response, CONTINUE, SHORT_CODE_CREATE_PIN, "ENTER_REGISTER_PIN", sessionstring);
					}
					else
					{
						storeData =storeInput(storeData, "INV_INPUT", "0");
						response = "Something went wrong, please try again later";
						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response, storeData },PIPE_DELIMITER);
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					}
					else
					{
						storeData =storeInput(storeData, "INV_INPUT", "0");
						response = "Account number provided is not tied to this mobile number. Please visit any UBN branch/call 012716816";
						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response, storeData },PIPE_DELIMITER);
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					
				}
				else
				{
					sb.append("Enter Account No ");
					response = "Invalid Input.Please try again";
					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response,storeData }, PIPE_DELIMITER);
					
					toReturn(toreturn, response, END, "END", "-", sessionstring);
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
	
	public Hashtable<String, String> EnterRegisterdPin(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			logger.debug("sessionstring:"+sessionstring);
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String input = CommonServiceDao.genaratePassword(requestparams.getString(REQUEST_KEY_INPUT));
			String mobileNo=requestparams.getString(REQUEST_KEY_MSISDN);
			String storeData = explodedsessionstring[explodedsessionstring.length-1];
			logger.debug("storeData2-"+storeData);
			storeData =storeInput(storeData, "REG_PIN", input);
			input = getJsonData(storeData, "REG_PIN");
			logger.debug("After Continue Logic Input ["+input+"]");
			toreturn = new Hashtable<>();
				
			if(isGoodString(input))
			{
				   StringBuilder sb  = new StringBuilder();
					sb.append("Enter Confirm Pin ");
					response = StringEscapeUtils.unescapeJava(sb.toString())+NEXT_LINE+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response,storeData }, PIPE_DELIMITER);
					
					toReturn(toreturn, response, CONTINUE, SHORT_CODE_CREATE_PIN, "CONFIRM_PIN", sessionstring);
			}
			else
			{
				response = "invalid details";

				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response,storeData }, PIPE_DELIMITER);
				
				toReturn(toreturn, response, END, "END", "-", sessionstring);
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
	
	public Hashtable<String, String> DesiredPinSucess(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			logger.debug("sessionstring:"+sessionstring);
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String input = CommonServiceDao.genaratePassword(requestparams.getString(REQUEST_KEY_INPUT));
			String mobileNo=requestparams.getString(REQUEST_KEY_MSISDN);
			String storeData = explodedsessionstring[explodedsessionstring.length-1];
			logger.debug("storeData2-"+storeData);
			storeData =storeInput(storeData, "CONFIRM_PIN", input);
			input = getJsonData(storeData, "CONFIRM_PIN");
			logger.debug("After Continue Logic Input ["+input+"]");
			logger.debug("Input [CustomerBalance][enterPin:]["+input+"]");
			org.json.JSONObject request1=new org.json.JSONObject();
			toreturn = new Hashtable<>();
				
			CustomerSessionflow.updateCustomerflow(requestparams, "SUCCESS");
			if(getJsonData(storeData, "REG_PIN").equals(input))
			{
			
			//String pwd = CommonServiceDao.genaratePassword(getJsonData(storeData, "REG_PIN"));
			if(SessionManger.updateCUSTDesiredPIN(mobileNo, getJsonData(storeData, "REG_PIN")))
			{
				
					response = "your Pin is Successfully Updated!"+NEXT_LINE+CampaignNoteDao.getcampNote(requestparams.getString(REQUEST_KEY_MSISDN));

					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response,storeData }, PIPE_DELIMITER);
					
					toReturn(toreturn, response, END, "END", "-", sessionstring);
					
					request1.put("servicecode", "PIN_CHANGE");
					request1.put("channel", "USSD");
					request1.put("otype", requestparams.getString(REQUEST_KEY_MNOID));
					request1.put("fromAcccountNumber", SessionManger.getacc(requestparams.getString(REQUEST_KEY_MSISDN)));
					request1.put("amount", "0");
					request1.put("branchCode", SessionManger.getprimaryAcBranchcode(requestparams.getString(REQUEST_KEY_MSISDN)));
					request1.put("username", requestparams.getString(REQUEST_KEY_MSISDN));
					request1.put("channel", "USSD");
					request1.put("payref", Utilities.getfundtransferPayRef());
					request1.put("description", "charging fee for pin change");//FORCE_DEBIT
					request1.put("flowid", requestparams.getString(REQUEST_KEY_SESSIONID));
					//boolean status=	CommonServiceManger.forceDebit(request1);
					if("OPID4".equals(requestparams.getString(REQUEST_KEY_MNOID)))
					{
					boolean status=	Mtnfeefeeinsert.insertmtnfeedetatils(request1);
					logger.debug(requestparams.getString(REQUEST_KEY_MSISDN)+"|"+requestparams.getString(REQUEST_KEY_SESSIONID)+"|"+status);
					}
			}
			else
			{
				response = "your Pin is Updation Failed!";

				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response,storeData }, PIPE_DELIMITER);
				
				toReturn(toreturn, response, END, "END", "-", sessionstring);
			}
			}
			else
			{
				response = "Your enter wrong confirm pin.Please Try again!";

				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response,storeData }, PIPE_DELIMITER);
				
				toReturn(toreturn, response, END, "END", "-", sessionstring);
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
	//DesiredPinSucess
	
	public Hashtable<String, String> getoldpin(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			logger.debug("sessionstring:"+sessionstring);
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			
			String input = CommonServiceDao.genaratePassword(requestparams.getString(REQUEST_KEY_INPUT));
			
			String mobileNo=requestparams.getString(REQUEST_KEY_MSISDN);
			String storeData = explodedsessionstring[explodedsessionstring.length-1];
			logger.debug("storeData2-"+storeData);
			storeData =storeInput(storeData, "OLD_PIN", input);
			input = getJsonData(storeData, "OLD_PIN");
			logger.debug("After Continue Logic Input ["+input+"]");
			logger.debug("Input [CustomerBalance][enterPin:]["+input+"]");
			toreturn = new Hashtable<>();
			StringBuilder sb  = new StringBuilder();
			if(isGoodString(input))
			{
				String pwd = SessionManger.IsValidCustomerPin(mobileNo);
				
				if(input.equals(pwd))
				{
					logger.debug("CHECK STATUS N FOR GOING TO DESIRE PIN THROUGH SHORTCODE");
					sb.append("Enter New Pin");
					response = StringEscapeUtils.unescapeJava(sb.toString())+NEXT_LINE+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response,storeData }, PIPE_DELIMITER);
					
					toReturn(toreturn, response, CONTINUE, SHORT_CODE_CREATE_PIN, "ENTER_REGISTER_PIN", sessionstring);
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
								.get("INVALID_PIN"))+NEXT_LINE+"Enter Old Pin"+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response, storeData },PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, SHORT_CODE_CREATE_PIN, "ENTER_OLD_PIN", sessionstring);
					}
				}
			}
			else
			{
				response = "invalid details";

				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response,storeData }, PIPE_DELIMITER);
				
				toReturn(toreturn, response, END, "END", "-", sessionstring);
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
