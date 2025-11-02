package com.pscs.moneyx.clickatel.shortcode;

import java.util.Hashtable;

import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.datacapture.ShortcodeDataCapture;
import com.pscs.ussd.shortcode.serviceprocessors.ShortcodeActiveDeactive;
import com.pscs.ussd.shortcode.serviceprocessors.ShortcodeDefaultResponce;
import com.pscs.ussd.shortcode.serviceprocessors.ShortcodeDesirePin;
import com.pscs.ussd.shortcode.serviceprocessors.ShortcodechannelActiveDeactive;
import com.pscs.ussd.shortcode.serviceprocessors.ShortcodegetAccounts;
import com.pscs.ussd.shortcode.serviceprocessors.Shortcodestorebvndetails;
public class ShortCodeRouter extends ShortCodeProcessor{

	static org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(ShortCodeRouter.class);
	
	public static JSONObject call(JSONObject request,Hashtable<String, String> promptsmap, String sessionstring)
	{
		JSONObject response=null;
		try {
			logger.debug("[ShortCodeRouter][request] ["+request+"]");
		String serviceCode = request.getString("scode");
		
		switch (serviceCode) {
		
		case "REG-ACOPEN":
		{
			logger.debug("[ShortCodeRouter][request][GET_WALLET_CUSTOMER_VERIFY][REQUEST] ["+request+"]");
//			response = new JSONObject(walletselfRegistration.varifyAccountName(request, promptsmap, sessionstring));
			logger.debug("[ShortCodeRouter][response][GET_WALLET_CUSTOMER_VERIFY][RESPONCE] ["+response+"]");
		}
		break;
		
		case "CRE-NEW-PIN":
		{
			logger.debug("[ShortCodeRouter][request][CRE-NEW-PIN] [REQUEST] ["+request+"]");
			response = new JSONObject(ShortcodeDesirePin.EnterDesirepin(request, promptsmap, sessionstring));
			logger.debug("[ShortCodeRouter][response][CRE-NEW-PIN][RESPONCE] ["+response+"]");
		}
		break;
		case "GET_ACCOUNT":
		{
			logger.debug("[ShortCodeRouter][request][GET_ACCOUNT][REQUEST] ["+request+"]");
			response = new JSONObject(ShortcodegetAccounts.getAccounts(request, promptsmap, sessionstring));
			logger.debug("[ShortCodeRouter][response][GET_ACCOUNT][RESPONCE] ["+response+"]");
		}
		break;
		
		
		
		case "USSD-ACTIVE-DEACTIVE":
		{
			logger.debug("[ShortCodeRouter][request][Ussd Channel Active-deactive] [REQUEST] ["+request+"]");
			response = new JSONObject(ShortcodechannelActiveDeactive.validatestatus(request, promptsmap, sessionstring));
			logger.debug("[ShortCodeRouter][response][Ussd Channel Active-deactive][RESPONCE] ["+response+"]");
		}
		break;
		
		
		
		case "STORE-BVN-DET":
		{
			logger.debug("[ShortCodeRouter][request][store-bvn-details] [REQUEST] ["+request+"]");
			response = new JSONObject(Shortcodestorebvndetails.storeBvnDetails(request, promptsmap, sessionstring));
			logger.debug("[ShortCodeRouter][response]store-bvn-details][RESPONCE] ["+response+"]");
		}
		break;
		
	
		case "CARD-ACTIVE-DEACTIVE":
		{
			logger.debug("[ShortCodeRouter][request][Debit-card-active-de-active] [REQUEST] ["+request+"]");
			response = new JSONObject(ShortcodeActiveDeactive.selectTypeofTransaction(request, promptsmap, sessionstring));
			logger.debug("[ShortCodeRouter][response][Debit-card-active-de-active][RESPONCE] ["+response+"]");
		}
		break;
	
		case "DATA-CAPTURE":
		{
		//response = fundTransferUnion(request);
			logger.debug("[ShortCodeRouter][request][datacapture][REQUEST] ["+request+"]");
			response = new JSONObject(ShortcodeDataCapture.verifyData(request, promptsmap, sessionstring));
			logger.debug("[ShortCodeRouter][response][datacapture][RESPONCE] ["+response+"]");
		}
		break;
		
		
	
		

		default:
			
			logger.debug("[ShortCodeRouter][request][DEFAULT_REQUEST] [REQUEST] ["+request+"]");
			response = new JSONObject(ShortcodeDefaultResponce.defaultResponse(request, promptsmap, sessionstring));
			logger.debug("[ShortCodeRouter][response][DEFAULT_RESPONCE] [RESPONCE] ["+response+"]");
			break;
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}
	
}
