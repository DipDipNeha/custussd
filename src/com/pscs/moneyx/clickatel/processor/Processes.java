package com.pscs.moneyx.clickatel.processor;

import java.util.Hashtable;
import java.util.Map;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.clickatel.bean.ResponseBean;
import com.pscs.ussd.router.Init;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.xml.utils.ClickaTelResponseGenerator;
import com.pscs.xml.utils.Constants;
import com.pscs.xml.utils.GetRequestConverter;
import com.pscs.xml.utils.SimpleXMLParser;

public class Processes extends SessionFeeShortCode implements Constants, CoreConstants {
	static Logger logger = Logger.getLogger(Processes.class);
	String status = null;

	public static String call(String request, Hashtable<String, String> promptsmap, ResourceBundle configBundle) {
		String response = DEFAULT_RESPONSE;
		String response1 = DEFAULT_RESPONSE1;
		// String str="2348028999295,2348088888468,2348082702825";
		try {
//		logger.debug("Request [" + request + "]");
			Map<String, String> requestMap = SimpleXMLParser.parseXML(request);

			JSONObject requestparams = new JSONObject();

			requestparams.put(REQUEST_KEY_MSISDN, requestMap.get("msisdn"));
			/*
			 * if(str.indexOf(requestMap.get("msisdn"))>=0) {
			 * 
			 * } else { return response1; }
			 */

			requestparams.put(REQUEST_KEY_SESSIONID, requestMap.get("sessionid"));
			requestparams.put(REQUEST_KEY_SHORTCODE, requestMap.get("msg"));

			requestparams.put(REQUEST_KEY_MNOID, "OPID" + requestMap.get("network"));
			requestparams.put(REQUEST_KEY_INPUT, requestMap.get("msg"));
			requestparams.put(REQUEST_KEY_TYPE, requestMap.get("type"));
			// requestparams.put(REQUEST_KEY_NEW_SESSION, true);
			ResponseBean responseBean = null;
			logger.debug("befor diversion::::");
			// if(!"OPID4".equals(requestparams.getString(REQUEST_KEY_MNOID)))
			org.json.JSONObject sessionfeeresponse = new org.json.JSONObject();
			{

				logger.debug("Normal flow");
				Init initializeobj = new Init(requestparams, promptsmap, configBundle, CLICKATEL_AGREGATOR);

				response = initializeobj.getResponse();

			}

			if (response != null) {
				/** split response as message|sessionid|sessionstate|mobilenumber **/
				String responsesplit[] = response.split(PIPE_DELIMITER_ESCAPED);

				responseBean = getUSSDResponse(responsesplit, CLICKATEL_AGREGATOR);
				response = ClickaTelResponseGenerator.call(responseBean);
			} else {
				response = DEFAULT_RESPONSE;
			}

			logger.debug(
					"Response [" + requestMap.get("msisdn") + "|" + requestMap.get("sessionid") + "|" + response + "]");
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return response;
	}

	public String call(Map<String, String[]> request, Hashtable<String, String> promptsmap,
			ResourceBundle configBundle) {
		String response = DEFAULT_RESPONSE;

		try {

			Map<String, String> requestMap = GetRequestConverter.parse(request);

			String msisdn = null, sessionid = null, network = null, msg = null;

			JSONObject requestparams = new JSONObject();

			requestparams.put(REQUEST_KEY_MSISDN, requestMap.get(msisdn));
			requestparams.put(REQUEST_KEY_SESSIONID, requestMap.get(sessionid));
			requestparams.put(REQUEST_KEY_SHORTCODE, requestMap.get(msg));

			requestparams.put(REQUEST_KEY_MNOID, "OPID" + requestMap.get(network));
			requestparams.put(REQUEST_KEY_INPUT, requestMap.get(msg));

			Init initializeobj = new Init(requestparams, promptsmap, configBundle, CLICKATEL_AGREGATOR);

			response = initializeobj.getResponse();
			/** split response as message|sessionid|sessionstate|mobilenumber **/
			String responsesplit[] = response.split(PIPE_DELIMITER_ESCAPED);

			ResponseBean responseBean = getUSSDResponse(responsesplit, CLICKATEL_AGREGATOR);
			if (null == responseBean) {
				response = DEFAULT_RESPONSE;
			}
			response = ClickaTelResponseGenerator.call(responseBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public String callVas2Net(Map<String, String[]> request, Hashtable<String, String> promptsmap,
			ResourceBundle configBundle) {
		String response = DEFAULT_RESPONSE;

		try {

			Map<String, String> requestMap = GetRequestConverter.parse(request);

			JSONObject requestparams = new JSONObject();

			requestparams.put(REQUEST_KEY_MSISDN, requestMap.get(REQUEST_KEY_MSISDN));
			requestparams.put(REQUEST_KEY_SESSIONID, requestMap.get(REQUEST_KEY_SESSIONID));
			requestparams.put(REQUEST_KEY_SHORTCODE, requestMap.get(REQUEST_KEY_USER_DATA));

			requestparams.put(REQUEST_KEY_MNOID, "OPID1"); // TODO: it has to modify
			requestparams.put(REQUEST_KEY_INPUT, requestMap.get(REQUEST_KEY_USER_DATA));
//			logger.debug(requestMap);
			logger.debug(REQUEST_KEY_ENDO_OF_SESSION + "=" + requestMap.get(REQUEST_KEY_ENDO_OF_SESSION));
			// requestparams.put(REQUEST_KEY_ENDO_OF_SESSION,
			// requestMap.get(REQUEST_KEY_ENDO_OF_SESSION));
			requestparams.put(REQUEST_KEY_ENDO_OF_SESSION, false);

			Init initializeobj = new Init(requestparams, promptsmap, configBundle, VAS2NET_AGREGATOR);

			response = initializeobj.getResponse();
			/** split response as message|sessionid|sessionstate|mobilenumber **/
			String responsesplit[] = response.split(PIPE_DELIMITER_ESCAPED);

			ResponseBean responseBean = getUSSDResponse(responsesplit, VAS2NET_AGREGATOR);
			if (null == responseBean) {
				response = DEFAULT_RESPONSE_VAS2NET;
			}
			response = Vas2NetResponseGenerator.call(responseBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public static ResponseBean staticResponse(Map<String, String> requestMap) {
		ResponseBean responseBean = new ResponseBean();
		responseBean.setMsg("Received : " + requestMap.get(MESSAGE));
		responseBean.setType("Recieved : " + requestMap.get(TYPE));

		return responseBean;
	}

	public static ResponseBean getUSSDResponse(String responsesplit[], String aggregator) {
		ResponseBean responseBean = new ResponseBean();
		if (CLICKATEL_AGREGATOR.equals(aggregator)) {
			responseBean.setMsg(responsesplit[0]);
			String key = responsesplit[2];
			String val = "end";
			switch (key) {
			case "continue": {
				val = "2";
			}
				break;
			case "end": {
				val = "3";
			}
				break;
			case "route": {
				val = "5";
			}
				break;
			default:
				break;
			}
			responseBean.setType(val);
		} else {
			responseBean.setUserdata(responsesplit[0]);
			responseBean.setEndofsession((responsesplit[2].equals("continue")) ? "false" : "true");
			responseBean.setMsisdn(responsesplit[3]);
		}

		return responseBean;
	}

	public static void main(String args[]) {
		// requestparams.put(REQUEST_KEY_MSISDN, requestMap.get("msisdn"));
		String msdn = "2348028999295";
		String str = "2348028999295,2348088888468,2348082702825";
		if (str.indexOf(msdn) >= 0) {
			System.out.println("success");
		} else {
			// return response1;
			System.out.println("fail");
		}
	}

	public static String getSessionfeeFailedResponse(org.json.JSONObject jsonObject, JSONObject requestparams) {
		try {
			Hashtable<String, String> toreturn = new Hashtable<>();
			toreturn.put(RESPONSE_KEY_MESSAGE, jsonObject.getString("respdesc"));
			toreturn.put(RESPONSE_KEY_STATUS, "END");
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "END");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "-");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, "");

			StringBuilder resp = new StringBuilder();
			resp.append(toreturn.get(CoreConstants.RESPONSE_KEY_MESSAGE)).append("|");
			resp.append(requestparams.getString(CoreConstants.REQUEST_KEY_SESSIONID)).append("|");
			resp.append(toreturn.get(CoreConstants.RESPONSE_KEY_STATUS)).append("|");
			resp.append(toreturn.get(CoreConstants.REQUEST_KEY_MSISDN)).append("|");

			return resp.toString();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static boolean isCharegedShortcode(String input) {

		boolean flag = true;
		try {
			String sinput = input.substring(0, (BASE_CODE.length() + getSubCode(input).length() + 1));

			if (SessionFeeShortCode.list.contains(sinput)) {
				flag = true;
			} else {
				flag = false;
			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
		}
		return flag;

	}

	private static String getSubCode(String code) {

		String rCode = code.substring(BASE_CODE.length());
		String aCode = rCode.substring(0, rCode.indexOf(ASTERISK) > 0 ? rCode.indexOf(ASTERISK) : rCode.indexOf(HASH));

		return aCode;
	}
}
