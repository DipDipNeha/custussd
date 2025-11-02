package com.pscs.ussd.util;

/**
 * This class holds constants as status, service and processing codes
 * @author kevin kipng'etich
 *
 */
public interface CoreConstants {

	public static String CORE_BANKING_MODULE_ID="fcubs";
	
	public final static int LOCKED_OTP_STATUS = 4;
	public final static int LOCKED_ACTIVEPIN_STATUS = 3;
	public final static int OTP_STATUS = 2;
	public final static int ACTIVE_PROFILE = 1;
	public final static int ACTIVE_PIN_STATUS = 1;
	public final static int PIN_RETRIES = 3;
	
	public final static String PIPE_DELIMITER = "|";
	public final static String PIPE_DELIMITER_ESCAPED = "\\|";
	public final static String NEXT_LINE = "\n";

	public final static String REQUEST_KEY_INPUT = "input";
	public final static String REQUEST_KEY_MNOID = "mnoid";
	public final static String  REQUEST_KEY_MSISDN = "msisdn";
	public final static String  REQUEST_KEY_TYPE = "type";
	public final static String  REQUEST_KEY_SESSIONID ="sessionid";
	public final static String  REQUEST_KEY_SHORTCODE =	"shortcode";
	public final static String RESPONSE_KEY_MESSAGE = "message";
	public final static String RESPONSE_KEY_SESSIONSTRING= "sessionstring";
	public final static String RESPONSE_KEY_STATUS= "status";
	public final static String RESPONSE_KEY_TYPE= "type";
	public final static String	RESPONSE_KEY_NEXTPAGE = "nextpage";
	public final static String	RESPONSE_KEY_NEXTSERVICE = "nextservice";
	public final static String REQUEST_KEY_NEW_SESSION ="newsession";
	public final static String REQUEST_KEY_ENDO_OF_SESSION ="endofsesssion";
	public final static String REQUEST_KEY_USER_DATA ="userdata";
	public final static String REQUEST_KEY_USER_ID ="userID";
	
	public final static String VAS2NET_AGREGATOR ="VAS2NET";
	public final static String CLICKATEL_AGREGATOR ="CLICKATEL";
	public final static String TEST_SIMULATOR ="SIMULATOR";
	public final static String ISVALID ="isvalid";
	public final static String  SHORTCODE_FLAG="SHORTCODE_FLAG";
	
	
	
	public final static String CONTINUE = "continue";
	public final static String UPRMCODE="UPRMCODE";
	public final static String END = "end";
	public final static String ROUTE = "route";
	public final static String YES_NO = "\n1.Yes\n2.No";
	public final static String CURRENCY = "Naira ";

	public final static String LOGOUT = "\n000. Logout";
	public final static String BACK = "\n00. Back";
	public final static String HOME = "\n00. Home";
	public final static String HOME_LOGOUT = "\n00. Home\n000. Logout";

	public final static String ERROR_MESSAGE_GO_HOME = "Sorry, an internal system error occured while processing your request. Please try again later or contact customer care if the problem persists"+HOME_LOGOUT;
	public final static String ERROR_MESSAGE_END = "Sorry, an internal system error occured while processing your request. Please try again later or contact customer care if the problem persists";
	
	public final static String MAINMENU = "MAINMENU";
	public final static String DSAOPNACC = "DSAOPNACC";
	public final static String DSA_CDP="DSA_CDP";
	public final static String DSA_CWD="DSA_CWD";
	public final static String DSAREG="DSAREG";
	public final static String CUST_SERVICES = "CUST_SERVICES";
	public final static String FUND_TRANSFER_SERVICE = "FUND_TRANSFER_SERVICE";
	public final static String PAY_BILLS = "PAY_BILLS";
	public final static String OTHER_SERVICES_REQUEST_TYPE = "OTHER_SERVICES_REQUEST_TYPE";
	public final static String DSA_COMMISSION = "DSA_COMMISSION";
	public final static String DSA_REPORTS = "DSA_REPORTS";
	public final static String DSA_CWD_AUTH = "DSA_CWD_AUTH";
	public final static String DSA_CDP_AUTH = "DSA_CDP_AUTH";
	public final static String MY_ACCOUNT = "MY_ACCOUNT";
	public final static String CUST_MERCHANT_PAYMENT = "CUST_MERCHANT_PAYMENT";
	public final static String FULL_STATEMENT = "FULL_STATEMENT";
	
	public final static String AES_KEY = "AES_KEY";
	
	public final static String  DSA_ACC_CASH_DEP_SUSP_ACC="0040319770";
	public final static String INITIALPRODUCT_CHECK_ERROR = "This service is currently not allowed. To increase your limit, enable transfers and pay bills please dial *826*8# or visit a branch/call 012716816";
	public final static String SHORT_CODE_BAL = "SHORT_CODE_BAL";
	public final static String SHORT_CODE_MPAY = "SHORT_CODE_MPAY";
	public final static String SHORT_CODE_FUNDTRANS_SAME = "SHORT_CODE_FUNDTRANS_SAME";
	public final static String SHORT_CODE_CARDLESS = "SHORT_CODE_CARDLESS";
	public final static String SHORT_CODE_FUNDTRAN_OTHER = "SHORT_CODE_FUNDTRAN_OTHER";
	public final static String SHORT_CODE_CREATE_PIN = "SHORT_CODE_CREATE_PIN";
	
	//WALLE
	public final static String SHORT_CODE_CHANNEL_ACTIVE_DEACTIVE = "SHORT_CODE_CHANNEL_ACTIVE_DEACTIVE";
	
	public final static String WALLET_BAL = "WALLET_BAL";
	public final static String CARD_ACTIVE_DEACTIVE = "CARD_ACTIVE_DEACTIVE";
	public final static String WALLET_BALANCE = "WALLET_BALANCE";
	public final static String DESIRE_PIN = "DESIRE_PIN";
	public final static String DATA_CAPTURE = "DATA_CAPTURE";
}

