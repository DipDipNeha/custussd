package com.pscs.moneyx.clickatel.shortcode;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.Utilities;

public class ShortCodeUtilities implements CoreConstants{

	//public static final String BASE_CODE="*3550*27*123*";//*355*27*123#//*859*27*123*
	//public static final String BASE_CODE="*859*27*123*";//*355*27*123#
	/*private static final String BASE_CODE="^859^27^123^";	
	private static final String HASH="@";
	private static final String ASTERISK="^";*/
	//public static final String BASE_CODE="*3550*27*123*";//*355*27*123#
	public static final String BASE_CODE="*826*";
	public static final String BASE_CODE_SUB="*826*0001#";
	private static final String HASH="#";
	private static final String ASTERISK="*";
	
	private static final String REG_ACOPEN=BASE_CODE+"0"+HASH;
	//private static final String FRIEND_INVIT=BASE_CODE+"0"+ASTERISK;
	private static final String TRNS_UBN_AC=BASE_CODE+"1"+ASTERISK;
	private static final String TRNS_OTBANK_AC=BASE_CODE+"2"+ASTERISK;
	//private static final String DATA_PUR_SELF_THPARTY=BASE_CODE+"3"+ASTERISK;
	private static final String BVN_ACNO_ACBAL=BASE_CODE+"4"+HASH;
	private static final String CRE_NEW_PIN=BASE_CODE+"5"+HASH;
	private static final String CARD_BLOCK_SELF=BASE_CODE+"6"+HASH;
	private static final String CARD_BLOCK_OTHER=BASE_CODE+"6"+ASTERISK;

	private static final String CARDLESS_EXT=BASE_CODE+"7"+ASTERISK;
	private static final String BILL_PAY_GIGM=BASE_CODE+"12"+HASH;
	//private static final String BILL_PAY_SWIFT=BASE_CODE+"9"+ASTERISK;
	private static final String INTE_LOGIN_DET=BASE_CODE+"10"+HASH;
	private static final String M_CASH=BASE_CODE+"22"+ASTERISK;
	private static final String ICU=BASE_CODE+"37"+ASTERISK;
	private static final String PHCN=BASE_CODE+"38"+ASTERISK;
	private static final String DSTV=BASE_CODE+"40"+ASTERISK;
	private static final String STAR_TIMES=BASE_CODE+"39"+ASTERISK;
	private static final String GET_ACCOUNT=BASE_CODE+"05"+HASH;
	private static final String DEBIT_CARD_VALIDATION=BASE_CODE+"8"+HASH;
	private static final String UPDATE_PRIMARY_ACC=BASE_CODE+"20"+HASH;
	//private static final String OPEN_SUPER_SAVER=BASE_CODE+"19"+ASTERISK;
	private static final String USSD_CHANNEL_ACTIVE_DEACTIVE=BASE_CODE+"40"+HASH;
	private static final String STORE_BVN_DETAILS=BASE_CODE+"15"+ASTERISK;
	private static final String REVPAY_PAYMENT=BASE_CODE+"13"+ASTERISK;
	private static final String DEBIT_CARD_ACTIVE_DEACTIVE=BASE_CODE+"21"+HASH;
	
//	private static final String LOAN_ELIGIBILTY=BASE_CODE+"41"+HASH;
	private static final String LOAN_ELIGIBILTY=BASE_CODE+"32"+HASH;
	private static final String SHORTCODE_LOAN_SIMBLELLA=BASE_CODE+"41"+HASH;

	
	private static final String USSD_PEASE_MASS_MERCHANT=BASE_CODE+"38"+ASTERISK;//Peace Mass
	private static final String JAMB_SALES=BASE_CODE+"33"+HASH;
	private static final String ACTIVE_BRANCHES=BASE_CODE+"19"+HASH;
	
	private static final String ACTIVE_AGENTS=BASE_CODE+"23"+HASH;
	
	private static final String BORROW_POWER=BASE_CODE+"28"+HASH;
	private static final String CORAL_PAY=BASE_CODE+"000"+ASTERISK;
	private static final String DATA_CAPTURE=BASE_CODE+"3"+ASTERISK;
	private static final String BET_9J=BASE_CODE+"45"+ASTERISK;
	private static final String KAMPE=BASE_CODE+"31"+HASH;
	private static final String NON_REG_OTP=BASE_CODE+"27"+HASH;
	
	private static final String FREE_BANKING_SHORTCODE=BASE_CODE+"47"+HASH;
	private static final String FREE_BANKING_CANCELLATION=BASE_CODE+"46"+HASH;
	private static final String SHORTCODE_PAYATTITUDE=BASE_CODE+"18"+HASH;
	
	public static boolean isValidShortCode(String input, String type)
	{
		boolean isvsc= false;
		/*if("1".equals(type) && input.startsWith(BASE_CODE) && input.endsWith(HASH))
		{
			isvsc=true;
		}*/
		
		if("1".equals(type) && input.endsWith(HASH))
		{
			if(input.length()>=5 && input.startsWith(BASE_CODE_SUB)) {
				isvsc=false;
			}else if(input.startsWith(BASE_CODE)){
				isvsc=true;
			}
			
		}
		
		return isvsc;

	}

	public static JSONObject getRequest( JSONObject request )
	{
		
		//JSONObject response = new JSONObject();
		try {
			
			String input=request.getString(CoreConstants.REQUEST_KEY_INPUT);
			String sinput = input.substring(0, (BASE_CODE.length()+getSubCode(input).length()+1));
			
			System.out.println("SHORTCODE-REQUEST:::"+request);

			switch (sinput) {
			case REG_ACOPEN:
			{

				request.put("scode", "REG-ACOPEN");
				request.put(ISVALID, true);

			}
			break;
			case TRNS_UBN_AC:
			{
				String sliceCode= input.substring(BASE_CODE.length(),input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, ASTERISK);
				request.put("scode", "TRNS-UBN-AC");
				if(stoken.countTokens()==3)
				{
					stoken.nextToken();
					request.put("amount", stoken.nextToken());
					request.put("otheracc", stoken.nextToken());
					request.put(ISVALID, true);
				}
				else
				{
					request.put(ISVALID, false);
				}
				
			}
			break;
			case TRNS_OTBANK_AC:
			{
				String sliceCode= input.substring(BASE_CODE.length(),input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, ASTERISK);
				request.put("scode", "TRNS-OTBANK-AC");
				if(stoken.countTokens()==3)
				{
					stoken.nextToken();
					request.put("amount", stoken.nextToken());
					request.put("otheracc", stoken.nextToken());
					request.put(ISVALID, true);
				}
				else
				{
					request.put(ISVALID, false);
				}
			}
			break;
			
			/*case OPEN_SUPER_SAVER:
			{
				String sliceCode= input.substring(BASE_CODE.length(),input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, ASTERISK);
				request.put("scode", "OPEN_SUPER_SAVER");
				System.out.println("count_token::::"+stoken.countTokens());
				if(stoken.countTokens()==2)
				{
					stoken.nextToken();
					request.put("amount", stoken.nextToken());
				//	request.put("otheracc", stoken.nextToken());
					request.put(ISVALID, true);
				}
				else
				{
					request.put(ISVALID, false);
				}
			}
			break;*/
			
			case BVN_ACNO_ACBAL:
			{
				//add validation 
				request.put("scode", "BVN-ACNO-ACBAL");
				request.put(ISVALID, true);
			}
			break;
			case CRE_NEW_PIN:
			{
				request.put("scode", "CRE-NEW-PIN");//CRE-NEW-PIN
				request.put(ISVALID, true);
			}
			break;
			
			
			case GET_ACCOUNT:
			{
				request.put("scode", "GET_ACCOUNT");
				request.put(ISVALID, true);
			}
			break;
			
			case CARDLESS_EXT:
			{
				/*request.put("scode", "CARDLESS-EXT");
				request.put(ISVALID, true);*/
				String sliceCode= input.substring(BASE_CODE.length(),input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, ASTERISK);
				request.put("scode", "CARDLESS-EXT");
				if(stoken.countTokens()==2)
				{
					stoken.nextToken();
					request.put("amount", stoken.nextToken());
					request.put(ISVALID, true);
				}
				else
				{
					request.put(ISVALID, false);
				}
			}
			break;
			case BILL_PAY_GIGM:
			{
				request.put("scode", "BILL-PAY-GIGM");
				request.put(ISVALID, true);
			}
			break;
			case LOAN_ELIGIBILTY:
			{
				request.put("scode", "LOAN-ELIGIBILTY");
				request.put(ISVALID, true);
			}
			break;
			case SHORTCODE_LOAN_SIMBLELLA:
			{
				request.put("scode", "LOAN-SIMBLELLA");
				request.put(ISVALID, true);
			}
			break;
			case INTE_LOGIN_DET:
			{
				request.put("scode", "INTE-LOGIN-DET");
				request.put(ISVALID, true);
			}
			break;
			case M_CASH:
			{
				System.out.println("[ShortCodeUtilities][get request: ]");
				System.out.println("[ShortCodeUtilities][get request: ]"+input);
				String sliceCode= input.substring(BASE_CODE.length(),input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, ASTERISK);
				request.put("scode", "M-CASH");
				if(stoken.countTokens()==3)
				{
					stoken.nextToken();
					request.put("mcode", stoken.nextToken());
					request.put("amount", stoken.nextToken());
					/*request.put("pin", stoken.nextToken());*/
					request.put(ISVALID, true);
				}
				else
				{
					request.put(ISVALID, false);
				}
				/*request.put("scode", "M-CASH");
				request.put(ISVALID, true);*/
			}
			break;
			
			case ICU:


			{
				request.put("scode", "ICU");
				request.put(ISVALID, true);
			}
			break;
			case PHCN:
			{
				request.put("scode", "PHNC");
				request.put(ISVALID, true);
			}
			break;
			case DSTV:
			{
				request.put("scode", "DSTV");
				request.put(ISVALID, true);
			}
			break;
			case STAR_TIMES:
			{
				request.put("scode", "STAR-TIMES");
				request.put(ISVALID, true);
			}
			break;
			/*case FRIEND_INVIT:
			{
				//internal diviation code
				request.put("scode", "FRIEND-INVIT");
				request.put(ISVALID, true);
			}
			break;*/
			case DEBIT_CARD_VALIDATION:
			{
				request.put("scode", "DEBIT_CARD_VALIDATION");
				request.put(ISVALID, true);
			}
			break;
			//UPDATE_PRIMARY_ACC//02-01-2018
			case UPDATE_PRIMARY_ACC:
			{
				request.put("scode", "UPDATE_PRIMARY_ACC");
				request.put(ISVALID, true);
			}
			break;
			
			case USSD_CHANNEL_ACTIVE_DEACTIVE:
			{
				request.put("scode", "USSD-ACTIVE-DEACTIVE");
				request.put(ISVALID, true);
			}
			break;
			
			//new change for reypayment shortcode 04/06/2018
			
			case REVPAY_PAYMENT:
			{
				String sliceCode= input.substring(BASE_CODE.length(),input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, ASTERISK);
				request.put("scode", "REVPAY-PAYMENT");
				if(stoken.countTokens()==2)
				{
					stoken.nextToken();
					request.put("revpayref", stoken.nextToken());
					request.put(ISVALID, true);
				}
				else
				{
					request.put(ISVALID, false);
				}
				
			}
			break;
			case STORE_BVN_DETAILS:
			{
				String sliceCode= input.substring(BASE_CODE.length(),input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, ASTERISK);
				request.put("scode", "STORE-BVN-DET");
				if(stoken.countTokens()==2)
				{
					stoken.nextToken();
					request.put("bvn", stoken.nextToken());
					request.put(ISVALID, true);
				}
				else
				{
					request.put(ISVALID, false);
				}
				
			}
			break;
			
			case DEBIT_CARD_ACTIVE_DEACTIVE:
			{

				request.put("scode", "CARD-ACTIVE-DEACTIVE");
				request.put(ISVALID, true);

			}
			break;
			
			case JAMB_SALES:
			{
				request.put("scode", "JAMB-SALES");
				request.put(ISVALID, true);
			}
			break;
			
			case ACTIVE_BRANCHES:
			{
				request.put("scode", "ACTIVE_BRANCHES");
				request.put(ISVALID, true);
			}
			break;
			
			case ACTIVE_AGENTS:
			{
				request.put("scode", "ACTIVE-AGENTS");
				request.put(ISVALID, true);
			}
			break;
			
			case BORROW_POWER:
			{
				request.put("scode", "BORROW_POWER");
				request.put(ISVALID, true);
			}
			break;
			case CORAL_PAY:
			{
				String sliceCode= input.substring(BASE_CODE.length(),input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, ASTERISK);
				request.put("scode", "CORAL-PAY");
				System.out.println("check"+request);
				if(stoken.countTokens()==2)
				{
					stoken.nextToken();
					request.put("referenceId", stoken.nextToken());
					request.put(ISVALID, true);
				}
				else
				{
					request.put(ISVALID, false);
				}
				
			}
			break;
			
			case DATA_CAPTURE:
			{
				String sliceCode= input.substring(BASE_CODE.length(),input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, ASTERISK);
				request.put("scode", "DATA-CAPTURE");
				System.out.println("check"+request);
				if(stoken.countTokens()==3)
				{
					stoken.nextToken();
					request.put("accountno", stoken.nextToken());
					request.put("branchcode", stoken.nextToken());
					request.put(ISVALID, true);
				}
				else
				{
					request.put(ISVALID, false);
				}

			}
			break;
			
			case BET_9J:
			{
				String sliceCode= input.substring(BASE_CODE.length(),input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, ASTERISK);
				request.put("scode", "BET-9J");
				System.out.println("check"+request);
				if(stoken.countTokens()==3)
				{
					stoken.nextToken();
					request.put("amount", stoken.nextToken());
					request.put("clientid", stoken.nextToken());
					request.put(ISVALID, true);
				}
				else
				{
					request.put(ISVALID, false);
				}
				
			}
			break;
			
			case CARD_BLOCK_SELF:
			{
				request.put("scode", "CARD_BLOCK_SELF");
				request.put(ISVALID, true);
			}
			break;
			case CARD_BLOCK_OTHER:
			{
				String sliceCode= input.substring(BASE_CODE.length(),input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, ASTERISK);
				request.put("scode", "CARD_BLOCK_OTHER");
				System.out.println("check"+request);
				if(stoken.countTokens()==2)
				{
					stoken.nextToken();
					request.put("cust_mobile", Utilities.checkMobileNumber(stoken.nextToken()));
					request.put(ISVALID, true);
				}
				else
				{
					request.put(ISVALID, false);
				}
			}
			break;
			
			case KAMPE:
			{
				request.put("scode", "KAMPE");
				request.put(ISVALID, true);
			}
			break;
			case NON_REG_OTP:
			{
				request.put("scode", "NON_REG_OTP");
				request.put(ISVALID, true);
			}
			break;
			
			case FREE_BANKING_SHORTCODE:
			{
				request.put("scode", "FREE_BANKING_SHORTCODE");
				request.put(ISVALID, true);
			}
			break;
			case SHORTCODE_PAYATTITUDE:
			{
				request.put("scode", "SHORTCODE_PAYATTITUDE");
				request.put(ISVALID, true);
			}
			break;
			
			
			case FREE_BANKING_CANCELLATION:
			{
				request.put("scode", "FREE_BANKING_CANCELLATION");
				request.put(ISVALID, true);
			}
			break;
			
			
			
			default:
			{
				String sliceCode= input.substring(BASE_CODE.length(),input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, ASTERISK);
				System.out.println("check"+request);
				request.put("scode", "SHORT_CODE_BUYAIRTIME");
				switch (stoken.countTokens()) {
				case 1:
				{
					request.put("amount", stoken.nextToken());
					request.put(ISVALID, true);
				}
				break;
				case 2:
				{
					request.put("amount", stoken.nextToken());
					request.put("othermobile", stoken.nextToken());
					request.put(ISVALID, true);
				}
				break;
				
				default:
				{
					request.put("scode", "***OTHER***");
					request.put(ISVALID, true);
				}
				break;
				}
				}
			break;
			}
		} catch (JSONException e) {
			e.printStackTrace();
		}

		return request;
	}

	
	private static String getSubCode(String code)
	{
		
		String rCode= code.substring(BASE_CODE.length());
		String aCode= rCode.substring(0,rCode.indexOf(ASTERISK)>0?rCode.indexOf(ASTERISK):rCode.indexOf(HASH));
		
		//System.out.println(" rCode ["+rCode + "] aCode ["+ aCode +"]" );
		return aCode;
	}
	public static void main(String[] args) 
	{
		List<String> shortCode= new ArrayList<>(20);
		shortCode.add("*826*0#");//Registration/Account opening
	/*	shortCode.add("*859*27*123*5#");//create a new PIN
		shortCode.add("*859*27*123*Amount#");//Airtime Purchase - Self***
		shortCode.add("*859*27*123*Amount*3rd Party Mobile No. *DebitCardPIN Or NewPIN#");//Airtime Purchase - Third Party****
		shortCode.add("*859*27*123*3*Amount*Mobile Number*DebitCardPIN Or NewPIN#");//Data Purchase For Self & 3rd Party
		shortCode.add("*859*27*123*4#");//To See Your BVN, Account Number And Account Balance ****
		shortCode.add("*859*27*123*6#");// To Generate And Display OTP For Internet Banking
		shortCode.add("*859*27*123*7#");// Cardless, Input The Amount And Authenticate With Your PIN
		shortCode.add("*859*27*123*1*Amount*Nuban Account No*DebitCardPIN Or NewPIN#");//Transfer To UBN Account ***
		shortCode.add("*859*27*123*2*Amount*Nuban Account no*DebitCardPIN or NewPIN#");//Transfer To Other Bank Accounts ***
		shortCode.add("*859*27*123*amount*smartcard no*DebitCardPIN or NewPIN #");//Bill Payment - DSTV 
		shortCode.add("*859*27*123*37*amount*IUC no*DebitCardPIN or NewPIN #");//Bill Payment - GoTV
		shortCode.add("*859*27*123*38*amount*PHCN card No*DebitCardPIN or New PIN#");//Bill payment-PHCN
		shortCode.add("*859*27*123*39*amount*STAR-TIMES*DebitCardPIN or New PIN#");//START TIMES-PHCN
		shortCode.add("*859*27*123*40*amount*DISTV*DebitCardPIN or New PIN#");//Bill payment-PHCN
		shortCode.add("*859*27*123*8*amount*DebitCardPIN or NewPIN#");//Bill payment- Smile
		shortCode.add("*859*27*123*9*amount*DebitCardPIN or NewPIN#");//Bill payment- Swift
		shortCode.add("*859*27*123*10#");//To Get Internet Banking Login Details
		shortCode.add("*859*27*123*22*merchant code*DebitCardPIN or NewPIN#");//Mcash payment
		shortCode.add("*859*27*123*0*1#");//Accept invitation
		shortCode.add("*859*27*123*0*2#");//Decline invitation
		shortCode.add("*859*27*123*05#");//Decline invitation
*/
		
		/*String code ="*826*4#";
		code = code==null?"":(code.length())>0?code.substring(0,ShortCodeUtilities.BASE_CODE.length()):"";
		
		System.out.println(code);*/
		
		for(String s : shortCode)
		{
			JSONObject request = new JSONObject();
			try {
				System.out.println("s :"+s);
				request.put(CoreConstants.REQUEST_KEY_INPUT, s);
				System.out.println(s+"-"+getRequest(request));
			} catch (JSONException e) {
				e.printStackTrace();
			}
		}
		/*for(String s : shortCode)
		{
			System.out.println(s+"--"+getSubCode(s));
		}*/
		//String input="*859*27*123*1*100*00005534#";
		/*String sliceCode= input.substring(BASE_CODE.length(),input.length()-1);
		StringTokenizer stoken = new StringTokenizer(sliceCode, ASTERISK);
		System.out.println(stoken.countTokens());
		System.out.println(stoken.nextToken());
		System.out.println(stoken.nextToken());
		System.out.println(stoken.nextToken());*/
		
		/*System.out.println(getSubCode(input));
		System.out.println(input.substring(0, (BASE_CODE.length()+getSubCode(input).length()+1)));*/

	}

}
