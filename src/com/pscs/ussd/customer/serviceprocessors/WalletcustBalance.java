package com.pscs.ussd.customer.serviceprocessors;

import java.util.Hashtable;
import java.util.ResourceBundle;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.ServiceRequestClient;
import com.pscs.ussd.util.CommonServiceDao;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.Utilities;


public class WalletcustBalance extends Utilities implements CoreConstants {
    org.apache.log4j.Logger logger = org.apache.log4j.Logger
	    .getLogger(WalletcustBalance.class);



    public Hashtable<String, String> selectType(JSONObject requestparams,
	    Hashtable<String, String> promptsmap, String sessionstring,
	    ResourceBundle bundle) {
	String response = null;
	Hashtable<String, String> toreturn = null;

	try {
	    String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
	    
	    String input = requestparams.getString(REQUEST_KEY_INPUT);

	    logger.debug("Input ["+input+"]");
	    String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "CUST_SERV", input);
	    String operator=requestparams.getString(REQUEST_KEY_MNOID);
	    logger.debug("operator::"+operator);
	    toreturn = new Hashtable<>();
	    if(!isMenuCode09(input))
	    {

	    	storeData =storeInput(storeData, "INV_INPUT", "0");
	    	response = "Enter PIN"+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));

	    	sessionstring = StringUtils.join(new String[] {
	    			explodedsessionstring[0], explodedsessionstring[1],
	    			response, explodedsessionstring[3],
	    			explodedsessionstring[4], explodedsessionstring[5],storeData }, PIPE_DELIMITER);

	    	toReturn(toreturn, response, CONTINUE, WALLET_BALANCE, "GET_BALANCE", sessionstring);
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

    public Hashtable<String, String> getbalance(JSONObject requestparams,
	    Hashtable<String, String> promptsmap, String sessionstring,
	    ResourceBundle bundle) {
	String response = null;
	Hashtable<String, String> toreturn = null;

	String input=null;
	try {
		String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);

		if(ischeckinput(requestparams.getString(REQUEST_KEY_INPUT)))
		{
			input= requestparams.getString(REQUEST_KEY_INPUT);
		}
		else
		{
			input= CommonServiceDao.genaratePassword(requestparams.getString(REQUEST_KEY_INPUT));
		}
		
		String storeData = explodedsessionstring[explodedsessionstring.length-1];
		logger.info("Store Data:  "+storeData);
		storeData = updateStoreData(storeData, "PIN", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
		input = getJsonData(storeData, "PIN");
		logger.info("After Continue Logic Input ["+input+"]");
		org.json.JSONObject requestJSON=null;
		toreturn = new Hashtable<>();
		org.json.JSONObject resp=null;
		String userid=null;
		StringBuilder sb = new StringBuilder();
		if(!isMenuCode09(input))
		{
			String pwd = Walletservicemanager.IsValidCustomerPin(explodedsessionstring[0]);
			logger.info(" from db:"+pwd);
			logger.info("Encrypted Password:"+CommonServiceDao.genaratePassword(input));
			logger.info("userid::"+userid);
			userid=explodedsessionstring[0];
			logger.info("after assigned userid::"+userid);

			if(input.equals(pwd))
			{

				requestJSON=new org.json.JSONObject();
				requestJSON.put("mobile", userid); //mobile number
				requestJSON.put("channel", "USSD");
				requestJSON.put("accountno", Walletservicemanager.getcustomerwalletacc(requestparams.getString(REQUEST_KEY_MSISDN), "USSD"));
				resp=ServiceRequestClient.getwalletbal(requestJSON);

				if(resp!=null && "00".equals(resp.getString("respsode")))
				{
					org.json.JSONObject respc = resp.getJSONObject("data");
					
					Double totalbal=respc.getDouble("availableBalance");
					
					org.json.JSONObject accountdata=respc.getJSONObject("virtualAccount");
					
					
						sb.append(accountdata.getString("accountNumber")+ "-" +totalbal+"NGN").append(NEXT_LINE);
					
					response = "Your MoneyX Wallet Balances"+NEXT_LINE+sb.toString();

					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					toReturn(toreturn, response, END, "END", "-", sessionstring);


				}
				else
				{
					response = resp.getString("respmsg");

					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData }, PIPE_DELIMITER);

					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}
			}
			else
			{
				int count = new Integer(getInvalidCOunt(storeData));
				count=count+1;
				logger.debug("Invalid Count ["+count+"]");
				if(count>=3)
				{
					storeData =storeInput(storeData, "INV_INPUT", "0");
					response = StringEscapeUtils.unescapeJava(promptsmap.get("INVALID_INPUT_EXCEEDED_PIN"));
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}
				else
				{
					storeData =storeInput(explodedsessionstring[explodedsessionstring.length-1], "INV_INPUT", String.valueOf(count));
					response = StringEscapeUtils.unescapeJava(promptsmap
							.get("INVALID_PIN"))+NEXT_LINE+"Enter PIN"+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5], storeData },PIPE_DELIMITER); 
					toReturn(toreturn, response, CONTINUE, WALLET_BALANCE, "GET_BALANCE", sessionstring);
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
}
