package com.pscs.ussd.serviceprocessors;

import java.util.Hashtable;
import java.util.ResourceBundle;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.clickatel.bean.DSADetails;
import com.pscs.moneyx.clickatel.processor.SessionManger;
import com.pscs.ussd.util.CommonServiceDao;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.Utilities;

public class DSAUpdateRelationManager  extends Utilities implements CoreConstants  {
	org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(DSAUpdateRelationManager.class);

	public Hashtable<String, String> getRMDetails(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String dsaservice = requestparams.getString(REQUEST_KEY_INPUT);

			logger.debug("Input ["+dsaservice+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "DSA_SERV", dsaservice);

			toreturn = new Hashtable<>();
			if(!isMenuCode09(dsaservice))
			{
				DSADetails details =SessionManger.getDSADetails(requestparams.getString(REQUEST_KEY_MSISDN));

				// Get RM Details 

				StringBuilder sb = new StringBuilder(500);
				sb.append(promptsmap.get("DSA_RM_DETAILS")).append(NEXT_LINE).append(details.getRmCode()).append(NEXT_LINE).append(NEXT_LINE);
				sb.append(StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT")));

				response = StringEscapeUtils.unescapeJava(sb.toString());

				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response, explodedsessionstring[3],
						explodedsessionstring[4], explodedsessionstring[5],storeData }, PIPE_DELIMITER);


				toReturn(toreturn, response, CONTINUE, UPRMCODE, "NEWRMCODE", sessionstring);
			}
			else
			{
				if("0".equals(dsaservice))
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
	public Hashtable<String, String> enterNewRMCode(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String dsaservice = requestparams.getString(REQUEST_KEY_INPUT);

			logger.debug("Input ["+dsaservice+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1], "RM_CONF", dsaservice);

			toreturn = new Hashtable<>();
			if(!isMenuCode09(dsaservice))
			{

				// Get RM Details 

				StringBuilder sb = new StringBuilder(500);
				sb.append(promptsmap.get("DSA_ENTER_RM_CODE")).append(NEXT_LINE);
				sb.append(StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT")));

				response = StringEscapeUtils.unescapeJava(sb.toString());

				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response, explodedsessionstring[3],
						explodedsessionstring[4], explodedsessionstring[5],storeData }, PIPE_DELIMITER);


				toReturn(toreturn, response, CONTINUE, UPRMCODE, "CONFRMDETAILS", sessionstring);
			}
			else
			{
				if("0".equals(dsaservice))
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
	public Hashtable<String, String> confirmNewRMDetails(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String dsaservice = requestparams.getString(REQUEST_KEY_INPUT);

			logger.debug("Input ["+dsaservice+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1], "RM_CODE", dsaservice);

			// Get New RM Details.

			toreturn = new Hashtable<>();
			if(!isMenuCode09(dsaservice))
			{

				// Get RM Details 
				DSADetails details =SessionManger.getDSADetails(requestparams.getString(REQUEST_KEY_MSISDN));


				StringBuilder sb = new StringBuilder(500);
				sb.append(promptsmap.get("DSA_CONF_RM_DETAILS")).append(NEXT_LINE).append(details.getRmCode()).append(NEXT_LINE).append(NEXT_LINE);
				sb.append(StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT")));


				response = StringEscapeUtils.unescapeJava(sb.toString());

				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response, explodedsessionstring[3],
						explodedsessionstring[4], explodedsessionstring[5],storeData }, PIPE_DELIMITER);


				toReturn(toreturn, response, CONTINUE, UPRMCODE, "ENTERDSAPIN", sessionstring);
			}
			else
			{
				if("0".equals(dsaservice))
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
	public Hashtable<String, String> enterDSAPin(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String dsaservice = requestparams.getString(REQUEST_KEY_INPUT);

			logger.debug("Input ["+dsaservice+"]");
			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1], "NEW_RM_CONF", dsaservice);

			toreturn = new Hashtable<>();
			if(!isMenuCode09(dsaservice))
			{

				// Get RM Details 

				StringBuilder sb = new StringBuilder(500);
				sb.append(promptsmap.get("DSA_ENTER_PIN")).append(NEXT_LINE);
				sb.append(StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT")));

				response = StringEscapeUtils.unescapeJava(sb.toString());

				sessionstring = StringUtils.join(new String[] {
						explodedsessionstring[0], explodedsessionstring[1],
						response, explodedsessionstring[3],
						explodedsessionstring[4], explodedsessionstring[5],storeData }, PIPE_DELIMITER);


				toReturn(toreturn, response, CONTINUE, UPRMCODE, "RMCODEFINAL", sessionstring);
			}
			else
			{
				if("0".equals(dsaservice))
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
	public Hashtable<String, String> rmCodeFinal(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			ResourceBundle bundle) {
		String response = null;
		Hashtable<String, String> toreturn = null;

		try {
			String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
			String dsaservice = requestparams.getString(REQUEST_KEY_INPUT);

			logger.debug("Input ["+dsaservice+"]");

			String storeData = storeInput(explodedsessionstring[explodedsessionstring.length-1], "DSA_PIN", dsaservice);
			toreturn = new Hashtable<>();
			if(!isMenuCode09(dsaservice))
			{
				String pwd = SessionManger.getDSAPin(requestparams.getString(REQUEST_KEY_MSISDN));

				if(isValidDSAPin(dsaservice) && CommonServiceDao.genaratePassword(dsaservice).equals(pwd)){
					if(SessionManger.updateRMCode(getJsonData(storeData, "RM_CODE"), requestparams.getString(REQUEST_KEY_MSISDN)))
					{
						StringBuilder sb = new StringBuilder(500);
						sb.append(promptsmap.get("DSA_RM_CHANGED")).append(NEXT_LINE);

						response = StringEscapeUtils.unescapeJava(sb.toString());

						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5],storeData }, PIPE_DELIMITER);


						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
					else
					{
						StringBuilder sb = new StringBuilder(500);
						sb.append("RM Changed Failed.").append(NEXT_LINE);


						response = StringEscapeUtils.unescapeJava(sb.toString());

						sessionstring = StringUtils.join(new String[] {
								explodedsessionstring[0], explodedsessionstring[1],
								response, explodedsessionstring[3],
								explodedsessionstring[4], explodedsessionstring[5],storeData }, PIPE_DELIMITER);


						toReturn(toreturn, response, END, "END", "-", sessionstring);
					}
				}
				else
				{
					StringBuilder sb = new StringBuilder(500);
					sb.append("InValid Pin").append(NEXT_LINE).append(promptsmap.get("DSA_ENTER_PIN")).append(NEXT_LINE);
					sb.append(StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT")));

					response = StringEscapeUtils.unescapeJava(sb.toString());

					sessionstring = StringUtils.join(new String[] {
							explodedsessionstring[0], explodedsessionstring[1],
							response, explodedsessionstring[3],
							explodedsessionstring[4], explodedsessionstring[5],storeData }, PIPE_DELIMITER);


					toReturn(toreturn, response, CONTINUE, UPRMCODE, "ENTERDSAPIN", sessionstring);
				}

			}
			else
			{
				if("0".equals(dsaservice))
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
