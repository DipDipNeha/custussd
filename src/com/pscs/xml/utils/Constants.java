package com.pscs.xml.utils;

public interface Constants {
	
	String TEST_MODE= "service.ussd.mode.test";
	
	String  DEFAULT_RESPONSE="<ussd>"
			+ "<type>3</type>"
			+ "<msg>Timed Out!!!</msg>"
			+ "</ussd>";
	String  DEFAULT_RESPONSE1="<ussd>"
			+ "<type>3</type>"
			+ "<msg>under maintenance</msg>"
			+ "</ussd>";
	
	String  DEFAULT_RESPONSE_VAS2NET="{\"userdata\": \"Problem in Processing Request\","
			+ "							\"endofsession\": \"true\","
			+ "							\"msisdn\": \"234000000000\"}";
	String MESSAGE = "msg";
	String SESSION_ID = "sessionid";
	String MSISDN = "msisdn";
	String TYPE = "type";
	String NETWORK = "network";

}
