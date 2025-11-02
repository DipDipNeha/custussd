package com.pscs.moneyx.datacapture;

import java.util.Hashtable;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.SessionManger;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.UssdTelcoSessionFees;
import com.pscs.ussd.util.Utilities;

public class ShortcodeDataCapture extends Utilities implements CoreConstants  {
	static org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(ShortcodeDataCapture.class);

	public static Hashtable<String, String> verifyData(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring) {
		String response = null;
		Hashtable<String, String> toreturn = null;
		try {
			logger.debug("sessionstring:::::::::::::"+sessionstring);
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String input = requestparams.getString(REQUEST_KEY_INPUT);

			logger.debug("Input [ShortcodeDataCapture][verifyData]["+input+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "CUST_SERV", input);
			storeData = storeInput(storeData, "CUST_SERV", getExistValue(storeData, "CUST_SERV", requestparams.getBoolean(REQUEST_KEY_NEW_SESSION)));
			toreturn = new Hashtable<>();
			int len =0;
			StringBuilder sb  = new StringBuilder();
			if (requestparams.has("accountno") && requestparams.has("branchcode")) 
			{
				logger.debug("requestparams: bank ac:"+requestparams.getString("accountno")+" "+requestparams.getString("branchcode"));//amount
				storeData =storeInput(storeData, "ACC_NO", requestparams.getString("accountno"));
				storeData =storeInput(storeData, "BRANCH_CODE", requestparams.getString("branchcode"));
				System.out.println("check===ACC"+requestparams.getString("accountno")+" "+requestparams.getString("branchcode"));
				org.json.JSONObject request=new org.json.JSONObject();
				request.put("accountno", getJsonData(storeData, "ACC_NO"));
				request.put("branchcode", getJsonData(storeData, "BRANCH_CODE"));
				System.out.println("ACC num:"+getJsonData(storeData, "ACC_NO"));
				String custcode=DataCapturedetails.getCustomercode(getJsonData(storeData, "ACC_NO"));
				System.out.println("getcustcode------->"+custcode);
				org.json.JSONObject branchname=DataCapturedetails.getBranchName(getJsonData(storeData, "BRANCH_CODE"));
				System.out.println("branchnameeeee"+branchname);
				if(branchname!=null && "00".equals(branchname.get("respcode")))
				{
					String branch=branchname.getString("branchname");
					storeData=storeInput(storeData, "BRANCHNAME", branch);
					storeData=storeInput(storeData, "CUSTOMERCODE", custcode);
					org.json.JSONObject resp=DataCapturedetails.isvalidateRegisterthisMonth(getJsonData(storeData, "ACC_NO"),getJsonData(storeData, "CUSTOMERCODE"));
					System.out.println("cehck--->"+resp);
					if(resp!=null && "00".equals(resp.getString("respcode")))
					{
						String customername=resp.getString("custname");
						storeData=storeInput(storeData, "ACC_NAME", customername);
						response = customername+NEXT_LINE+"Is A/c Name Correct?"+NEXT_LINE+"1.Yes"+NEXT_LINE+"2.No";
						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response,storeData }, PIPE_DELIMITER);
						System.out.println("response------->"+response);

						toReturn(toreturn, response, CONTINUE, DATA_CAPTURE, "STAFFID", sessionstring);

					}
					else
					{
						response = resp.getString("respdesc");

						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response,storeData }, PIPE_DELIMITER);

						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
				}
				else
				{
					response = "Please enter a valid Branchname!";
					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response,storeData }, PIPE_DELIMITER);

					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}
			}
			else
			{
				response = "Please Check The Correct Dail Code and Try again!";
				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response,storeData }, PIPE_DELIMITER);

				toReturn(toreturn, response, END, "END", "-", sessionstring);
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE,
					ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} 
		return toreturn;
	}

	public Hashtable<String, String> enterStaffID(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring){

		String response = null;
		Hashtable<String, String> toreturn = null;
		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			logger.debug("Input ["+input+"]");
			String storeData = explodedsessionstring[explodedsessionstring.length-1];
			storeData = updateStoreData(storeData, "SEL_OPT", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "SEL_OPT");
			System.out.println("checking boll-->"+input);
			toreturn = new Hashtable<>();
			org.json.JSONObject request=null;
			if ("1".equals(input) || "2".equals(input)) {

				if ("1".equals(input)) 
				{
					storeData =storeInput(storeData, "INV_INPUT", "0");
					storeData=storeInput(storeData, "RMCODE", getJsonData(storeData, "BRANCH_CODE")+"-"+getJsonData(storeData, "BRANCHNAME"));
					System.out.println("storedata!!!!!!!"+storeData);
					response =StringEscapeUtils.unescapeJava(promptsmap.get("STAFF_ID"));
					sessionstring = StringUtils.join(new String[] {	explodedsessionstring[0], explodedsessionstring[1],
							response,storeData }, PIPE_DELIMITER);
					toReturn(toreturn, response, CONTINUE, DATA_CAPTURE, "FINALSCRN", sessionstring);
				}
				else  if("2".equals(input)) 
				{
					response = StringEscapeUtils.unescapeJava(promptsmap
							.get("LOGOUT_MESSAGE"))+NEXT_LINE;

					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, storeData }, PIPE_DELIMITER);
					toReturn(toreturn, response, END, "END", "-", sessionstring);
				}
			}
			else
			{
				response = "Invalid input.Please try again";
				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response,storeData }, PIPE_DELIMITER);

				toReturn(toreturn, response, END, "END", "-", sessionstring);
			}

		}
		catch (Exception e) {
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE,
					ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		return toreturn;

	}

	public Hashtable<String, String> dataInsertScreen(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring){

		String response = null;
		Hashtable<String, String> toreturn = null;
		org.json.JSONObject request=new org.json.JSONObject();
		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			logger.debug("Input ["+input+"]");
			System.out.println("checkinput-------->"+input);
			String storeData = explodedsessionstring[explodedsessionstring.length-1];
			storeData = updateStoreData(storeData, "STAFFID", input, requestparams.getBoolean(REQUEST_KEY_NEW_SESSION));
			input = getJsonData(storeData, "STAFFID");
			System.out.println("checking boll-->"+input);
			String channel="USSD";
			toreturn = new Hashtable<>();	
			if (isGoodString(input)) 
			{
				storeData =storeInput(storeData, "INV_INPUT", "0");
				String introducer = getJsonData(storeData, "STAFFID");
				System.out.println("introducer----->"+introducer);
				boolean insertdata=DataCapturedetails.insertRMcode(getJsonData(storeData, "CUSTOMERCODE"), getJsonData(storeData, "RMCODE"), requestparams.getString(REQUEST_KEY_MSISDN),introducer,channel);
				System.out.println("datainsert into-------->"+insertdata);
				response ="Data Capture successful";
				sessionstring = StringUtils.join(new String[] {	explodedsessionstring[0], explodedsessionstring[1],
						response,storeData }, PIPE_DELIMITER);
				request.put("servicecode", "DATA_CAPTURE");
				request.put("channel", "USSD");
				request.put("otype", requestparams.getString(REQUEST_KEY_MNOID));
				request.put("payref", Utilities.getfundtransferPayRef());
				request.put("fromAcccountNumber", SessionManger.getacc(requestparams.getString(REQUEST_KEY_MSISDN)));
				request.put("amount", "0");
				request.put("branchCode", SessionManger.getprimaryAcBranchcode(requestparams.getString(REQUEST_KEY_MSISDN)));
				request.put("username", requestparams.getString(REQUEST_KEY_MSISDN));
				request.put("flowid", requestparams.getString(REQUEST_KEY_SESSIONID));
				request.put("description", "charging fee for Data Capture");//FORCE_DEBIT
				boolean status2 = UssdTelcoSessionFees.telcosessiofeeinsertion(request);
				
				logger.debug(requestparams.getString(REQUEST_KEY_MSISDN)+"|"+requestparams.getString(REQUEST_KEY_SESSIONID)+"||"+status2);
				toReturn(toreturn, response, END, "END", "-", sessionstring);


			}
			else
			{
				response = "Invalid input.Please try again";
				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response,storeData }, PIPE_DELIMITER);

				toReturn(toreturn, response, END, "END", "-", sessionstring);
			}

		}
		catch (Exception e) {
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE,
					ERROR_MESSAGE_GO_HOME);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		}
		return toreturn;

	}

}
