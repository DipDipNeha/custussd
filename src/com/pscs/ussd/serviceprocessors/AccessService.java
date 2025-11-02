package com.pscs.ussd.serviceprocessors;

import java.util.Hashtable;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.SessionManger;
import com.pscs.moneyx.clickatel.shortcode.ShortCodeRouter;
import com.pscs.moneyx.clickatel.shortcode.ShortCodeUtilities;
import com.pscs.ussd.db.Functions;
import com.pscs.ussd.db.mob_ussd_activities;
import com.pscs.ussd.util.AirtelDefalutICharges;
import com.pscs.ussd.util.AuditTrail;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.Customervalidation;
import com.pscs.ussd.util.MtnDefaultInsert;
import com.pscs.ussd.util.Utilities;

public class AccessService implements CoreConstants{

	Logger logger = Logger.getLogger(AccessService.class);

	public Hashtable<String, String> processService(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			String nextpage, String nextservice, String aggregator) {
		String response = null;
		Hashtable<String, String> toreturn = null;
		StringBuffer mapping = null;
		StringBuffer onemenutodisplay = null;
		JSONObject jsonobjectpack = null;
		mob_ussd_activities dao = null;
		JSONObject spresult = null;
		JSONObject jsonobject = null;
		String name = null;
		String password = null;
		String merchantid = null;
		String loginid = null;
		String accountnumber = null;
		String username = null;
		JSONArray jsonarraypack = null;
		org.json.JSONObject typeJson=null;
		String Bal=null;
		StringBuffer mapping1 = null;
		String ussdactivitystatus=null;
		org.json.JSONObject customerresp=null;
		String status=null;
		String typeofcustomer=null;
		String channelactivity=null;
		try {
			// check profile status
			toreturn = new Hashtable<>();
			dao = new mob_ussd_activities();
			String input = requestparams.getString(REQUEST_KEY_INPUT);
			String mobileNo = requestparams.getString(REQUEST_KEY_MSISDN);

			String flowType = "";
			boolean dsa =false;

			
			if("SIMULATOR".equals(aggregator))
			{
				String code =requestparams.getString(REQUEST_KEY_INPUT);
				code = code==null?"":(code.length())>0?code.substring(0,ShortCodeUtilities.BASE_CODE.length()):"";
				switch (code) {
				case "*121#":
				{
					flowType = "PSCSCUST";
				}
				break;
				

				default:
					break;
				}
			}
			logger.debug("[flowType:]"+flowType);

			if(CLICKATEL_AGREGATOR.equals(aggregator) && "1".equals(requestparams.getString(REQUEST_KEY_TYPE)))
			{
				logger.info("inside get clickatell");
				String code =requestparams.getString(REQUEST_KEY_INPUT);
				code = code==null?"":(code.length())>0?code.substring(0,ShortCodeUtilities.BASE_CODE.length()):"";
				switch (code) {
				case "*121#":
				{
					flowType = "PSCSCUST";
				}
				break;
			
				
				default:
				{
					flowType = "UNKNOWN";
				}
				break;
				}
			}

			boolean isCorrectDailCode= false;
			
			switch (flowType) {
			case "PSCSCUST":
			{
				isCorrectDailCode=true;
				customerresp=Customervalidation.IsValidCustomerformobile(mobileNo, "USSD");
				if("98".equals(customerresp.getString("respcode")))
				{
					flowType="WALLETCUSTREG";
				}
				
					
				else
				{
							
//							System.out.println(mobileNo+"|OPERATOR NAME: "+requestparams.getString(REQUEST_KEY_MNOID));
//							String oprator=requestparams.getString(REQUEST_KEY_MNOID);
//							if("OPID4".equals(oprator))
//							{
//								boolean insertstatus=MtnDefaultInsert.insertmtndefaultinsert(requestparams);
//								logger.debug("status: "+insertstatus);
//							}
//							else if("OPID3".equals(oprator))
//							{
//								boolean insertstatus=AirtelDefalutICharges.insertAirtedefaultchardge(requestparams);
//								logger.debug("status: "+insertstatus);
//							}
						//String typeofcustomer=SessionManger.checkTypeofCustomer(mobileNo);************
						 typeofcustomer=customerresp.getString("cust_type");
						
						 status=customerresp.getString("status");
						 ussdactivitystatus=customerresp.getString("ussd_status");
						 logger.debug(mobileNo+"|CUST_TYPE : "+typeofcustomer+"|status -->"+status);
						switch (typeofcustomer) {
						case "M":
						{
							
							
							if(!"L".equals(ussdactivitystatus))
							{
								System.out.println(ussdactivitystatus+"|"+mobileNo);
								if(!SessionManger.getcustomercustid(mobileNo))
								{
								System.out.println("Customer Status: ["+status+"]" + "MOBILE NO: ["+mobileNo+"]");
								logger.debug("Customer Status: ["+status+"]" + "MOBILE NO: ["+mobileNo+"]");
								if("A".equals(status) || "U".equals(status) || "C".equals(status))
								{
									flowType="PSCSCUST";
								}
								else if("N".equals(status))
								{
									System.out.println("check status"+status);
									response = "1.Activate";
									sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
											+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
											+ response + "|" + "-" + "|"
											+ password + "~" + name + "~" + merchantid + "~"
											+ loginid + "~" + accountnumber + "~" + username
											+ "|" + response;
									toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
									toreturn.put(RESPONSE_KEY_MESSAGE, response);
									toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
									toreturn.put(RESPONSE_KEY_NEXTPAGE, DESIRE_PIN);
									toreturn.put(RESPONSE_KEY_NEXTSERVICE, "FOUR_DIGIT_ACCTNO");
			
									return toreturn;
								}
								else if("L".equals(status))
								{
									response = "This service is not allowed. To enable transfers, paybills please visit a branch/call 012716816";
									sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
											+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
											+ response + "|" + "-" + "|"
											+ password + "~" + name + "~" + merchantid + "~"
											+ loginid + "~" + accountnumber + "~" + username
											+ "|" + response;
									toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
									toreturn.put(RESPONSE_KEY_MESSAGE, response);
									toreturn.put(RESPONSE_KEY_STATUS, END);
									toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
									toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
			
									return toreturn;
								}
								else
								{
									response = "This service is not allowed. To enable transfers, paybills please visit a branch/call 012716816";
									sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
											+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
											+ response + "|" + "-" + "|"
											+ password + "~" + name + "~" + merchantid + "~"
											+ loginid + "~" + accountnumber + "~" + username
											+ "|" + response;
									toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
									toreturn.put(RESPONSE_KEY_MESSAGE, response);
									toreturn.put(RESPONSE_KEY_STATUS, END);
									toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
									toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
									return toreturn;
			
								}
								//
								}
								else
								{
									response = "You do not have a primary account. Please select 1 to update your primary account"+NEXT_LINE+"1.ok"+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
									sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
											+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
											+ response + "|-|-|-|";
									String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
									String storeData = Utilities.storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "REG_TYPE", input);
									sessionstring=sessionstring+storeData;
									toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
									toreturn.put(RESPONSE_KEY_MESSAGE, response);
									toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
									toreturn.put(RESPONSE_KEY_NEXTPAGE, "UPDATE_PRIME_ACC");
									toreturn.put(RESPONSE_KEY_NEXTSERVICE, "GET_ACCOUNT");
									return toreturn;
								}
							}
							
						}
						break;
						
						case "B":
						{
							if(!"L".equals(ussdactivitystatus))
							{
								if(!SessionManger.getcustomercustid(mobileNo))
								{
								
								String status1=customerresp.getString("status");
								logger.debug("Customer Status: ["+status1+"]" + "MOBILE NO: ["+mobileNo+"]");
								if("A".equals(status1) || "U".equals(status1) || "C".equals(status1))
								{
									flowType="PSCSCUST";
								}
								else if("N".equals(status1))
								{
									//flowType="BMWCUSTREG";
									System.out.println("check status"+status);
									response = "1.Activate";
									sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
											+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
											+ response + "|" + "-" + "|"
											+ password + "~" + name + "~" + merchantid + "~"
											+ loginid + "~" + accountnumber + "~" + username
											+ "|" + response;
									toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
									toreturn.put(RESPONSE_KEY_MESSAGE, response);
									toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
									toreturn.put(RESPONSE_KEY_NEXTPAGE, DESIRE_PIN);
									toreturn.put(RESPONSE_KEY_NEXTSERVICE, "FOUR_DIGIT_ACCTNO");
			
									return toreturn;
								}
								else if("L".equals(status1))
								{
									response = "This service is not allowed. To enable transfers, paybills please visit a branch/call 012716816";
									sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
											+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
											+ response + "|" + "-" + "|"
											+ password + "~" + name + "~" + merchantid + "~"
											+ loginid + "~" + accountnumber + "~" + username
											+ "|" + response;
									toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
									toreturn.put(RESPONSE_KEY_MESSAGE, response);
									toreturn.put(RESPONSE_KEY_STATUS, END);
									toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
									toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
			
									return toreturn;
								}
								else
								{
									response = "This service is not allowed. To enable transfers, paybills please visit a branch/call 012716816";
									sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
											+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
											+ response + "|" + "-" + "|"
											+ password + "~" + name + "~" + merchantid + "~"
											+ loginid + "~" + accountnumber + "~" + username
											+ "|" + response;
									toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
									toreturn.put(RESPONSE_KEY_MESSAGE, response);
									toreturn.put(RESPONSE_KEY_STATUS, END);
									toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
									toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
									return toreturn;
			
								}
								
								}
								else
								{
									response = "You do not have a primary account. Please select 1 to update your primary account"+NEXT_LINE+"1.ok"+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
									
									sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
											+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
											+ response + "|-|-|-|";
									String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
									String storeData = Utilities.storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "REG_TYPE", input);
									sessionstring=sessionstring+storeData;
									toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
									toreturn.put(RESPONSE_KEY_MESSAGE, response);
									toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
									toreturn.put(RESPONSE_KEY_NEXTPAGE, "UPDATE_PRIME_ACC");
									toreturn.put(RESPONSE_KEY_NEXTSERVICE, "GET_ACCOUNT");
									return toreturn;
								}
								
							}
						
						}
						break;
							
							case "W":
							{
								String walletActivity=SessionManger.CustomerWalletActivity(mobileNo);
								
								if(!"L".equals(walletActivity))
								{
								
									logger.debug("WALLET_CUSTOMER_ONLY");
									logger.debug("MSISDN ["+requestparams.getString(REQUEST_KEY_MSISDN)+"] STATUS ["+typeofcustomer+"] RESPONCE ["+response+"]");
							
									String walletstatus=customerresp.getString("status");
									System.out.println("========="+walletstatus);
									logger.debug(mobileNo+"|Customer Status: ["+walletstatus+"]" + "MOBILE NO: ["+mobileNo+"]");
									if("A".equals(walletstatus)|| "U".equals(walletstatus) || "C".equals(walletstatus))
									{
										flowType="WALLETCUST";
									}
									else if("F".equals(walletstatus))
									{
										flowType="WALLETCUSTPIN";
									}
									else if("NA".equals(walletstatus))
									{
										flowType="WALLETCUSTPIN";
									}
									else if("L".equals(walletstatus))
									{
										response = "This service is not allowed. To enable transfers, paybills please visit a branch/call 012716816";
										sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
												+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
												+ response + "|" + "-" + "|"
												+ password + "~" + name + "~" + merchantid + "~"
												+ loginid + "~" + accountnumber + "~" + username
												+ "|" + response;
										toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
										toreturn.put(RESPONSE_KEY_MESSAGE, response);
										toreturn.put(RESPONSE_KEY_STATUS, END);
										toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
										toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
				
										return toreturn;
									}
									else
									{
										response = "This service is not allowed. To enable transfers, paybills please visit a branch/call 012716816";
										sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
												+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
												+ response + "|" + "-" + "|"
												+ password + "~" + name + "~" + merchantid + "~"
												+ loginid + "~" + accountnumber + "~" + username
												+ "|" + response;
										toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
										toreturn.put(RESPONSE_KEY_MESSAGE, response);
										toreturn.put(RESPONSE_KEY_STATUS, END);
										toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
										toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
										return toreturn;
									}
									
								}
								else
								{
									logger.debug("if Wallet Channel is Lock");
									response = "This service is not allowed. To enable transfers, paybills on this channel please visit a branch/call 012716816";
									sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
											+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
											+ response + "|" + "-" + "|"
											+ password + "~" + name + "~" + merchantid + "~"
											+ loginid + "~" + accountnumber + "~" + username
											+ "|" + response;
									toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
									toreturn.put(RESPONSE_KEY_MESSAGE, response);
									toreturn.put(RESPONSE_KEY_STATUS, END);
									toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
									toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
									return toreturn;
								}
							}
							break;
	
						default:
							break;
						}
					
					
			}
			}
			break;
			
			
			
			
			case "UNKNOWN":
			{

				response = StringEscapeUtils
						.unescapeJava("USSD Code not yet registered!!!");
				sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
						+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
						+ response + "|" + "-" + "|"
						+ password + "~" + name + "~" + merchantid + "~"
						+ loginid + "~" + accountnumber + "~" + username
						+ "|" + response;

				toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
				toreturn.put(RESPONSE_KEY_MESSAGE, response);
				toreturn.put(RESPONSE_KEY_STATUS, END);
				toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
				toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
				return toreturn;
			}

			default:
			{
				response = StringEscapeUtils
						.unescapeJava("USSD Code not yet registered!!");
				sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
						+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
						+ response + "|" + "-" + "|"
						+ password + "~" + name + "~" + merchantid + "~"
						+ loginid + "~" + accountnumber + "~" + username
						+ "|" + response;
				toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
				toreturn.put(RESPONSE_KEY_MESSAGE, response);
				toreturn.put(RESPONSE_KEY_STATUS, END);
				toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
				toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
				return toreturn;
			}
			}
			logger.debug("FlowType "+flowType);
			if(isCorrectDailCode)
			{
				
				if(!"Y".equals(requestparams.getString(SHORTCODE_FLAG)))
				{
					if("PSCSCUSTDESIRPIN".equals(flowType))
					{
								//Please Enter Desired Pin
						
						response = "Please Enter Account No"+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
						
						sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
								+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
								+ response + "|-|-|-|";
						String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
						String storeData = Utilities.storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "REG_TYPE", input);
						sessionstring=sessionstring+storeData;
						toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
						toreturn.put(RESPONSE_KEY_MESSAGE, response);
						toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
						toreturn.put(RESPONSE_KEY_NEXTPAGE, "CUST_DESIRE_PIN");
						toreturn.put(RESPONSE_KEY_NEXTSERVICE, "VARIFY_ACC");
						return toreturn;
					}
					else
					{

					spresult = Functions.getServicePacksMain(flowType, CORE_BANKING_MODULE_ID, requestparams.getString(REQUEST_KEY_MNOID));
					logger.debug(spresult.toString());
					if (spresult.getString(RESPONSE_KEY_STATUS).equals("1")) {
						jsonarraypack = spresult
								.getJSONArray("spdetails");
						mapping = new StringBuffer(500);
						onemenutodisplay = new StringBuffer(500);

						for (int i = 0; i < jsonarraypack.length(); i++) {
							jsonobjectpack = jsonarraypack.getJSONObject(i);
							onemenutodisplay.append(jsonobjectpack
									.optString("MENU_ORDER"));
							onemenutodisplay.append(".");
							//onemenutodisplay.append(" ");
							onemenutodisplay.append(jsonobjectpack
									.optString("DISPLAY_NAME"));
							onemenutodisplay.append("\n");
							mapping.append(jsonobjectpack.optString("MENU_ORDER"));
							mapping.append("#");
							mapping.append(jsonobjectpack.optString("MENU_TYPE"));
							mapping.append("#");
							mapping.append(jsonobjectpack.optString("MENU_CODE"));
							mapping.append("#");
							mapping.append(jsonobjectpack
									.optString("USSD_PROCESSOR"));
							mapping.append("#");
							mapping.append(jsonobjectpack
									.optString("PROCESSOR_METHOD"));
							mapping.append("#");
							mapping.append(jsonobjectpack.optString("DISPLAY_NAME"));
							mapping.append("^");

						}


						response = StringEscapeUtils
								.unescapeJava(promptsmap.get("WELCOME_MSG"))+NEXT_LINE
								+ onemenutodisplay.toString() + StringEscapeUtils.unescapeJava(promptsmap.get("EXIT"));
						sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
								+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
								+ response + "|" + mapping.toString() + "|"
								+ password + "~" + name + "~" + merchantid + "~"
								+ loginid + "~" + accountnumber + "~" + username
								+ "|" + response;


						toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
						toreturn.put(RESPONSE_KEY_MESSAGE, response);
						toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
						toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
						toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
						logger.info("right--------->"+response);
						AuditTrail.InsertAudit(mobileNo);

					}
					else
					{
						logger.info("No service pack setup for subproductid:");
						toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
						toreturn.put(RESPONSE_KEY_MESSAGE,ERROR_MESSAGE_END);
						toreturn.put(RESPONSE_KEY_STATUS, END);
						toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
						toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");}
					//Utilities.test(response);
					}

				} else {
					
					//short code through 
					
					if(!"98".equals(customerresp.getString("respcode")))
					{
					
						logger.debug("Customer Status: ["+status+"]" + "MOBILE NO: ["+mobileNo+"]");
						switch (typeofcustomer) {
						case "M":
						{
							
							
							if(!"L".equals(ussdactivitystatus))
							{
								
							if(!SessionManger.getcustomercustid(mobileNo))
								{
										if("A".equals(status) || "U".equals(status) || "C".equals(status) || "N".equals(status))
										{
											logger.info("Through short code");
											logger.info("OPERATOR NAME: "+requestparams.getString(REQUEST_KEY_MNOID));
											String oprator=requestparams.getString(REQUEST_KEY_MNOID);
											if("OPID4".equals(oprator))
											{
												boolean status1=MtnDefaultInsert.insertmtndefaultinsert(requestparams);
												logger.info("status1: "+status1);
											}
											
											logger.info("Short Code Resquest recieved from "+requestparams.getString(REQUEST_KEY_MSISDN));
											String msg = Utilities.tuneShortCodeRequest(requestparams.getString(REQUEST_KEY_INPUT));
											logger.info("Short Code Tuned Resquest from "+requestparams.getString(REQUEST_KEY_MSISDN)+"["+msg+"]");
											sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
													+ "" + "|"
													+ "" + "|" + "" + "|"
													+ "" + "~" + "" + "~" + "" + "~"
													+ "" + "~" + "" + "~" + ""
													+ "|" + "";
											
											JSONObject  resp =ShortCodeRouter.call(ShortCodeUtilities.getRequest(requestparams),promptsmap,sessionstring);
											
											toreturn.put(RESPONSE_KEY_SESSIONSTRING, resp.getString(RESPONSE_KEY_SESSIONSTRING));
											toreturn.put(RESPONSE_KEY_MESSAGE, resp.getString(RESPONSE_KEY_MESSAGE));
											toreturn.put(RESPONSE_KEY_STATUS, resp.getString(CoreConstants.RESPONSE_KEY_STATUS));
											toreturn.put(RESPONSE_KEY_NEXTPAGE, resp.getString(RESPONSE_KEY_NEXTPAGE));
											toreturn.put(RESPONSE_KEY_NEXTSERVICE, resp.getString(RESPONSE_KEY_NEXTSERVICE));
											logger.info("right--------->"+response);
											AuditTrail.InsertAudit(mobileNo);
										}
										
										else 
										{
											response = "This service is not allowed. To enable transfers, paybills please visit a branch/call 012716816";
											sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
													+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
													+ response;
											toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
											toreturn.put(RESPONSE_KEY_MESSAGE,response);
											toreturn.put(RESPONSE_KEY_STATUS, END);
											toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
											toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
											return toreturn;
										}
								
								}
								else
								{
									response = "You do not have a primary account. Please select 1 to update your primary account"+NEXT_LINE+"1.ok"+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
									
									sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
											+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
											+ response + "|-|-|-|";
									String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
									String storeData = Utilities.storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "REG_TYPE", input);
									sessionstring=sessionstring+storeData;
									toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
									toreturn.put(RESPONSE_KEY_MESSAGE, response);
									toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
									toreturn.put(RESPONSE_KEY_NEXTPAGE, "UPDATE_PRIME_ACC");
									toreturn.put(RESPONSE_KEY_NEXTSERVICE, "GET_ACCOUNT");
									return toreturn;
								}
							
								}
								else
								{
									logger.debug("if USSD shortcode Mobile Banking Channel is Lock");
									response = "This service is not allowed. To enable transfers, paybills on this channel please visit a branch/call 012716816";
									sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
											+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
											+ response + "|" + "-" + "|"
											+ password + "~" + name + "~" + merchantid + "~"
											+ loginid + "~" + accountnumber + "~" + username
											+ "|" + response;
									toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
									toreturn.put(RESPONSE_KEY_MESSAGE, response);
									toreturn.put(RESPONSE_KEY_STATUS, END);
									toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
									toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
									return toreturn;
								}
							}
							break;
							
						case "B":
						{
							if(!"L".equals(ussdactivitystatus))
							{
							if(!SessionManger.getcustomercustid(mobileNo))
							{
								
							if("A".equals(status) || "U".equals(status) || "C".equals(status) || "N".equals(status))
							{
								
								logger.info("Through short code");
								logger.info("OPERATOR NAME: "+requestparams.getString(REQUEST_KEY_MNOID));
								String oprator=requestparams.getString(REQUEST_KEY_MNOID);
								if("OPID4".equals(oprator))
								{
									boolean status1=MtnDefaultInsert.insertmtndefaultinsert(requestparams);
									logger.info("status1: "+status1);
								}
								
								logger.info("Short Code Resquest recieved from "+requestparams.getString(REQUEST_KEY_MSISDN));
								String msg = Utilities.tuneShortCodeRequest(requestparams.getString(REQUEST_KEY_INPUT));
								logger.info("Short Code Tuned Resquest from "+requestparams.getString(REQUEST_KEY_MSISDN)+"["+msg+"]");
								sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
										+ "" + "|"
										+ "" + "|" + "" + "|"
										+ "" + "~" + "" + "~" + "" + "~"
										+ "" + "~" + "" + "~" + ""
										+ "|" + "";
								
								JSONObject  resp =ShortCodeRouter.call(ShortCodeUtilities.getRequest(requestparams),promptsmap,sessionstring);
								
								toreturn.put(RESPONSE_KEY_SESSIONSTRING, resp.getString(RESPONSE_KEY_SESSIONSTRING));
								toreturn.put(RESPONSE_KEY_MESSAGE, resp.getString(RESPONSE_KEY_MESSAGE));
								toreturn.put(RESPONSE_KEY_STATUS, resp.getString(CoreConstants.RESPONSE_KEY_STATUS));
								toreturn.put(RESPONSE_KEY_NEXTPAGE, resp.getString(RESPONSE_KEY_NEXTPAGE));
								toreturn.put(RESPONSE_KEY_NEXTSERVICE, resp.getString(RESPONSE_KEY_NEXTSERVICE));
								logger.info("right--------->"+response);
								AuditTrail.InsertAudit(mobileNo);
							
							}
							else
							{
								response = "This service is not allowed. To enable transfers, paybills please visit a branch/call 012716816";
								sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
										+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
										+ response;
								toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
								toreturn.put(RESPONSE_KEY_MESSAGE,response);
								toreturn.put(RESPONSE_KEY_STATUS, END);
								toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
								toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
								return toreturn;
								
							}
							
							}
							else
							{
								response = "You do not have a primary account. Please select 1 to update your primary account"+NEXT_LINE+"1.ok"+NEXT_LINE+StringEscapeUtils.unescapeJava(promptsmap.get("MAIN_EXIT"));
								
								sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
										+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
										+ response + "|-|-|-|";
								String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
								String storeData = Utilities.storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "REG_TYPE", input);
								sessionstring=sessionstring+storeData;
								toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
								toreturn.put(RESPONSE_KEY_MESSAGE, response);
								toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
								toreturn.put(RESPONSE_KEY_NEXTPAGE, "UPDATE_PRIME_ACC");
								toreturn.put(RESPONSE_KEY_NEXTSERVICE, "GET_ACCOUNT");
								return toreturn;
							}
							
							}//88888
							else
							{
									logger.debug("if USSD shortcode Mobile Banking Channel is Lock");
									response = "This service is not allowed. To enable transfers, paybills on this channel please visit a branch/call 012716816";
									sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
											+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
											+ response + "|" + "-" + "|"
											+ password + "~" + name + "~" + merchantid + "~"
											+ loginid + "~" + accountnumber + "~" + username
											+ "|" + response;
									toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
									toreturn.put(RESPONSE_KEY_MESSAGE, response);
									toreturn.put(RESPONSE_KEY_STATUS, END);
									toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
									toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
									return toreturn;
							}
						}
						break;
							
						case "W":
						{
					
							String walletActivity=customerresp.getString("w_ussd_status");
							String walletstatus=customerresp.getString("status");
							if(!"L".equals(walletActivity))
							{
							if("A".equals(walletstatus) || "U".equals(walletstatus) || "C".equals(walletstatus) || "N".equals(walletstatus))
							{
								
								logger.info("Through short code");
								logger.info("OPERATOR NAME: "+requestparams.getString(REQUEST_KEY_MNOID));
								String oprator=requestparams.getString(REQUEST_KEY_MNOID);
								
								
								logger.info("Short Code Resquest recieved from "+requestparams.getString(REQUEST_KEY_MSISDN));
								String msg = Utilities.tuneShortCodeRequest(requestparams.getString(REQUEST_KEY_INPUT));
								logger.info("Short Code Tuned Resquest from "+requestparams.getString(REQUEST_KEY_MSISDN)+"["+msg+"]");
								sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
										+ "" + "|"
										+ "" + "|" + "" + "|"
										+ "" + "~" + "" + "~" + "" + "~"
										+ "" + "~" + "" + "~" + ""
										+ "|" + "";
								
								if(!"W".equals(typeofcustomer))
								{
								JSONObject  resp =ShortCodeRouter.call(ShortCodeUtilities.getRequest(requestparams),promptsmap,sessionstring);
								
								toreturn.put(RESPONSE_KEY_SESSIONSTRING, resp.getString(RESPONSE_KEY_SESSIONSTRING));
								toreturn.put(RESPONSE_KEY_MESSAGE, resp.getString(RESPONSE_KEY_MESSAGE));
								toreturn.put(RESPONSE_KEY_STATUS, resp.getString(CoreConstants.RESPONSE_KEY_STATUS));
								toreturn.put(RESPONSE_KEY_NEXTPAGE, resp.getString(RESPONSE_KEY_NEXTPAGE));
								toreturn.put(RESPONSE_KEY_NEXTSERVICE, resp.getString(RESPONSE_KEY_NEXTSERVICE));
								logger.info("right--------->"+response);
								AuditTrail.InsertAudit(mobileNo);
								}
								else
								{
									response = "This service is not allowed. To enable transfers, paybills please visit a branch/call 012716816";
									sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
											+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
											+ response;
									toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
									toreturn.put(RESPONSE_KEY_MESSAGE,response);
									toreturn.put(RESPONSE_KEY_STATUS, END);
									toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
									toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
									return toreturn;
								}
							
							}
							else
							{
								
								response = "This service is not allowed. To enable transfers, paybills please visit a branch/call 012716816";
								sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
										+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
										+ response;
								toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
								toreturn.put(RESPONSE_KEY_MESSAGE,response);
								toreturn.put(RESPONSE_KEY_STATUS, END);
								toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
								toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
								return toreturn;
							}
							
							}
							else
							{
								logger.debug("if Wallet shortcode Channel is Lock");
								response = "This service is not allowed. To enable transfers, paybills on this channel please visit a branch/call 012716816";
								sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
										+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
										+ response + "|" + "-" + "|"
										+ password + "~" + name + "~" + merchantid + "~"
										+ loginid + "~" + accountnumber + "~" + username
										+ "|" + response;
								toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
								toreturn.put(RESPONSE_KEY_MESSAGE, response);
								toreturn.put(RESPONSE_KEY_STATUS, END);
								toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
								toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
								return toreturn;
							}
						}
							break;

						default:
							response = "Some Thing went wrong.Please try again!";
							sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
									+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
									+ response;
							toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
							toreturn.put(RESPONSE_KEY_MESSAGE,response);
							toreturn.put(RESPONSE_KEY_STATUS, END);
							toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
							toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
							return toreturn;
						}
					
					
					}
					
					else
					{
						System.out.println("new changes for Without Registration customer to route registration");

						response = "1.Activate Mobile Banking"+NEXT_LINE+NEXT_LINE;
						
						sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
								+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
								+ response + "|-|-|-|";
						String[] explodedsessionstring = sessionstring.split(PIPE_DELIMITER_ESCAPED);
						String storeData = Utilities.storeInput(explodedsessionstring[explodedsessionstring.length-1].startsWith("{")?explodedsessionstring[explodedsessionstring.length-1]:null, "REG_TYPE", input);
						sessionstring=sessionstring+storeData;
						toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
						toreturn.put(RESPONSE_KEY_MESSAGE, response);
						toreturn.put(RESPONSE_KEY_STATUS, CONTINUE);
						toreturn.put(RESPONSE_KEY_NEXTPAGE, "SHORTCODE_TO_REGISTRATION");
						toreturn.put(RESPONSE_KEY_NEXTSERVICE, "REGISTRATION");
						return toreturn;
						
					}
			}
			  
			}
			else
			{
				logger.info("USSD Code not yet registered!!!!");
				response = StringEscapeUtils
						.unescapeJava("USSD Code not yet registered!!!!");
				sessionstring = requestparams.getString(REQUEST_KEY_MSISDN) + "|"
						+ requestparams.getString(REQUEST_KEY_SESSIONID) + "|"
						+ response;
				toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
				toreturn.put(RESPONSE_KEY_MESSAGE,response);
				toreturn.put(RESPONSE_KEY_STATUS, END);
				toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
				toreturn.put(RESPONSE_KEY_NEXTSERVICE, "determineinput");
				return toreturn;
			}

		} catch (Exception e) {
			e.printStackTrace();
			toreturn.put(RESPONSE_KEY_MESSAGE, ERROR_MESSAGE_END);
			toreturn.put(RESPONSE_KEY_STATUS, END);
			toreturn.put(RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} finally {
			dao = null;
			jsonobjectpack = null;
			jsonobject = null;
			name = null;
			password = null;
			merchantid = null;
			loginid = null;
			accountnumber = null;
			username = null;
			spresult = null;
			jsonarraypack = null;
		}

		return toreturn;
	}
}
