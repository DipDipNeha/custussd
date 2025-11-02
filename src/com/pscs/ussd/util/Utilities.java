package com.pscs.ussd.util;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Random;
import java.util.StringTokenizer;
import java.util.UUID;

import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

public class Utilities implements CoreConstants{
	public static boolean isValidDateFormat(String date)
	{
		boolean isValid = false;
		SimpleDateFormat sdf = new SimpleDateFormat("ddMMyy");
		try {
			if(isGoodString(date))
			{
			sdf.parse(date);
			isValid = true;
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		return isValid;
	}
	//17-08-16 11:19:58.000000000 PM
	
	public static boolean isValidSession(String date, int difMins)
	{
		boolean isValid = false;
		if(!isGoodString(date))
		{
			return false;
		}
		date = date.substring(0, date.lastIndexOf("."))+date.substring(date.lastIndexOf(" "));
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yy hh:mm:ss a");
		try {
		
			Date dt =sdf.parse(date);
			long dtTime =dt.getTime();
			String dtcur = sdf.format(new Date());
			
			Date dtc =sdf.parse(dtcur);
			long dtTimec =dtc.getTime();
			
			if((dtTimec - dtTime)<=(difMins*60*1000))
				{
					isValid = true;
				}
			
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		return isValid;
	}
	
	public static String  tuneShortCodeRequest(String str)
	{
		if(!isGoodString(str))
		{
			return "";
		}
		
		return  str.replaceAll("[^0-9#* ]", "");
	}
	
	public static boolean isValidShortcodeCount(String input, int count)
	{
		boolean valid = false;
		String sliceCode= input.substring(7,input.length()-1);
		StringTokenizer stoken = new StringTokenizer(sliceCode, "*");
		if(stoken.countTokens()==count)
		{
			valid = true;
		}
		return valid;
	}
	
	public static boolean isValidBVN(String str) {
		return isGoodString(str) &&str.matches("[a-zA-Z0-9]*");
	}
	public static boolean isValidNum(String str) {
		return isGoodString(str) &&str.matches("[a-zA-Z0-9]*");
	}
	
	
	public static boolean isValidData(String str) {
		return isGoodString(str) &&str.matches("[a-zA-Z]*") && (str.length()==16);
	}
	public static boolean isValidString(String str) {
		return isGoodString(str) &&str.matches("[a-zA-Z]*");
	}
	public static boolean isValidDSAPin(String str) {
		
		return isGoodString(str) && str.matches("[0-9]*") && (str.length()==4);
	}
	
public static boolean isValidMobileNo(String str) {
		
		return isGoodString(str) && str.matches("[0-9]*") && (str.length()==11);
	}
	
	public static boolean isValidRMCode(String str) {
		
		return isGoodString(str) && str.matches("[0-9]*") && (str.length()<=6);
	}
	public static boolean isNumeric(String str)
	{
		return str.matches("[0-9]*");
	}
	public static boolean isValidBranch(String str)
	{
		return str.matches("[0-9]*") && (str.length()==3);
	}
	
	public static boolean isValidPin(String str)
	{
		return str.matches("[0-9]*") && (str.length()==4);
	}
	
	public static boolean isValidscreatPin(String str)
	{
		return str.matches("[0-9]*") && (str.length()==5);
	}
	
	public static boolean isGoodString(String str)
	{
		if(str == null )
		{
			return false;
		}
		if(str.trim().length()==0 || "null".equals(str))
		{
			return false;
		}
		return true;
	}
	
	public static String storeInput(String data, String key, String value )
	{
		String tinput ="";
		JSONObject json = null;
		try {
			if(data == null)
			{
				json = new JSONObject();
			}
			else
			{
				json = new JSONObject(data);
			}
			if(null != key)
			{
			json.put(key, value);
			}
			tinput = json.toString();
		} catch (JSONException e) {
			e.printStackTrace();
		}
		
		
		
		return tinput;
	}
	
	public static String getJsonData(String storeData, String key)
	{
		String value ="-";
		try {
			JSONObject json = new JSONObject(storeData);
			if(json.has(key))
			{
				value = json.getString(key);
			}
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return value;
	}
	public static String getInvalidCOunt(String storeData)
	{
		String value ="0";
		try {
			JSONObject json = new JSONObject(storeData);
			if(json.has("INV_INPUT"))
			{
				value = json.getString("INV_INPUT");
			}
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return value;
	}
	
	
	public static String getExistValue(String storeData,String key, boolean isNewsession)
	{
		String value =null;
		try {
			JSONObject json = new JSONObject(storeData);
			if(!isNewsession && json.has(key))
			{
				value = json.getString(key);
			}
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return value;
	}
	public static String updateStoreData(String storeData, String reqType,String input, boolean isNewSession)
	{
		if(null == getExistValue(storeData, reqType, isNewSession))
		{
			storeData = storeInput(storeData, reqType, input);
		}
		else
		{
			storeData = storeInput(storeData, reqType, getExistValue(storeData, reqType, isNewSession));
		}
		return storeData;
	}
	public static String getAccountType(String key)
	{
		String value ="-";
		switch (key) {
		case "1":
			value ="Savings";
			break;
		case "2":
			value ="Current";
			break;
		default:
			break;
		}
		return value;
	}
	
	public static String getCustomerType(String key)
	{
		String value ="-";
		switch (key) {
		case "1":
			value ="New";
			break;
		case "2":
			value ="Existing";
			break;
		default:
			break;
		}
		return value;
	}
	
	public static String showDOB(String dob)
	{
		
		String formateddob ="-";
		
		SimpleDateFormat sdf = new SimpleDateFormat(dob);
		try {
			Date date = sdf.parse(dob);
			sdf.applyPattern("dd/MM/yyyy");
			formateddob = sdf.format(date);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return formateddob;
	}
	
	public static String showDOBExist(String pattern ,String dob)
	{
		
		String formateddob ="-";
		
		SimpleDateFormat sdf = new SimpleDateFormat(pattern);
		try {//20-MAY-1978
			
			Date date = sdf.parse(dob);
			sdf.applyPattern("dd/MM/yyyy");
			formateddob = sdf.format(date);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return formateddob;
	}
	public static String showDOBBVN(String pattern ,String dob)
	{
		//pattern="29-MAY-2016";
		String formateddob ="-";
		
		SimpleDateFormat sdf = new SimpleDateFormat(pattern);
		try {//20-MAY-1978
			
			Date date = sdf.parse(dob);
			sdf.applyPattern("ddMMyyyy");
			formateddob = sdf.format(date);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return formateddob;
	}
	public static String getDOB(String pattern ,String dob)
	{
		//pattern="29-MAY-2016";
		String formateddob ="-";
		
		SimpleDateFormat sdf = new SimpleDateFormat(pattern);
		try {//20-MAY-1978
			
			Date date = sdf.parse(dob);
			sdf.applyPattern("dd-MMM-yyyy");
			formateddob = sdf.format(date);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return formateddob;
	}
	public static boolean isMenuCode09(String str)
	{
		boolean resp = false;
		
		if(!isGoodString(str))
		{
			return false;
		}
		
		//if((str.length()==2) && isNumeric(str))
		if(isNumeric(str))
		{
			if(str.equals("0") || str.equals("00"))
			{
				resp = true;
			}
			
		}
		
		return resp;
	}
	public static boolean isMenuCode019(String str)
	{
		boolean resp = false;
		
		if(isGoodString(str))
		{
			return false;
		}
		
		if(str.length()==1 && isNumeric(str))
		{
			
			if(str.equals("0") || str.equals("1") || str.equals("9"))
			{
				resp = true;
			}
			
		}
		
		return resp;
	}
	public static boolean isMenuCode029(String str)
	{
		boolean resp = false;
		
		if(isGoodString(str))
		{
			return false;
		}
		
		if(str.length()==1 && isNumeric(str))
		{
			
			if(str.equals("0"))
			{
				resp = true;
			}
			
		}
		
		return resp;
	}
	
	public static String splitName(String name)
	{
		String sname [] =name.split(" ");
		StringBuilder sb = new StringBuilder();
		for(String st : sname)
		{
			sb.append(st).append("\n");
		}
		return sb.toString();
	}
	
	public static boolean isDailCode(String codes, String scode)
	{
		boolean bool = false;
		
		String [] code = codes.split("\\|");
		for(String c : code)
		{
			if(c.equals(scode))
			{
				bool = true;
				break;
			}
			
			
		}
		
		return bool;
	}
	
	
public static void toReturn(Hashtable<String, String> toreturn,String message, String status, String nextPage, String nextService, String sessionstring)
{
	toreturn.put(RESPONSE_KEY_MESSAGE,message);
	toreturn.put(RESPONSE_KEY_STATUS, status);
	toreturn.put(RESPONSE_KEY_NEXTPAGE, nextPage);
	toreturn.put(RESPONSE_KEY_NEXTSERVICE, nextService);
	toreturn.put(RESPONSE_KEY_SESSIONSTRING, sessionstring);
	
}

public static String getotp()
{
	String randomNum = getRNum(new Date().getTime());
	return randomNum;
}

public static boolean isAvailableAmount(String accBal, int rechargeAmt)
{
 boolean bool = false;
 accBal=(accBal.indexOf(",")>0)?(accBal.replaceAll(",", "")):accBal;
 accBal=(accBal.indexOf(".")>0)?(accBal.replaceAll("\\.", "")):accBal;
 if(new Long(accBal).longValue()>=new Long(rechargeAmt).longValue())
 {
  bool = true;
 }
 return bool;
}

public static boolean checkLength(String data)
{
 boolean bool= false;
 
 if(data != null)
 {
  if(data.length()<=160)
  {
   bool = true;
  }
 }
 
 
 return bool;
 
}
public static String checkLengthall(String data,String mobile)
{

 String respoce=null;
 
 if(data != null)
 {
  
	 String message=data+"\n"+CampaignNoteDao.getcampNote(mobile);
	
	 if(data.length()<=139)
	  {
		 respoce=message;
	  }
	 else
	 {
		 respoce=message.substring(0,139);
	 }
 }
 
 
 return respoce;
 
}
public static void test(String data)
{
	
	for (int i = 0; i < data.length(); i++) {
		System.out.println(i+"["+data.charAt(i)+"]");
	}

}
public static String getcardlesstranscationType(String intput)
{
	String prdcode="";
	HashMap<String, String> map = new HashMap<String, String>();
	map.put("1", "AGENT");
	map.put("2", "ATM");
	
	prdcode=(String)map.get(intput);
	return prdcode;
	
}
public static String getcardlesstranscationTypeby(String intput)
{
	String prdcode="";
	HashMap<String, String> map = new HashMap<String, String>();
	map.put("1", "INTERNAL");
	map.put("2", "EXTERNAL");
	prdcode=(String)map.get(intput);
	return prdcode;
	
}

public static String getcardlesstranscationservices(String intput)
{
	String prdcode="";
	HashMap<String, String> map = new HashMap<String, String>();
	map.put("1", "GETTOKEN");
	map.put("2", "CANCELTOKEN");
	map.put("3", "GETSTATUS");
	
	prdcode=(String)map.get(intput);
	return prdcode;
	
}
public static String goingservice(String intput)
{
	String prdcode="";
	HashMap<String, String> map = new HashMap<String, String>();
	map.put("1", "SELF");
	map.put("2", "THIRDPARTY");
	prdcode=(String)map.get(intput);
	return prdcode;
	
}
public static void main(String[] args) {
	//System.out.println(isValidDateFormat("130816"));
	//System.out.println(isValidBVN("122fjsflkBDD*"));
	//System.out.println(isValidDSAPin(null));
	//System.out.println(isNumeric("1234.00"));
	
	//System.out.println(splitName("Raj"));
	
	//System.out.println(getDOB("02041988"));
/*	String str="8038382068";
	System.out.println("234"+str);*/
//	System.out.println(getDOB("ddMMyyyy","02041988"));
	/*String date ="21-08-16 1:50:58.000000000 PM";
	int difMins=30;
	///System.out.println(isValidSession(date, difMins));
	
	String codes = "*859*27#|*3550*27#|*355*27#";
	String scode = "*859*27#";
	System.out.println(isDailCode(codes, scode));*/
	
	/*System.out.println(getcardlesstranscationType("1"));*/
	
	/*String randomNum = getRNum(new Date().getTime());
	System.out.println(randomNum);*/
	
	/*String text = "13-MAR-17 01.00.58.512000000";
	 Timestamp ts = Timestamp.valueOf(text);
	System.out.println(ts);*/
	
	//getdateCom();
	/*String str = "*QWER909#(*&123#";
	System.out.println(str.replaceAll("[^0-9#* ]", ""));*/
	
	//System.out.println(showDOBBVN("dd-MMM-yyyy", "02041988"));
	//System.out.println(changeamountformate("74,160.00"));//74,160.00
	
//System.out.println(checkLengthall("", ""));
	//System.out.println(isExceedAmount("5000.00"));
	System.out.println(checkMobileNumber("08162197361"));
}
public static long compareTwoTimeStamps(java.sql.Timestamp currentTime, java.sql.Timestamp oldTime)
{
	//13-MAR-17 01.00.58.512000000 PM
	
	
   long milliseconds1 = oldTime.getTime();
  long milliseconds2 = currentTime.getTime();

  long diff = milliseconds2 - milliseconds1;
  long diffSeconds = diff / 1000;
  long diffMinutes = diff / (60 * 1000);
  long diffHours = diff / (60 * 60 * 1000);
  long diffDays = diff / (24 * 60 * 60 * 1000);

    return diffMinutes;
}

public static String getRNum(long x) {
	long rs = 0, rem;
	String ret = "";
	long n = x;
	for (int i = 0; i < 6; i++) {
		rem = n % 10;
		ret = ret + rem;
		rs = rs * 10 + rem;
		n = (n - rem) / 10;
	}

	return ret;
}

public static boolean isNumberWith2Decimals(String string) {
    return string.matches("^\\d+\\.\\d{2}$");
  }

public final static String createRandomNumber(long len) {

	  if (len > 18)
	   throw new IllegalStateException("To many digits");
	  long tLen = (long) Math.pow(10, len - 1) * 9;

	  long number = (long) (Math.random() * tLen ) + (long) Math.pow(10, len - 1)*1;

	  String tVal = number + "";

	  if (tVal.length() != len) {
	   throw new IllegalStateException("The random number '" + tVal + "' is not '" + len + "' digits");
	  }

	  return tVal;

	 }

	public static String isValidMob(String str)
	{
		
		return str.substring(3);
	}
	
	public static long getToken() {
	    while (true) {
	        long numb = (long)(Math.random() * 100000000 * 1000000); // had to use this as int's are to small for a 10 digit number.
	        if (String.valueOf(numb).length() == 10)
	            return numb;
	    }
	}
	
	public static String getUniqeID()
	{
		String refID=null;
		try
		{
			String dateAndTime = getYear("yyddMMHmmss");
			Random rnd = new Random();
			int n = 1000 + rnd.nextInt(9000);
			refID = dateAndTime + n;
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return refID;
		
	}
	public static String getYear(String inPattern) {
		SimpleDateFormat outformat = new SimpleDateFormat(inPattern);
		try {
			String year = outformat.format(new Date());

			return year;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return null;
	}
	
	public static void getdateCom()
	{
		String olddate="31-MAR-17";
		 Calendar cal2 = Calendar.getInstance();
		try
		{
			Date date = new Date();
			System.out.println("data::"+date);
			DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
			Calendar cal = Calendar.getInstance();
			System.out.println(dateFormat.format(dateFormat));
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		//return refID;
		
	}
	

	public static boolean isAvailableExceedAmount(String amount)
	{
	 boolean bool = false;
	 int exceedamount =Integer.parseInt(amount);
	 if(exceedamount<=200000)
	 {
	  bool = true;
	 }
	 return bool;
	}
	
	 public static String getfundtransferPayRef()
	 {
	  return UUID.randomUUID().toString().replaceAll("-", "");
	 }
	 
	 
	 public static String getDate(){
		 
		  Date date = new Date();
		  
		  SimpleDateFormat formate = new SimpleDateFormat("ddMMyyyy");
		  
		  return formate.format(date);
		  
		 }
	
	//31-MAR-17
	
	 
	 public static String  changeamountformate(String accBal)
		{
		
		 accBal=(accBal.indexOf(",")>0)?(accBal.replaceAll(",", "")):accBal;
		// accBal=(accBal.indexOf(".")>0)?(accBal.replaceAll("\\.", "")):accBal;
		// System.out.println("account bal:"+accBal);
		 
		 return accBal;
		}
	 
	 public static boolean isExceedAmount(String amount)
		{
		 boolean bool = false;
		 float retval = Float.parseFloat(amount);
		 
		 if(retval>=5000)
		 {
		  bool = true;
		 }
		 return bool;
		}
	 
	 public  static  String cleanTxnamt(String txnamount)
	 {
	  try {
	   if(txnamount.startsWith("."))
	   {
	    txnamount="0"+txnamount;
	   }
	   txnamount = txnamount.replaceAll("[^\\d.]", "");

	   if(txnamount.indexOf(".")>0)
	   {
	    int dotcountlen =0;
	    int count=0;
	    for (int i = 0; i < txnamount.length(); i++) {

	     if('.'==txnamount.charAt(i))
	     {
	      count++;
	      if(count==2)
	      {
	       break;
	      }
	     }
	     dotcountlen++;
	    }
	    txnamount= txnamount.substring(0, dotcountlen);

	    int swtval= (dotcountlen-1)-txnamount.indexOf(".");
	    switch (swtval) {
	    case 0:
	    {
	     txnamount=txnamount+"00";
	    }
	    break;
	    case 1:
	    {
	     txnamount=txnamount+"0";
	    }
	    break;
	    case 2:
	    {
	     //do nothing
	    }
	    break;

	    default:
	    {
	     txnamount=txnamount.substring(0,txnamount.indexOf(".")+3);
	    }
	    break;
	    }
	   }
	  } catch (Exception e) {
	   e.printStackTrace();
	  }
	  return txnamount;
	 }
	 
	 public static boolean isvalidamount(String orinalamount,String limitamount)
		{
		 boolean bool = false;
		 float finalamount=Float.parseFloat(orinalamount);
		 float consumeamount=Float.parseFloat(cleanTxnamt(limitamount));
		 
		 if(finalamount>=consumeamount)
		 {
		  bool = true;
		 }
		 return bool;
		}
	 
	 /*//if(json.has("authCode"))
		{
			json.remove("authCode");
			CommonServiceDao.genaratePassword(json.getString("authCode"));
			//System.out.println(json);
		}*/
	 
	 public static  org.json.JSONObject removeauth(org.json.JSONObject request)
		{
		 if(request.has("authCode"))
			{
			  request.remove("authCode");
				
			}
		 return request;
		}
	 
	 public static boolean ischeckinput(String str)
		{
			boolean resp = false;
			
			if(!isGoodString(str))
			{
				return false;
			}
			
			if(isNumeric(str))
			{
				if(str.equals("0") || str.equals("00"))
				{
					resp = true;
				}
				
			}
			
			return resp;
		}
	 public static boolean isValidAccount(String str)
		{
			return str.matches("[0-9]*") && (str.length()==10);
		}
	 public static boolean ischeckrotationLenght(String intput,String startlenght,String endlength)
		{
			boolean resp = false;
			
			int enlebght=Integer.parseInt(endlength);
			int stlenght=Integer.parseInt(startlenght);
			for(int i=stlenght;i<=enlebght;i++)
			{
				
				if (String.valueOf(i).contains(intput))
				{
					System.out.println("hekko");
					resp=true;
					break;
				}
				
			}
			
			return resp;
		}
	
	 public static boolean ValidationforLastfourdigit(String AccountNumber,String Accountlastfourdigit)
		{
			boolean resp = false;
			String lastFourDigits=null;
			
			if (AccountNumber.length() > 4) 
			{
			    lastFourDigits = AccountNumber.substring(AccountNumber.length() - 4);
			} 
			else
			{
			    lastFourDigits = AccountNumber;
			}
			
			if(lastFourDigits.equals(Accountlastfourdigit))
			{
				resp=true;
			}
			
			return resp;
		}
	 
	 public static boolean isNumericWithSpace(String str)
	 {
		 return str.matches("[0-9 +]*");
	 }
	 
	 public static String paddingNumber(String strNumber, int startIndex, int end, char maskChar)
			 throws Exception
	 {


		 if(strNumber == null || strNumber.equals(""))
			 return "";

		 if(startIndex < 0)
			 startIndex = 0;

		 if( end > strNumber.length() )
			 end = strNumber.length();

		 if(startIndex > end)
			 throw new Exception("End index cannot be greater than start index");

		 int maskLength = end - startIndex;

		 if(maskLength == 0)
			 return strNumber;

		 StringBuilder sbMaskString = new StringBuilder(maskLength);

		 for(int i = 0; i < maskLength; i++){
			 sbMaskString.append(maskChar);
		 }

		 return strNumber.substring(0, startIndex)
				 + sbMaskString.toString()
				 + strNumber.substring(startIndex + maskLength);
	 }
	 
	 public static String checkMobileNumber(String mobile)
	 {
		 System.out.println("Res account from: " + mobile);

		 if (mobile.startsWith("0"))
		 {
			 mobile = "234" + mobile.substring(1);
			 System.out.println("if Customer Comes with 0 --->"+ mobile);
		 }
		 else if (mobile.startsWith("8"))
		 {
			 mobile = "234" + mobile;
			 System.out.println("if Customer comes with 8 --> "+ mobile);
		 }
		 else if (mobile.startsWith("2"))
		 {
			 System.out.println("if Customer comes with 2 --> " + mobile);
		 }

		 System.out.println("after ------: " + mobile);
		 return mobile;
	 }
	 

public static String getTelco(String input)
{
	String prdcode="";
	HashMap map = new HashMap();
	map.put("OPID1", "9mobile");
	map.put("OPID2", "glo");
	map.put("OPID3", "airtel");
	map.put("OPID4", "mtn");
	prdcode=(String)map.get(input);
	return prdcode;
	
}

public static String getNetwork(String selectedNet)
{
	String netwrok="";
	if("1".equals(selectedNet)) {
		netwrok="mtn";
		}else if("2".equals(selectedNet)) {
			netwrok= "glo";
		}
		else if("3".equals(selectedNet)) {
			netwrok= "airtel";
		}
		else if("4".equals(selectedNet)) {
			netwrok="9mobile";
		}
		
	return netwrok;
	
}



public static String convertDateforAll1(String inpPattern,String outpattren, String dob)
	{

		String formateddob ="-";
		SimpleDateFormat sdf = new SimpleDateFormat(inpPattern);
		try {
			sdf.applyPattern(inpPattern);
			Date date = sdf.parse(dob);
			sdf.applyPattern(outpattren);
			formateddob = sdf.format(date);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return formateddob;
	}

}
