package com.pscs.moneyx.clickatel.shortcode;

import java.util.StringTokenizer;

import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.ussd.util.CoreConstants;

public class ShortCodeUtilities_bkp implements CoreConstants{

	public static boolean isValidShortCode(String input, String type)
	{
		boolean isvsc= false;
		if("1".equals(type) && (input.startsWith("*859*27*123*") && input.endsWith("#")))
		{
			
			isvsc=true;
			System.out.println("Test result:"+isvsc);
		}
		return isvsc;

	}

	public static JSONObject getRequest( JSONObject request )
	{
		try {
			String input=request.getString(CoreConstants.REQUEST_KEY_INPUT);
			String sinput = input.substring(0, 12);
			System.out.println("sinput::"+sinput);
			switch (sinput) {
			case "*859*27*123*0#":
			{

				request.put("scode", "REG-ACOPEN");
				request.put(ISVALID, true);

			}
			break;
			case "*859*27*123*1*":
			{
				String sliceCode= input.substring(14,input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, "*");
				request.put("scode", "TRNS-UBN-AC");
				if(stoken.countTokens()==3)
				{
				
					request.put("amount", stoken.nextToken());
					request.put("otheracc", stoken.nextToken());
					request.put("pin", stoken.nextToken());
					request.put(ISVALID, true);
				}
				else
				{
					request.put(ISVALID, false);
				}
				
			}
			break;
			case "^859^27^1@":
			{
				String sliceCode= input.substring(10,input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, "^");
				request.put("scode", "TRNS-UBN-AC");
				if(stoken.countTokens()==3)
				{
				
					request.put("amount", stoken.nextToken());
					request.put("otheracc", stoken.nextToken());
					request.put("pin", stoken.nextToken());
					request.put(ISVALID, true);
				}
				else
				{
					request.put(ISVALID, false);
				}
				
			}
			break;
			case "*859*27*123*2*":
			{
				String sliceCode= input.substring(7,input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, "*");
				request.put("scode", "TRNS-OTBANK-AC");
				if(stoken.countTokens()==3)
				{
				
					request.put("amount", stoken.nextToken());
					request.put("otheracc", stoken.nextToken());
					request.put("pin", stoken.nextToken());
					request.put(ISVALID, true);
				}
				else
				{
					request.put(ISVALID, false);
				}
			}
			break;
			case "*859*27*123*3*":
			{
				request.put("scode", "DATA-PUR-SELF-THPARTy");
				request.put(ISVALID, true);
			}
			break;
			case "*859*27*123*4#":
			{
				//add validation 
				request.put("scode", "BVN-ACNO-ACBAL");
				request.put(ISVALID, true);
			}
			break;
			case "^859^27^4@":
			{
				//add validation 
				request.put("scode", "BVN-ACNO-ACBAL");
				request.put(ISVALID, true);
			}
			break;
			case "*859*27*123*5#":
			{
				request.put("scode", "CRE-NEW-PIN");
				request.put(ISVALID, true);
			}
			break;
			case "*859*27*123*6#":
			{
				request.put("scode", "GEN-OTP");
				request.put(ISVALID, true);
			}
			break;
			case "*859*27*123*7#":
			{
				request.put("scode", "CARDLESS-EXT");
				request.put(ISVALID, true);
			}
			break;
			case "*859*27*123*8*":
			{
				request.put("scode", "BILL-PAY-SMILE");
				request.put(ISVALID, true);
			}
			break;
			case "*859*27*123*9*":
			{
				request.put("scode", "BILL-PAY-SWIFT");
				request.put(ISVALID, true);
			}
			break;
			case "*859*27*123*10#":
			{
				request.put("scode", "INTE-LOGIN-DET");
				request.put(ISVALID, true);
			}
			break;
			case "*859*27*123*22*":
			{
				request.put("scode", "M-CASH");
				request.put(ISVALID, true);
			}
			break;
			case "*859*27*123*0*":
			{
				request.put("scode", "FRIEND-INVIT");
				request.put(ISVALID, true);
			}
			break;
			default:
			{
				String sliceCode= input.substring(12,input.length()-1);
				StringTokenizer stoken = new StringTokenizer(sliceCode, "*");
				switch (stoken.countTokens()) {
				case 1:
				{
					request.put("scode", "BVN-ACNO-ACBAL");
					//request.put("amount", stoken.nextToken());
					request.put(ISVALID, true);
				}
				break;
				case 3:
				{
					request.put("scode", "TPATRY-TOPUP");
					request.put("amount", stoken.nextToken());
					request.put("3pmobno", stoken.nextToken());
					request.put("pin", stoken.nextToken());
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

	
	
	public static void main(String[] args) 
	{
		/*List<String> shortCode= new ArrayList<>(20);
		shortCode.add("*859*27*123*0#");//Registration/Account opening
		shortCode.add("*859*27*123*5#");//create a new PIN
		shortCode.add("*859*27*123*Amount#");//Airtime Purchase - Self***
		shortCode.add("*859*27*123*Amount*3rd Party Mobile No. *DebitCardPIN Or NewPIN#");//Airtime Purchase - Third Party****
		shortCode.add("*859*27*123*3*Amount*Mobile Number*DebitCardPIN Or NewPIN#");//Data Purchase For Self & 3rd Party
		shortCode.add("*859*27*123*4#");//To See Your BVN, Account Number And Account Balance ****
		shortCode.add("*859*27*123*6#");// To Generate And Display OTP For Internet Banking
		shortCode.add("*859*27*123*7#");// Cardless, Input The Amount And Authenticate With Your PIN
		shortCode.add("*859*27*123*1*Amount*Nuban Account No*DebitCardPIN Or NewPIN#");//Transfer To UBN Account ***
		shortCode.add("*859*27*123*2*Amount*Nuban Account no*DebitCardPIN or NewPIN#");//Transfer To Other Bank Accounts ***
		shortCode.add("*859*27*123*amount*smartcard no*DebitCardPIN or NewPIN #");//Bill Payment - DSTV 
		shortCode.add("*859*27*123*amount*IUC no*DebitCardPIN or NewPIN #");//Bill Payment - GoTV
		shortCode.add("*859*27*123*amount*PHCN card No*DebitCardPIN or New PIN#");//Bill payment-PHCN
		shortCode.add("*859*27*123*8*amount*DebitCardPIN or NewPIN#");//Bill payment- Smile
		shortCode.add("*859*27*123*9*amount*DebitCardPIN or NewPIN#");//Bill payment- Swift
		shortCode.add("*859*27*123*10#");//To Get Internet Banking Login Details
		shortCode.add("*859*27*123*22*merchant code*DebitCardPIN or NewPIN#");//Mcash payment
		shortCode.add("*859*27*123*0*1#");//Accept invitation
		shortCode.add("*859*27*123*0*2#");//Decline invitation

		for(String s : shortCode)
		{
			System.out.println(s+"-"+getRequest(new JSONObject()));
		}*/
		System.out.println(isValidShortCode("*859*27*123#", "1"));

	}

}
