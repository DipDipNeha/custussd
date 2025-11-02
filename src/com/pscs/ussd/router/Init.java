package com.pscs.ussd.router;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Hashtable;
import java.util.Map;
import java.util.Random;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.SessionManger;
import com.pscs.moneyx.clickatel.shortcode.ShortCodeUtilities;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.Utilities;

public class Init extends Utilities{

	Map<String, String> dbresultset = null;
	Hashtable<String, String> result = null;
	JSONObject requestparams = null;
	String status = null;
	Logger logger = Logger.getLogger(Init.class);

	public Init(JSONObject requestparams, Hashtable<String, String> promptsmap, ResourceBundle configBundle, String aggregator) {
		String sessionstring = null;
		boolean hassession = false;
		String msisdn_pre = null;
		try {
			this.requestparams = requestparams;
			msisdn_pre = requestparams.getString(CoreConstants.REQUEST_KEY_MSISDN) + "|";
			logger.debug("Request :"+requestparams.toString());
			
			logger.debug("Request Aggregator ["+aggregator+"]");
			if(CLICKATEL_AGREGATOR.equals(aggregator) || TEST_SIMULATOR.equals(aggregator))
			{
				if(!"3".equals(requestparams.getString(CoreConstants.REQUEST_KEY_TYPE)) && !"4".equals(requestparams.getString(CoreConstants.REQUEST_KEY_TYPE)))
				{
					String shortCode="N";
					if(ShortCodeUtilities.isValidShortCode(requestparams.getString(REQUEST_KEY_INPUT), requestparams.getString(CoreConstants.REQUEST_KEY_TYPE)))
					{
						shortCode="Y";
					}
					requestparams.put(SHORTCODE_FLAG, shortCode);
					dbresultset = SessionManger.getUSSDSession(requestparams);
					logger.debug("dbresultset "+dbresultset);
					
					logger.debug("is Continue Or OldSession Hit ["+isContinueOrOldSession()+"]");
					String dailCodes =configBundle.getString("ussd.dail.code");
					logger.debug("Dail Codes ["+dailCodes+"]");
					requestparams.put(REQUEST_KEY_NEW_SESSION, new Boolean(dbresultset.get("REQUEST_KEY_NEW_SESSION")));
					{
						if (dbresultset.get("obtained").equals("1")) {
							sessionstring = dbresultset.get(CoreConstants.RESPONSE_KEY_SESSIONSTRING);
							hassession = true;
							logger.info(msisdn_pre + "Session ID:"
									+ requestparams.getString(CoreConstants.REQUEST_KEY_SESSIONID) + " exists");

						} else {
							hassession = false;
							logger.info(msisdn_pre + "Session ID:"
									+ requestparams.getString(CoreConstants.REQUEST_KEY_SESSIONID)
									+ " does not exist. Creating");
						}
						logger.debug("Before "+CoreConstants.RESPONSE_KEY_NEXTPAGE+" ["+dbresultset.get(CoreConstants.RESPONSE_KEY_NEXTPAGE)+"]");
						logger.debug("Before "+CoreConstants.RESPONSE_KEY_NEXTSERVICE+" :"+dbresultset.get(CoreConstants.RESPONSE_KEY_NEXTSERVICE)+"]");
						ServiceRouter prompts = new ServiceRouter(requestparams,
								promptsmap, sessionstring, dbresultset.get(CoreConstants.RESPONSE_KEY_NEXTPAGE),
								dbresultset.get(CoreConstants.RESPONSE_KEY_NEXTSERVICE), configBundle,
								hassession,aggregator);
						result = prompts.getResponse();
						logger.debug("Response @init :"+result.toString());
						status = result.get(CoreConstants.RESPONSE_KEY_STATUS);
						if(isContinueOrOldSession() && "1".equals(requestparams.getString(CoreConstants.REQUEST_KEY_TYPE)) && isDailCode(dailCodes, requestparams.getString(CoreConstants.REQUEST_KEY_INPUT)))
						{
							logger.debug("Do Not Entertain.. Disconnected Type ["+requestparams.getString(CoreConstants.REQUEST_KEY_TYPE)+"] Continued session ["+isContinueOrOldSession()+"] Dailer Code ["+isDailCode(dailCodes, requestparams.getString(CoreConstants.REQUEST_KEY_INPUT))+"]");
							/*SessionManger.UpdateSession(requestparams.getString(CoreConstants.REQUEST_KEY_MSISDN),
									requestparams.getString(CoreConstants.REQUEST_KEY_SESSIONID),
									null, CoreConstants.END,
									null, null,true,"working-oldsession");*/
						}
						else
						{
							SessionManger.UpdateSession(requestparams.getString(CoreConstants.REQUEST_KEY_MSISDN),
									requestparams.getString(CoreConstants.REQUEST_KEY_SESSIONID),
									result.get(CoreConstants.RESPONSE_KEY_SESSIONSTRING), status,
									result.get(CoreConstants.RESPONSE_KEY_NEXTPAGE), result.get(CoreConstants.RESPONSE_KEY_NEXTSERVICE),false,null);
							logger.debug("After "+CoreConstants.RESPONSE_KEY_NEXTPAGE+" ["+result.get(CoreConstants.RESPONSE_KEY_NEXTPAGE)+"]");
							logger.debug("After  "+CoreConstants.RESPONSE_KEY_NEXTSERVICE+" :"+result.get(CoreConstants.RESPONSE_KEY_NEXTSERVICE)+"]");
							logger.debug("After  "+CoreConstants.RESPONSE_KEY_SESSIONSTRING+" :"+result.get(CoreConstants.RESPONSE_KEY_SESSIONSTRING)+"]");
						}
						

					}
					
				}
				else
				{
					logger.debug("Disconnected Type ["+requestparams.getString(CoreConstants.REQUEST_KEY_TYPE)+"]");
					/*if("3".equals(requestparams.getString(CoreConstants.REQUEST_KEY_TYPE)))
					{
						SessionManger.UpdateSession(requestparams.getString(CoreConstants.REQUEST_KEY_MSISDN),
								requestparams.getString(CoreConstants.REQUEST_KEY_SESSIONID),
								null, CoreConstants.END,
								null, null,true,"user-disconnects");
					}
					else*/
					{
						SessionManger.UpdateSession(requestparams.getString(CoreConstants.REQUEST_KEY_MSISDN),
								requestparams.getString(CoreConstants.REQUEST_KEY_SESSIONID),
								null, CoreConstants.CONTINUE,
								null, null,true,"session-out");
					}

				}
				
			}
			else
			{
				if("false".equals(requestparams.getString(CoreConstants.REQUEST_KEY_ENDO_OF_SESSION)))
				{

					dbresultset = SessionManger.getUSSDSession(requestparams);
					logger.debug("dbresultset "+dbresultset);
					
					logger.debug("is Continue Or OldSession Hit ["+isContinueOrOldSession()+"]");
					requestparams.put(REQUEST_KEY_NEW_SESSION, new Boolean(dbresultset.get("REQUEST_KEY_NEW_SESSION")));
					{
						if (dbresultset.get("obtained").equals("1")) {
							sessionstring = dbresultset.get(CoreConstants.RESPONSE_KEY_SESSIONSTRING);
							hassession = true;
							logger.info(msisdn_pre + "Session ID:"
									+ requestparams.getString(CoreConstants.REQUEST_KEY_SESSIONID) + " exists");

						} else {
							hassession = false;
							logger.info(msisdn_pre + "Session ID:"
									+ requestparams.getString(CoreConstants.REQUEST_KEY_SESSIONID)
									+ " does not exist. Creating");
						}
						logger.debug("Before "+CoreConstants.RESPONSE_KEY_NEXTPAGE+" ["+dbresultset.get(CoreConstants.RESPONSE_KEY_NEXTPAGE)+"]");
						logger.debug("Before "+CoreConstants.RESPONSE_KEY_NEXTSERVICE+" :"+dbresultset.get(CoreConstants.RESPONSE_KEY_NEXTSERVICE)+"]");
						ServiceRouter prompts = new ServiceRouter(requestparams,
								promptsmap, sessionstring, dbresultset.get(CoreConstants.RESPONSE_KEY_NEXTPAGE),
								dbresultset.get(CoreConstants.RESPONSE_KEY_NEXTSERVICE), configBundle,
								hassession, aggregator);
						result = prompts.getResponse();
						logger.debug("Response @init :"+result.toString());
						status = result.get(CoreConstants.RESPONSE_KEY_STATUS);
						if(isContinueOrOldSession())
						{
							logger.debug("VAS2NET Do Not Entertain.. Disconnected Type ["+requestparams.getString(CoreConstants.REQUEST_KEY_ENDO_OF_SESSION)+"] Continued session ["+isContinueOrOldSession()+"]");
							/*SessionManger.UpdateSession(requestparams.getString(CoreConstants.REQUEST_KEY_MSISDN),
									requestparams.getString(CoreConstants.REQUEST_KEY_SESSIONID),
									null, CoreConstants.END,
									null, null,true,"working-oldsession");*/
						}
						else
						{
							SessionManger.UpdateSession(requestparams.getString(CoreConstants.REQUEST_KEY_MSISDN),
									requestparams.getString(CoreConstants.REQUEST_KEY_SESSIONID),
									result.get(CoreConstants.RESPONSE_KEY_SESSIONSTRING), status,
									result.get(CoreConstants.RESPONSE_KEY_NEXTPAGE), result.get(CoreConstants.RESPONSE_KEY_NEXTSERVICE),false,null);
							logger.debug("After "+CoreConstants.RESPONSE_KEY_NEXTPAGE+" ["+result.get(CoreConstants.RESPONSE_KEY_NEXTPAGE)+"]");
							logger.debug("After  "+CoreConstants.RESPONSE_KEY_NEXTSERVICE+" :"+result.get(CoreConstants.RESPONSE_KEY_NEXTSERVICE)+"]");
							logger.debug("After  "+CoreConstants.RESPONSE_KEY_SESSIONSTRING+" :"+result.get(CoreConstants.RESPONSE_KEY_SESSIONSTRING)+"]");
						}
						

					}
					
				
				}
				else
				{
					SessionManger.UpdateSession(requestparams.getString(CoreConstants.REQUEST_KEY_MSISDN),
							requestparams.getString(CoreConstants.REQUEST_KEY_SESSIONID),
							null, CoreConstants.CONTINUE,
							null, null,true,"session-out");
				}
			}
			

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
		}

	}

	public String getResponse() {
		/** split response as message|sessionid|sessionstate|mobilenumber **/
		try {
			if(this.result != null)
			{
			StringBuilder resp = new StringBuilder();
			resp.append(this.result.get(CoreConstants.RESPONSE_KEY_MESSAGE)).append("|");
			resp.append(this.requestparams.getString(CoreConstants.REQUEST_KEY_SESSIONID)).append("|");
			resp.append(this.result.get(CoreConstants.RESPONSE_KEY_STATUS)).append("|");
			resp.append(this.requestparams.get(CoreConstants.REQUEST_KEY_MSISDN)).append("|");
			
			//System.out.println(resp);
			
			this.result.clear();
			this.result=null;
		
			return resp.toString();
			}
			
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return null;
	}

	@SuppressWarnings("null")
	public long randomUniqueSessionID() {
		SimpleDateFormat outformat = new SimpleDateFormat("yyddMMHmmss");
		String refID = null;

		try {
			String year = outformat.format(new Date());

			Random rnd = new Random();
			int n = 1000 + rnd.nextInt(9000);
			refID = year + n;
			Long refidint = Long.parseLong(refID);

			return refidint;

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return (Long) null;
	}

	private boolean isContinueOrOldSession()
	{
		boolean bool =false;

		if(dbresultset != null && dbresultset.get("obtained").equals("1"))
		{
			bool = true;
		}

		return bool;
	}
}
