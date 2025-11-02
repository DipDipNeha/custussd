package com.pscs.ussd.customer.serviceprocessors;

import java.util.Hashtable;
import java.util.ResourceBundle;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.ServiceRequestClient;
import com.pscs.ussd.util.CommonServiceDao;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.Utilities;

public class CustomerWalletRegistrion extends Utilities implements CoreConstants
{

	Logger logger = Logger.getLogger(CustomerWalletRegistrion.class);

	public Hashtable<String, String> selectWalletRegisterType(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring, ResourceBundle bundle)
	{

		String response = null;
		Hashtable<String, String> toreturn = null;

		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			logger.debug("Input [" + input + "]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1].startsWith("{")
					? explodedsessionstring[explodedsessionstring.length - 1]
					: null, "REG_TYPE", input);
			if (!isMenuCode09(input))
			{

				response = StringEscapeUtils.unescapeJava(promptsmap.get("WALLET_REGISTRATION_TYPE"))+NEXT_LINE;
				
				
				sessionstring = StringUtils.join(new String[]
				{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
						explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);
				toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "REGISTER_ROUTER_MD", sessionstring);
				

			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{}
		return toreturn;
	}

	public Hashtable<String, String> routerBasedOnRegisterType(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		String validUser = null;
		org.json.JSONObject request = null;
		org.json.JSONObject respons = null;
		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String mobileNo = explodedsessionstring[0];
			request = new org.json.JSONObject();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String storeData = explodedsessionstring[explodedsessionstring.length - 1];
			storeData = updateStoreData(storeData, "ROUTE_TYPE", input,requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));

			System.out.println("After Continue Logic Input [" + input + "]");
			if (!isMenuCode09(input))
			{

				if ("1".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
							
					
					response = StringEscapeUtils.unescapeJava(promptsmap.get("INPUT_NIN_NUM")) + NEXT_LINE;
					storeData = updateStoreData(storeData, "ID_TYPE", "NIN",requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
					
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "WALLET_CUST_GENDER", sessionstring);

				}
				else if ("2".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					response = StringEscapeUtils.unescapeJava(promptsmap.get("INPUT_BVN_NUM")) + NEXT_LINE
							;
					storeData = updateStoreData(storeData, "ID_TYPE", "BVN",requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "WALLET_CUST_GENDER", sessionstring);

				}

				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count = count + 1;
					logger.debug("Invalid Count [" + count + "]");
					if (count >= 3)
					{
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1], "INV_INPUT",
								String.valueOf(count));
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT")) + NEXT_LINE
								+ promptsmap.get("WALLET_REGISTRATION_TYPE") + NEXT_LINE
								;
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "REGISTER_ROUTER_MD",sessionstring);
					}
				}
			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{
			validUser = null;
			request = null;
			respons = null;
		}
		return toreturn;
	}

	
	public Hashtable<String, String> enterDob(JSONObject requestparams, Hashtable<String, String> promptsmap,
			String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		String validUser = null;
		org.json.JSONObject request = null;
		org.json.JSONObject respons = null;
		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String mobileNo = explodedsessionstring[0];
			request = new org.json.JSONObject();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String storeData = explodedsessionstring[explodedsessionstring.length - 1];
			storeData = updateStoreData(storeData, "LNAME", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "LNAME");
			logger.debug("After Continue Logic Input [" + input + "]");
			if (!isMenuCode09(input))
			{
				

				if (isGoodString(input) && (isValidString(input)))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					response = "Enter Date Of Birth(DDMMYYYY)"+ NEXT_LINE
							;
					
//					response = StringEscapeUtils.unescapeJava(promptsmap.get("WALLET_CUST_DOB")) + NEXT_LINE
//							;

					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "WALLET_CUST_GENDER", sessionstring);

				}

				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count = count + 1;
					logger.debug("Invalid Count [" + count + "]");
					if (count >= 3)
					{
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1], "INV_INPUT",
								String.valueOf(count));
						response = "Name should be characters only " + NEXT_LINE
								+ promptsmap.get("WALLET_CUST_LNAME") + NEXT_LINE
								;
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "WALLET_CUST_DOB", sessionstring);
					}
				}
			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{
			validUser = null;
			request = null;
			respons = null;
		}
		return toreturn;
	}

	public Hashtable<String, String> enterGender(JSONObject requestparams, Hashtable<String, String> promptsmap,
			String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		String validUser = null;
		org.json.JSONObject request = null;
		org.json.JSONObject respons = null;
		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String mobileNo = explodedsessionstring[0];
			request = new org.json.JSONObject();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String storeData = explodedsessionstring[explodedsessionstring.length - 1];
			storeData = updateStoreData(storeData, "ID_NUMBER", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "ID_NUMBER");
			logger.debug("After Continue Logic Input [" + input + "]");
			if (!isMenuCode09(input))
			{

				if (isGoodString(input))
				{
					
						
						org.json.JSONObject idValidationRes=new org.json.JSONObject();
						
						String ID_TYPE = getJsonData(storeData, "ID_TYPE");
						String BVN_NUM="",NIN_NUN="";
						String usermobile=requestparams.getString(REQUEST_KEY_MSISDN);
						if(ID_TYPE.equals("BVN")) {
							BVN_NUM=input;
							idValidationRes=ServiceRequestClient.fetchBVN(BVN_NUM, usermobile);
						}else {
							NIN_NUN=input;
							idValidationRes=ServiceRequestClient.fetchNIN(NIN_NUN, usermobile);
						}
						
						
						if("00".equals(idValidationRes.getString("responseCode"))) {
							org.json.JSONObject data=new org.json.JSONObject();
							data=idValidationRes.getJSONObject("data");
						
							storeData = updateStoreData(storeData, "FNAME", data.getString("firstName"), requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
							storeData = updateStoreData(storeData, "LNAME", data.getString("lastName"), requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
							storeData = updateStoreData(storeData, "MNAME", data.getString("middleName"), requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
							storeData = updateStoreData(storeData, "DOB", data.getString("dateOfBirth"), requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
							
							String idmobileNumber=data.getString("mobileNumber");
							String LastIdmobileNumber=idmobileNumber.substring(idmobileNumber.length() - 10);
							
							usermobile=usermobile.substring(usermobile.length() - 10);
							
							if(LastIdmobileNumber.equals(usermobile)) {
							
						
						storeData = storeInput(storeData, "INV_INPUT", "0");
						
						response ="Select Gender  \r\n" + 
								"1. Male  \r\n" + 
								"2. Female" + NEXT_LINE
						;
						

						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "WALLET_CUST_GENDER_REQ", sessionstring);
						
							}
							else {
								response="Mobile number not linked with input ID No";
								toReturn(toreturn, response, END,END, "-", sessionstring);
							}
						
						}
						else {
							response=idValidationRes.getString("responseDescription");
							toReturn(toreturn, response, END,END, "-", sessionstring);
						}
						
					

					

				}

				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count = count + 1;
					logger.debug("Invalid Count [" + count + "]");
					if (count >= 3)
					{
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1], "INV_INPUT",
								String.valueOf(count));
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT")) + NEXT_LINE
								+ promptsmap.get("WALLET_REGISTRATION_TYPE") + NEXT_LINE
								;
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "REGISTER_ROUTER_MD",
								sessionstring);
					}
				}
			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{
			validUser = null;
			request = null;
			respons = null;
		}
		return toreturn;
	}

	public Hashtable<String, String> getGendorRequest(JSONObject requestparams, Hashtable<String, String> promptsmap,
			String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		String validUser = null;
		org.json.JSONObject request = null;
		org.json.JSONObject respons = null;
		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String mobileNo = explodedsessionstring[0];
			request = new org.json.JSONObject();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String storeData = explodedsessionstring[explodedsessionstring.length - 1];
			storeData = updateStoreData(storeData, "GENDER_REQ", input,
					requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "GENDER_REQ");
			logger.debug("After Continue Logic Input [" + input + "]");
			if (!isMenuCode09(input))
			{

				if (isGoodString(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");

					if ("1".equals(input) || "2".equals(input))
					{
						if ("1".equals(input))
						{
							storeData = storeInput(storeData, "GENDER", "MALE");
						}
						else if ("2".equals(input))
						{
							storeData = storeInput(storeData, "GENDER", "FEMALE");
						}
				
						
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("WALLET_CUST_EMAIL")) + NEXT_LINE;;
								

						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "CONFIRM_REG_DETAILS",sessionstring); //ENTER_DESIRED_PIN  
					}

					else
					{
						int count = new Integer(getInvalidCOunt(storeData));
						count = count + 1;
						logger.debug("Invalid Count [" + count + "]");
						if (count >= 3)
						{
							storeData = storeInput(storeData, "INV_INPUT", "0");
							response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
							toReturn(toreturn, response, END, "END", "-", sessionstring);
						}
						else
						{
							storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1], "INV_INPUT",
									String.valueOf(count));
							response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT")) + NEXT_LINE
									+ promptsmap.get("WALLET_CUST_GENDER_INVALID") + NEXT_LINE
									;
							sessionstring = StringUtils.join(new String[]
							{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
									explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
							toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "WALLET_CUST_GENDER_REQ", sessionstring);
						}
					}

				}

				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count = count + 1;
					logger.debug("Invalid Count [" + count + "]");
					if (count >= 3)
					{
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1], "INV_INPUT",
								String.valueOf(count));
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT")) + NEXT_LINE
								+ promptsmap.get("WALLET_CUST_GENDER") + NEXT_LINE
								;
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "WALLET_CUST_EMAIL",sessionstring);
					}
				}
			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{
			validUser = null;
			request = null;
			respons = null;
		}
		return toreturn;
	}
	
	
	
	
	public Hashtable<String, String> confirmDetails(JSONObject requestparams, Hashtable<String, String> promptsmap,
			String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		String validUser = null;
		org.json.JSONObject request = null;
		org.json.JSONObject respons = null;
		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String mobileNo = explodedsessionstring[0];
			request = new org.json.JSONObject();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String storeData = explodedsessionstring[explodedsessionstring.length - 1];
			storeData = updateStoreData(storeData, "EMAIL", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "EMAIL");
			logger.debug("After Continue Logic Input [" + input + "]");
			if (!isMenuCode09(input))
			{
				

				if (isGoodString(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");

					
					
						StringBuilder showcase = new StringBuilder();
					
					
					showcase.append(" \r\n").append("Name "+getJsonData(storeData, "FNAME")).append(" ")
							.append(getJsonData(storeData, "LNAME")).append("\r\n ")
							.append("DOB "+ getJsonData(storeData, "DOB")).append("\r\n ");
					
					
						
						String idType=getJsonData(storeData, "ID_TYPE");
						if("BVN".equals(idType)) {
							showcase.append("BVN:"+getJsonData(storeData, "ID_NUMBER"));
					     }else {
					    	 showcase.append("NIN:"+getJsonData(storeData, "ID_NUMBER"));
					     }
					
					
						response = StringEscapeUtils.unescapeJava(promptsmap.get("MOBILE_BANKING_HEADER"))+"\r\n"+ showcase.toString()+"\r\n"+"1. Okay"+"\r\n"+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "WALLET_SELF_REG_PROCESSING", sessionstring);

				}

				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count = count + 1;
					logger.debug("Invalid Count [" + count + "]");
					if (count >= 3)
					{
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1], "INV_INPUT",
								String.valueOf(count));
						
						response =  StringEscapeUtils.unescapeJava(promptsmap.get("INPUT_NIN_NUM")) + NEXT_LINE;
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "REGISTER_ROUTER_MD",
								sessionstring);
					}
				}
			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{
			validUser = null;
			request = null;
			respons = null;
		}
		return toreturn;
	}

	

	public Hashtable<String, String> walletSelfRegistrationProcess(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		String validUser = null;
		org.json.JSONObject request = null;
		org.json.JSONObject respons = null;
		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String mobileNo = explodedsessionstring[0];
			request = new org.json.JSONObject();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String storeData = explodedsessionstring[explodedsessionstring.length - 1];
			storeData = updateStoreData(storeData, "CONFIRM_DETAILS", input,requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "CONFIRM_DETAILS");
			logger.debug("After Continue Logic Input [" + input + "]");
			String desirepin = null;
			String confirmdesirepin = null;
			org.json.JSONObject req = null;
			if (!isMenuCode09(input))
			{
			
				if(input.equals("1")) {
					storeData = storeInput(storeData, "INV_INPUT", "0");
					req = new org.json.JSONObject();
					req.put("fname", getJsonData(storeData, "FNAME"));
					req.put("mname", getJsonData(storeData, "MNAME"));
					req.put("lname", getJsonData(storeData, "LNAME"));
					req.put("gender", getJsonData(storeData, "GENDER"));
					req.put("email", getJsonData(storeData, "EMAIL"));
					req.put("dob", getDOB("ddMMyyyy", getJsonData(storeData, "DOB")));
					req.put("address", "");//
					req.put("mobile", requestparams.getString(REQUEST_KEY_MSISDN));

					req.put("channel", "USSD");
					req.put("state", "");
					req.put("residential_lga", "");
					req.put("nationality", "");
					req.put("mother_maiden_name", "");
					req.put("opencatg", "SELF");
					req.put("catgvalue", requestparams.getString(REQUEST_KEY_MSISDN));
					
					
					String idType=getJsonData(storeData, "ID_TYPE");
					if("BVN".equals(idType)) {
						req.put("bvn",getJsonData(storeData, "ID_NUMBER"));
				     }else {
				    	 req.put("nin",getJsonData(storeData, "ID_NUMBER"));
				     }
				
					
					

					logger.debug("ACCOUNT-OPEN-REQUEST:" + req);
					org.json.JSONObject res = ServiceRequestClient.accountOpen(req);//change by 07-12-2017
					logger.debug("ACCOUNT-OPEN-RESPONCE:" + res);

					if (res!=null && "00".equals(res.getString("respcode")))
					{
							org.json.JSONObject data=res.getJSONObject("data");
							response = "Successful, you wallet account has been created. Account no:"+NEXT_LINE;
							System.out.println(data);
							org.json.JSONArray accounts=data.getJSONArray("accounts"); 
							
							System.out.println(accounts);
							for (int i = 0; i < accounts.length(); i++) {
								org.json.JSONObject accountss=accounts.getJSONObject(i);
								response = response+accountss.getString("accountno")+NEXT_LINE;
							}
						
						
						
						response =response.concat("1.okay")+NEXT_LINE;
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);
						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "CREATE_PIN",sessionstring); //
//						
					}

					else
					{
						response = res.getString("respdesc");
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
				}
				else {
					response="Please try again with corret details.";
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}
			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{
			validUser = null;
			request = null;
			respons = null;
		}
		return toreturn;
	}
	
	
	
	
	

	public Hashtable<String, String> selectSubType(JSONObject requestparams, Hashtable<String, String> promptsmap,
			String sessionstring,ResourceBundle bundle) {
		
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			
			String storeData = explodedsessionstring[explodedsessionstring.length-1];
			storeData = updateStoreData(storeData, "SELECT_OPTION", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "SELECT_OPTION");
			logger.debug("After Continue Logic Input ["+input+"]");
			toreturn = new Hashtable<>();
			if(!isMenuCode09(input))
			{
				
				if("1".equals(input))
				{
					
					
					storeData =storeInput(storeData, "INV_INPUT", "0");
					
					
					response = StringEscapeUtils.unescapeJava(promptsmap.get("WALLET_DESIRED_PIN")) +NEXT_LINE;

						 sessionstring = StringUtils.join(new String[] {
								 explodedsessionstring[0], explodedsessionstring[1],
								 response, explodedsessionstring[3],
								 explodedsessionstring[4], explodedsessionstring[5],storeData }, PIPE_DELIMITER);
						 toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "ENTER_DESIRED_PIN",sessionstring); //
					 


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
						toReturn(toreturn, response, END, END, "-", sessionstring);
					}
					else
					{
						storeData =storeInput(explodedsessionstring[explodedsessionstring.length-1], "INV_INPUT", String.valueOf(count));
						response = "Invalid Input";
						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5],storeData }, PIPE_DELIMITER);
						toReturn(toreturn, response, END, END, "-", sessionstring);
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
			toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} finally {
		}

		return toreturn;
	
		
		
	}
	
	
	
	
	
	public Hashtable<String, String> enterDesiredPin(JSONObject requestparams, Hashtable<String, String> promptsmap,
			String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String mobileNo = explodedsessionstring[0];
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String storeData = explodedsessionstring[explodedsessionstring.length - 1];
			storeData = updateStoreData(storeData, "DESIRE_PIN", input,
					requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "DESIRE_PIN");
			logger.debug("After Continue Logic Isnput [" + input + "]");
			if (!isMenuCode09(input))
			{
			
				if (isGoodString(input))
				{
					System.out.println(input.length());
					storeData = storeInput(storeData, "INV_INPUT", "0");
					storeData = storeInput(storeData, "DESIRE_PIN", CommonServiceDao.genaratePassword(getJsonData(storeData, "DESIRE_PIN")));
					response = StringEscapeUtils.unescapeJava(promptsmap.get("WALLET_CONFIRM_DESIRED_PIN")) + NEXT_LINE
							;

					sessionstring = StringUtils.join(new String[]
							{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
									explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "WALLET_CONFIRM_DESIRED_PIN",	sessionstring);

				}

				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count = count + 1;
					logger.debug("Invalid Count [" + count + "]");
					if (count >= 3)
					{
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1], "INV_INPUT",
								String.valueOf(count));
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT")) + NEXT_LINE
								+ promptsmap.get("WALLET_DESIRED_PIN") + NEXT_LINE
								;
						sessionstring = StringUtils.join(new String[]
								{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
										explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "ENTER_DESIRED_PIN",sessionstring);
					}
				}
			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
							{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
									explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{

		}
		return toreturn;
	}

	public Hashtable<String, String> enterConfirmDesiredPin(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		org.json.JSONObject req=null;
		String input = null;
		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String mobileNo = explodedsessionstring[0];
			if (ischeckinput(requestparams.getString(REQUEST_KEY_INPUT))) {
				input = requestparams.getString(REQUEST_KEY_INPUT);
			} else {
				input = CommonServiceDao.genaratePassword(requestparams.getString(REQUEST_KEY_INPUT));
			}
			String storeData = explodedsessionstring[explodedsessionstring.length - 1];
			storeData = updateStoreData(storeData, "CONFIRM_DESIRES_PIN", input,requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "CONFIRM_DESIRES_PIN");
			logger.debug("After Continue Logic Input [" + input + "]");
			if (!isMenuCode09(input))
			{

				if (isGoodString(input))
				{
					String desirepin = getJsonData(storeData, "DESIRE_PIN");
				     String	confirmdesirepin = getJsonData(storeData, "CONFIRM_DESIRES_PIN");
				     System.out.println("confirmdesirepin"+confirmdesirepin);
				     System.out.println("desirepin"+desirepin);
					if (desirepin.equals(confirmdesirepin) )
					{

						req = new org.json.JSONObject();
						req.put("user", mobileNo	);
						req.put("newmpin",confirmdesirepin);

						logger.debug("ACCOUNT-OPEN-REQUEST:" + req);
						org.json.JSONObject res = ServiceRequestClient.setMpin(req);//change by 07-12-2017
						logger.debug("ACCOUNT-OPEN-RESPONCE:" + res);
						
						
						if (res!=null && "00".equals(res.getString("respcode")))
						{
							response = "your wallet account activated Successful"+ NEXT_LINE;;
							sessionstring = StringUtils.join(new String[]
							{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
									explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);
							toReturn(toreturn, response, END, END, "-",sessionstring); 
//							
						}
					
					
					
				
					}
						else
						{
							response = "Pin Not Match"+StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT")) + NEXT_LINE
									+ promptsmap.get("WALLET_DESIRED_PIN") + NEXT_LINE
									;
							sessionstring = StringUtils.join(new String[]
							{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
									explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);
							toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "ENTER_DESIRED_PIN",
									sessionstring);
					}
					

				}

				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count = count + 1;
					logger.debug("Invalid Count [" + count + "]");
					if (count >= 3)
					{
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					
				}
			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{

		}
		return toreturn;
	}
	
	

	
	//// till here we have Zenith Banking service below is old 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public Hashtable<String, String> getbvnDetaisl(JSONObject requestparams, Hashtable<String, String> promptsmap,
			String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		String validUser = null;
		org.json.JSONObject request = null;
		org.json.JSONObject respons = null;
		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String mobileNo = explodedsessionstring[0];
			request = new org.json.JSONObject();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String storeData = explodedsessionstring[explodedsessionstring.length - 1];
			storeData = updateStoreData(storeData, "BVN", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "BVN");
			String bvn;
			logger.debug("[FBNWalletRegistrion][getbvnDetaisl]After Continue Logic Input [" + input + "]");
			org.json.JSONObject responseJSON = null;
			if (!isMenuCode09(input))
			{
				logger.debug("[FBNWalletRegistrion][getbvnDetaisl] menucode !9 [" + input + "]");
				/*
				 * if(isNumeric(input))
				 * {
				 */
				
				bvn =getJsonData(storeData, "BVN");
				
				logger.debug("[FBNWalletRegistrion][getbvnDetaisl] isNumberic [" + isNumeric(input) + "]");

				responseJSON = new org.json.JSONObject();

				logger.debug("[FBNWalletRegistrion][getbvnDetaisl] sending request to ServiceRequestClient");


				responseJSON = ServiceRequestClient.bvnInfo(input);

				
//				  responseJSON.put("dob", "10-Sep-1956"); responseJSON.put("fname", "Ravi");
//				  responseJSON.put("mname", "Kumar"); responseJSON.put("lname", "Dirisam");
//				  responseJSON.put("respcode", "00"); responseJSON.put("phonenumber1",
//				  "07014051129"); responseJSON.put("bvn", "22222222246");
				 
				 

				logger.debug("[FBNWalletRegistrion][getbvnDetaisl] response from ServiceRequestClient [response:"
						+ responseJSON + "]");
				
				if ("00".equals(responseJSON.getString("respcode")))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					
					if(responseJSON.has("dob")){
						if("-".equals(responseJSON.getString("dob")))
						{
							logger.debug("date of birth not found in BVN");
							storeData = storeInput(storeData, "DOB","NA");
						}
						else
						{
							//responseJSON.put("dob", convertDateforAll1("dd-MMM-yy","dd-MM-yyyy",responseJSON.getString("dob")));
							storeData = storeInput(storeData, "DOB",convertDateforAll1("dd-MMM-yy","dd-MM-yyyy",responseJSON.getString("dob")));
						}
					}
					//storeData = storeInput(storeData, "DOB",responseJSON.getString("dob") == null ? "nodata" : " "+responseJSON.getString("dob"));

					storeData = storeInput(storeData, "FNAME",
							responseJSON.getString("fname") == null ? "nodata" :  responseJSON.getString("fname"));
					storeData = storeInput(storeData, "MNAME",
							responseJSON.getString("mname") == null ? "nodata" : responseJSON.getString("mname"));
					storeData = storeInput(storeData, "LNAME",
							responseJSON.getString("lname") == null ? "nodata" : responseJSON.getString("lname"));

					//storeData = storeInput(storeData, "enrollbank", "First Bank");
					
					String dob =getJsonData(storeData, "DOB");

					StringBuilder showcase = new StringBuilder();
					
					
					showcase.append(" \r\n").append("Name "+getJsonData(storeData, "FNAME")).append(" ")
							.append(getJsonData(storeData, "LNAME")).append("\r\n ")
							.append("DOB "+dob).append("\r\n ")
							.append("BVN "+bvn);
					
//					showcase.append(NEXT_LINE).append(NEXT_LINE).append("1. Okay").append(NEXT_LINE)
//							.append(StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT")));

					response = StringEscapeUtils.unescapeJava(promptsmap.get("MOBILE_BANKING_HEADER"))+"\r\n"+ showcase.toString()+"\r\n"+"1. Okay"+"\r\n"+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "GENDER_FOR_BVN", sessionstring);//ACCOUNTOPEN_WITH_BVN
				} 
				
				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count = count + 1;
					logger.debug("Invalid Count [" + count + "]");
					if (count >= 3)
					{
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData = storeInput(storeData, "INV_INPUT", "0");
						storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1], "INV_INPUT",
								String.valueOf(count));
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT")) + NEXT_LINE
								+ promptsmap.get("FBN_WALLET_BVN") + NEXT_LINE
								;
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "GET_BVN_DETAILS", sessionstring);
					}
				}
			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{
			validUser = null;
			request = null;
			respons = null;
		}
		return toreturn;
	}

	
	
	public Hashtable<String, String> enterGenderforBvn(JSONObject requestparams, Hashtable<String, String> promptsmap,
			String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		String validUser = null;
		org.json.JSONObject request = null;
		org.json.JSONObject respons = null;
		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String mobileNo = explodedsessionstring[0];
			request = new org.json.JSONObject();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String storeData = explodedsessionstring[explodedsessionstring.length - 1];
			storeData = updateStoreData(storeData, "CONFIRM", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "CONFIRM");
			logger.debug("After Continue Logic Input [" + input + "]");
			if (!isMenuCode09(input))
			{

				if (isGoodString(input))
				{

					storeData = storeInput(storeData, "INV_INPUT", "0");
					response = StringEscapeUtils.unescapeJava(promptsmap.get("WALLET_BVN_GENDER")) + NEXT_LINE
							;

					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					//toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "WALLET_REGISTRATION_WITH_BVN", sessionstring);
					toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "GET_SECURITY_WORD_BVN", sessionstring); 
					//toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "SET_DESIRE_PIN", sessionstring); 

				}

				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count = count + 1;
					logger.debug("Invalid Count [" + count + "]");
					if (count >= 3)
					{
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1], "INV_INPUT",
								String.valueOf(count));
						StringBuilder showcase = new StringBuilder();
						showcase.append(NEXT_LINE).append(getJsonData(storeData, "dateOfBirth"));
						showcase.append(NEXT_LINE).append(getJsonData(storeData, "gender")).append(NEXT_LINE)
								.append(getJsonData(storeData, "BVN"));
						showcase.append(NEXT_LINE).append(NEXT_LINE).append("1. Okay").append(NEXT_LINE)
								.append(StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT")));

						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT")) + NEXT_LINE
								+ showcase.toString();

						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "GENDER_FOR_BVN", sessionstring);//ACCOUNTOPEN_WITH_BVN
					}
				}
			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{
			validUser = null;
			request = null;
			respons = null;
		}
		return toreturn;
	}
	
	public Hashtable<String, String> getGendorRequestforBVN(JSONObject requestparams, Hashtable<String, String> promptsmap,
			String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		String validUser = null;
		org.json.JSONObject request = null;
		org.json.JSONObject respons = null;
		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String mobileNo = explodedsessionstring[0];
			request = new org.json.JSONObject();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String storeData = explodedsessionstring[explodedsessionstring.length - 1];
			storeData = updateStoreData(storeData, "GENDER_REQ", input,
					requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "GENDER_REQ");
			logger.debug("After Continue Logic Input [" + input + "]");
			if (!isMenuCode09(input))
			{

				if (isGoodString(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");

					if ("1".equals(input) || "2".equals(input))
					{
						if ("1".equals(input))
						{
							storeData = storeInput(storeData, "GENDER", "MALE");
						}
						else if ("2".equals(input))
						{
							storeData = storeInput(storeData, "GENDER", "FEMALE");
						}
						
						
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("SECURITY_WORD")) + NEXT_LINE;;
								

						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

						//toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "ENTER_DESIRED_PIN",sessionstring);
						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "SET_DESIRE_PIN", sessionstring); 
					}

					else
					{
						int count = new Integer(getInvalidCOunt(storeData));
						count = count + 1;
						logger.debug("Invalid Count [" + count + "]");
						if (count >= 3)
						{
							storeData = storeInput(storeData, "INV_INPUT", "0");
							response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
							toReturn(toreturn, response, END, "END", "-", sessionstring);
						}
						else
						{
							storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1], "INV_INPUT",
									String.valueOf(count));
							response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT")) + NEXT_LINE
									+ promptsmap.get("WALLET_CUST_GENDER_INVALID") + NEXT_LINE
									;
							sessionstring = StringUtils.join(new String[]
							{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
									explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
							toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "GET_SECURITY_WORD_BVN", sessionstring); 
							
						}
					}

				}

				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count = count + 1;
					logger.debug("Invalid Count [" + count + "]");
					if (count >= 3)
					{
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1], "INV_INPUT",
								String.valueOf(count));
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT")) + NEXT_LINE
								+ promptsmap.get("WALLET_CUST_GENDER") + NEXT_LINE
								;
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "WALLET_CUST_EMAIL",sessionstring);
					}
				}
			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{
			validUser = null;
			request = null;
			respons = null;
		}
		return toreturn;
	}
	
	public Hashtable<String, String> enterDesiredthroughbvnPin(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String mobileNo = explodedsessionstring[0];
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String storeData = explodedsessionstring[explodedsessionstring.length - 1];
			storeData = updateStoreData(storeData, "SEC_WORD", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "SEC_WORD");
			logger.debug("After Continue Logic Input [" + input + "]");
			if (!isMenuCode09(input))
			{

				if (isGoodString(input))
				{
					

						storeData = storeInput(storeData, "INV_INPUT", "0");
						storeData = storeInput(storeData, "SEC_WORD", CommonServiceDao.genaratePassword(getJsonData(storeData, "SEC_WORD")));
						response = StringEscapeUtils.unescapeJava(promptsmap.get("WALLET_DESIRED_PIN")) + NEXT_LINE
								;

						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "WALLET_CONFIRM_DESIRED_PIN_BVN",
								sessionstring);


				}

				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count = count + 1;
					logger.debug("Invalid Count [" + count + "]");
					if (count >= 3)
					{
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1], "INV_INPUT",
								String.valueOf(count));
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT")) + NEXT_LINE
								+ promptsmap.get("SECURITY_WORD") + NEXT_LINE
								;
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "SET_DESIRE_PIN", sessionstring); 
					}
				}
			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{

		}
		return toreturn;
	}
	
	public Hashtable<String, String> enterConfirmDesiredPinthoughbvn(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String mobileNo = explodedsessionstring[0];
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String storeData = explodedsessionstring[explodedsessionstring.length - 1];
			storeData = updateStoreData(storeData, "DESIRE_PIN", input,
					requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "DESIRE_PIN");
			logger.debug("After Continue Logic Input [" + input + "]");
			if (!isMenuCode09(input))
			{

				if (isGoodString(input) && isValidPin(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					storeData = storeInput(storeData, "DESIRE_PIN", CommonServiceDao.genaratePassword(input));
					response = StringEscapeUtils.unescapeJava(promptsmap.get("WALLET_CONFIRM_DESIRED_PIN")) + NEXT_LINE
							;

					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					//toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "SUCCESS_WALLET_OPEN", sessionstring);
					toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "WALLET_REGISTRATION_WITH_BVN",
							sessionstring);

				}

				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count = count + 1;
					logger.debug("Invalid Count [" + count + "]");
					if (count >= 3)
					{
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1], "INV_INPUT",
								String.valueOf(count));
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT")) + NEXT_LINE
								+ promptsmap.get("WALLET_DESIRED_PIN") + NEXT_LINE
								;
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "WALLET_CONFIRM_DESIRED_PIN_BVN",
								sessionstring);
					}
				}
			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{

		}
		return toreturn;
	}

	public Hashtable<String, String> walletRegistationWithBVN(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		String validUser = null;
		org.json.JSONObject request = null;
		org.json.JSONObject respons = null;
		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String mobileNo = explodedsessionstring[0];
			request = new org.json.JSONObject();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String storeData = explodedsessionstring[explodedsessionstring.length - 1];
			storeData = updateStoreData(storeData, "CONFIRM_DESIRES_PIN", input,
					requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "CONFIRM_DESIRES_PIN");
			logger.debug("After Continue Logic Input [" + input + "]");
			org.json.JSONObject req = null;
			String desirepin = null;
			String confirmdesirepin = null;
			if (!isMenuCode09(input))
			{

				desirepin = getJsonData(storeData, "DESIRE_PIN");
				confirmdesirepin = getJsonData(storeData, "CONFIRM_DESIRES_PIN");
				storeData = storeInput(storeData, "CONFIRM_DESIRES_PIN", CommonServiceDao.genaratePassword(confirmdesirepin));
				if (desirepin.equals(getJsonData(storeData, "CONFIRM_DESIRES_PIN")))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					req = new org.json.JSONObject();
					req.put("channel", "USSD");
					req.put("fname", getJsonData(storeData, "FNAME"));
					req.put("mname", getJsonData(storeData, "MNAME"));
					req.put("lname", getJsonData(storeData, "LNAME"));
					req.put("gender", getJsonData(storeData, "GENDER"));
					req.put("email", "");
					req.put("dob", getJsonData(storeData, "DOB"));
					req.put("address", "");//
					req.put("mobile", mobileNo);
					req.put("state", "");
					req.put("residential_lga", "");
					req.put("nationality", "");
					req.put("mother_maiden_name", "");
					req.put("opencatg", "BVN");//SERVICE|BVN|ACCOUNT|TELCO|SELF
					req.put("catgvalue", getJsonData(storeData, "BVN"));
					req.put("pin", getJsonData(storeData, "CONFIRM_DESIRES_PIN"));
					req.put("secretword", getJsonData(storeData, "SEC_WORD"));//$AIRTEL|$BVN NO|$AC NO|$MTN|$MOB NO
					logger.debug("ACCOUNT-OPEN-REQUEST:" + req);
					// org.json.JSONObject res = new ServiceManager().walletCustomerReg(req);//change by 07-12-2017
					org.json.JSONObject res = ServiceRequestClient.accountOpen(req);
					logger.debug("ACCOUNT-OPEN-RESPONCE:" + res);

					if ("00".equals(res.getString("respcode")))
					{
						
						org.json.JSONObject data=new  org.json.JSONObject(res.getJSONObject("data"));
						response = "Successful, you wallet account has been created";
						org.json.JSONArray accounts=new org.json.JSONArray(data.getJSONArray("accounts")); 
						for (int i = 0; i < accounts.length(); i++) {
							org.json.JSONObject accountss=accounts.getJSONObject(i);
							response = response+accountss.getString("accountno");
						}
					
						
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}

					else
					{
						response = res.getString("respdesc");//respdesc
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}

				}

				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count = count + 1;
					logger.debug("Invalid Count [" + count + "]");
					if (count >= 3)
					{
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1], "INV_INPUT",
								String.valueOf(count));
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT")) + NEXT_LINE
								+ promptsmap.get("WALLET_CONFIRM_DESIRED_PIN") + NEXT_LINE
								;
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "WALLET_REGISTRATION_WITH_BVN",
								sessionstring);
					}
				}
			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{
			validUser = null;
			request = null;
			respons = null;
		}
		return toreturn;
	}

	

	public Hashtable<String, String> walletAccountopen(JSONObject requestparams, Hashtable<String, String> promptsmap,
			String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		try
		{
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			toreturn = new Hashtable<>();
			String mobileNo = explodedsessionstring[0];
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String storeData = explodedsessionstring[explodedsessionstring.length - 1];
			storeData = updateStoreData(storeData, "CONFIRM_DESIRES_PIN", input,
					requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "CONFIRM_DESIRES_PIN");
			logger.debug("After Continue Logic Input [" + input + "]");
			String desirepin = null;
			String confirmdesirepin = null;
			String pin = null;
			if (!isMenuCode09(input))
			{

				/*
				 * if(isGoodString(input))
				 * {
				 */
				storeData = storeInput(storeData, "INV_INPUT", "0");
				//DESIRE_PIN
				desirepin = getJsonData(storeData, "DESIRE_PIN");
				confirmdesirepin = getJsonData(storeData, "CONFIRM_DESIRES_PIN");
				if (desirepin.equals(confirmdesirepin))
				{
					pin = CommonServiceDao.genaratePassword(input);

					if (true)
					{
						response = "Your Desired Pin Successfully Created.Enjoy Your Wallet Banking.Thanku";

						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						response = "Your Desired Not Updated .Please check and try again!";

						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}

				}
				else
				{
					int count = new Integer(getInvalidCOunt(storeData));
					count = count + 1;
					logger.debug("Invalid Count [" + count + "]");
					if (count >= 3)
					{
						storeData = storeInput(storeData, "INV_INPUT", "0");
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED"));
						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						storeData = storeInput(explodedsessionstring[explodedsessionstring.length - 1], "INV_INPUT",
								String.valueOf(count));
						response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT")) + NEXT_LINE
								+ promptsmap.get("WALLET_CONFIRM_DESIRED_PIN") + NEXT_LINE;
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER); //note we've saved this response in index 2 . Will be used in next page if input is wrong
						toReturn(toreturn, response, CONTINUE, "WALLET_REGISTRATION", "SUCCESS_WALLET_OPEN",
								sessionstring);
					}
				}

			}
			else
			{
				if ("0".equals(input))
				{
					storeData = storeInput(storeData, "INV_INPUT", "0");
					toReturn(toreturn, explodedsessionstring[5], CONTINUE, MAINMENU, "determineinput", sessionstring);
				}
				else
				{
					response = promptsmap.get("LOGOUT_MESSAGE");
					sessionstring = StringUtils.join(new String[]
					{ explodedsessionstring[0], explodedsessionstring[1], response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5] }, storeData);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}

			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		finally
		{

		}
		return toreturn;
	}
	//BVN DESIRE PIN 

	

	

}
