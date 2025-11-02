package com.pscs.moneyx.clickatel.processor;

import java.util.ResourceBundle;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.pscs.embedly.caller.EmbedlyServiceCaller;

public class ServiceRequestClient {
	static ResourceBundle resourceBundle = ResourceBundle.getBundle("configs/service");	
	private static final String URL=resourceBundle.getString("URL");
	
	static org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(ServiceRequestClient.class);

	public static void main(String[] args) {
		String str="{\"billerid\":\"104\\\",\"requesttype\":\"BILLERCPACKAGES\",\"channel\":\"MOBILE\",\"mobile\":\"2348063659668\"}";

		//fundTransfer("0040841945", "10000", "682");
		JSONObject requestJSON = new JSONObject();

		try
		{
			//JSONObject requestJSON = new JSONObject(str);
			System.out.println(getBillerspkagenew(requestJSON));
		}catch (Exception e) {
			// TODO: handle exception
		}

	}






	public static JSONObject  bvnInfo(String bvn)
	{
		JSONObject response = null;
		JSONObject request = null;
		try {
			logger.info("[ServiceRequestClient][bvnInfo][inside] ");
			request = new JSONObject();
			request.put("requesttype", "BVNINFOFETCH");
			request.put("bvn", bvn);

			logger.info("[ServiceRequestClient][bvnInfo][REQUEST:] ["+request+"]");
			response =new EmbedlyServiceCaller().callService(request);
			System.out.println("[ServiceRequestClient][bvnInfo][RESPONSE:] ["+response+"]");
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return response;
	}



	public static JSONObject  getMinistatement(JSONObject request)
	{
		JSONObject response = null;
		try {
			request.put("reqtype", "STMT");//acctNumber
			request.put("requesttype", "STMT");
			System.out.println("[ServiceRequestClient][getMinistatement][REQUEST:] ["+request+"]");
			response =new EmbedlyServiceCaller().callService(request);
			System.out.println("[ServiceRequestClient][getMinistatement][RESPONSE:] ["+response+"]");
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return response;
	}


	public static JSONObject  nipEnquairy(JSONObject request)
	{
		JSONObject respo=null;
		try {
			request.put("requesttype", "NIPNAMEENQUIRY");
			System.out.println("[ServiceRequestClient][nipEnquairy][REQUEST:] ["+request+"]");
			String mobile=request.getString("mobile") ;
			
			respo =new EmbedlyServiceCaller().callService(request);
		
			
			System.out.println("[ServiceRequestClient][nipEnquairy][RESPONSE:] ["+respo+"]");
		} catch (JSONException e) {
			e.printStackTrace();
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return respo;
	}



	public static JSONObject  paybillRequest(JSONObject request)
	{

		JSONObject resp=null;
		try {

			request.put("requesttype", "CUSPAYBILL" );
			logger.debug("[ServiceRequestClient][paybillRequest][REQUEST:] ["+request+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			logger.debug("[ServiceRequestClient][paybillRequest][RESPONSE:] ["+resp+"]");
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return resp;
	}

	public static JSONObject  loadBanks(JSONObject request)
	{

		JSONObject resp=null;
		try {

			request.put("reqtype", "LOAD_BANKS");
			request.put("channel", "USSD");
			System.out.println("[ServiceRequestClient][loadBanks][REQUEST:] ["+request+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			System.out.println("[ServiceRequestClient][loadBanks][RESPONSE:] ["+resp+"]");
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return resp;
	}







	//Zenith Services 

	public static JSONObject accountOpen(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {

			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", request.getString("channel"));
		        jheader.put("requestType", "NONFINBF");
		        jheader.put("macAddress", "");
		        
		        
		        jbody.put("firstName", request.getString("fname"));
		        jbody.put("middleName", request.getString("mname"));
		        jbody.put("lastName", request.getString("lname"));
		        jbody.put("dob", request.getString("dob"));
		        jbody.put("gender", request.getString("gender"));
		        jbody.put("nationality", "n/a");
		        jbody.put("emailId", request.getString("email"));
		        jbody.put("mobileNumber", request.getString("mobile"));
		        jbody.put("openCategorty", "SELF");
		        jbody.put("openCategoryVaue",request.getString("mobile"));
		        jbody.put("district", "");
		        jbody.put("town", "NA");
		        jbody.put("region", "NA");
		        jbody.put("language", "English");
		        jbody.put("state", "NA");
		        jbody.put("profileImageId", "null");
		        jbody.put("preferredChannel", "NA");
		        jbody.put("kycDocumentId", "NA");
		        jbody.put("kycDocumentVal", "NA");
		        jbody.put("kycDocumentType", "NA");
		        jbody.put("kycDocumentIssuedDate", "NA");
		        jbody.put("kycDocumentExpiryDate", "NA");
		        jbody.put("password", "NA");
		        jbody.put("transactionPin", "NA");
		        jbody.put("otp", "NA");
		        jbody.put("bvn", request.has("bvn")? request.getString("bvn"):"");
		        jbody.put("nin", request.has("nin")?request.getString("nin"):"");
		        
		        
		        JSONArray security = new JSONArray(); 
		    	JSONObject sec1 = new JSONObject();
		    	sec1.put("id","111" );
		    	sec1.put("securityanswer","111" );
		    	JSONObject sec2 = new JSONObject();
		    	sec2.put("id","111" );
		    	sec2.put("securityanswer","111" );
		    	JSONObject sec3 = new JSONObject();
		    	sec3.put("id","111" );
		    	sec3.put("securityanswer","111" );
		    	
		    	security.put(sec1);
		    	security.put(sec2);
		    	security.put(sec3);
		    	
		    	jbody.put("security", security);
		    	
		    	
		        
			
			
			
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
			System.out.println("TURN-UP-TIME: [wallet accountOpen]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(request);

			logger.info("TURN-UP-TIME: [accountOpen]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][ wallet accountOpen][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		//{"respdesc":"SUCCESS","accountno":"1611329446","respcode":"00"}

		return resp;

	}
	
	public static JSONObject setMpin(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {

			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", "USSD");
		        jheader.put("requestType", "NONFINBF");
		        jheader.put("macAddress", "");
		        
		        
		        jbody.put("userId", request.getString("user"));
		        jbody.put("newmpin", request.getString("newmpin"));
		      
		        
		        
		        JSONArray security = new JSONArray(); 
		    	JSONObject sec1 = new JSONObject();
		    	sec1.put("id","111" );
		    	sec1.put("securityanswer","111" );
		    	JSONObject sec2 = new JSONObject();
		    	sec2.put("id","111" );
		    	sec2.put("securityanswer","111" );
		    	JSONObject sec3 = new JSONObject();
		    	sec3.put("id","111" );
		    	sec3.put("securityanswer","111" );
		    	
		    	security.put(sec1);
		    	security.put(sec2);
		    	security.put(sec3);
		    	
		    	jbody.put("security", security);
		    	
		    	
		        
			
			
			
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
		    	
				System.out.println("TURN-UP-TIME: [setMpin]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
				resp =new EmbedlyServiceCaller().callService(request);

				logger.info("TURN-UP-TIME: [setMpin]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][accountOpen][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		//{"respdesc":"SUCCESS","accountno":"1611329446","respcode":"00"}

		return resp;

	}
	
	
	
	public static JSONObject fetchNIN(String  nin,String userid)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {

			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", "USSD");
		        jheader.put("requestType", "NONFINBF");
		        jheader.put("userId", userid);
		        
		        
		        jbody.put("userId", userid);
		        jbody.put("nin", nin);
		  
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
		    	
				System.out.println("TURN-UP-TIME: [fetchNIN]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
				resp =new EmbedlyServiceCaller().callService(requestJSON);

				logger.info("TURN-UP-TIME: [fetchNIN]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][fetchNIN][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		//{"respdesc":"SUCCESS","accountno":"1611329446","respcode":"00"}

		return resp;

	}
	
	
	public static JSONObject fetchBVN(String  bvn,String userid)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {

			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", "USSD");
		        jheader.put("requestType", "NONFINBF");
		        jheader.put("userId", userid);
		        
		        
		        jbody.put("BVN", bvn);
		        jbody.put("Reference", "");
		      
		        
		        
		   
			
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
		    	
				System.out.println("TURN-UP-TIME: [fetchBVN]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
				resp =new EmbedlyServiceCaller().callService(requestJSON);

				logger.info("TURN-UP-TIME: [accountOpen]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][fetchBVN][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		//{"respdesc":"SUCCESS","accountno":"1611329446","respcode":"00"}

		return resp;

	}
	
	
	
	
	
	
	
	public static JSONObject walletEnq(String  benMobile,String userid)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {

			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", "USSD");
		        jheader.put("requestType", "FIN");
		        jheader.put("userId", userid);
		        
		        
		        jbody.put("mobileNumber", benMobile);
		  
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
		    	
				System.out.println("TURN-UP-TIME: [walletEnq]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
				resp =new EmbedlyServiceCaller().callService(requestJSON);

				logger.info("TURN-UP-TIME: [walletEnq]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][walletEnq][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		//{"respdesc":"SUCCESS","accountno":"1611329446","respcode":"00"}

		return resp;

	}
	
	public static JSONObject walletToWallet_transfer(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {

			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", "USSD");
		        jheader.put("requestType", "FIN");
		        jheader.put("userId", request.getString("mobile")  );
		        
		        
		        jbody.put("mobileNumber",  request.getString("mobile") );
		        jbody.put("debitAccount",  request.getString("debitAccount") );
		        jbody.put("debitAccountName",  request.getString("debitAccountName") );
		        jbody.put("creditMobile",  request.getString("creditMobile") );
		        jbody.put("creditAccount",  request.getString("creditAccount") );
		        jbody.put("creditAccountName",  request.getString("creditAccountName") );
		        jbody.put("transactionAmount",  request.getString("amount") );
		        jbody.put("currency",  "NGN");
		        jbody.put("narration", "NGN" );
		        jbody.put("drCurrency",  "NGN" );
		        jbody.put("crCurrency","NGN" );
		        
		        JSONObject walletAuthorization=new JSONObject();
		        walletAuthorization.put("userId", request.getString("mobile") );
		        walletAuthorization.put("serviceCode", "CUSWAL2WAL");
		        walletAuthorization.put("serviceType", "FINANCIAL");
		        walletAuthorization.put("amount", request.getString("amount") );
		        walletAuthorization.put("txnPin", request.getString("txnPin") );
		        
		        jbody.put("walletAuthorization", walletAuthorization);
		        
		        
		  
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
		    	
				System.out.println("TURN-UP-TIME: [walletEnq]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
				resp =new EmbedlyServiceCaller().callService(requestJSON);

				logger.info("TURN-UP-TIME: [walletEnq]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][walletEnq][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}


		return resp;

	}
	
	
	
	public static JSONObject ownBankEnq(String  benAcc,String userid)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {

			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", "USSD");
		        jheader.put("requestType", "FIN");
		        jheader.put("userId", userid);
		        
		        
		        jbody.put("userId",userid);
		        jbody.put("accountNumber",benAcc);
		        jbody.put("bankCode","050");
		        jbody.put("countryId","02");
		  
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
		    	
				System.out.println("TURN-UP-TIME: [ownBankEnq]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
				resp =new EmbedlyServiceCaller().callService(requestJSON);
				JSONObject  data=new JSONObject();
				resp.put("accountname", "AMARACHI GRACE EZENWANNE");
				data.put("accountname", "AMARACHI GRACE EZENWANNE");
				data.put("accountnumber", "1020101122");
				resp.put("respcode", "00");
				resp.put("data", data);
				
				logger.info("TURN-UP-TIME: [ownBankEnq]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][ownBankEnq][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}


		return resp;

	}
	
	
	
	public static JSONObject walletToOwnBank(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {

			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", "USSD");
		        jheader.put("requestType", "FIN");
		        jheader.put("userId", request.getString("mobile")  );
		        
		        
		        jbody.put("mobileNumber",  request.getString("mobile") );
		        jbody.put("amount",  request.getString("txnamount") );
		        jbody.put("drAccount",  request.getString("draccount") );
		        jbody.put("fromAcctName",  request.getString("fromacctname") );
		        jbody.put("beneficiaryAccount",  request.getString("beneficiaryaccount") );
		        jbody.put("beneficiaryName",  request.getString("beneficiaryname") );
		        jbody.put("transactionAmount",  request.getString("txnamount") );
		        jbody.put("currency",  "NGN");
		        jbody.put("narration", "NGN" );
		        jbody.put("drcurrency",  "NGN" );
		        jbody.put("crcurrency","NGN" );
		        
		        JSONObject walletAuthorization=new JSONObject();
		        walletAuthorization.put("userId", request.getString("mobile") );
		        walletAuthorization.put("serviceCode", "CUSWAL2OWN");
		        walletAuthorization.put("serviceType", "FINANCIAL");
		        walletAuthorization.put("amount", request.getString("txnamount") );
		        walletAuthorization.put("txnPin", request.getString("pin") );
		        
		        jbody.put("walletAuthorization", walletAuthorization);
		        
		        
		  
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
		    	
				System.out.println("TURN-UP-TIME: [walletToOwnBank]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
				resp =new EmbedlyServiceCaller().callService(requestJSON);

				logger.info("TURN-UP-TIME: [walletToOwnBank]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][walletToOwnBank][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}


		return resp;

	}
	
	

	public static JSONObject fetchtelco(String userid)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {

			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", "USSD");
		        jheader.put("requestType", "NONFINAF");
		        jheader.put("userId", userid);
		        
		        
		        jbody.put("userId", userid);
		  
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
		    	
				System.out.println("TURN-UP-TIME: [fetchtelco]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
				resp =new EmbedlyServiceCaller().callService(requestJSON);

				logger.info("TURN-UP-TIME: [fetchtelco]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][fetchtelco][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		//{"respdesc":"SUCCESS","accountno":"1611329446","respcode":"00"}

		return resp;

	}
	
	public static JSONObject getdataBoundles(String userid,String operate,String BOUNBLE_TYPE)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {
			System.out.println("Requested boundle category"+BOUNBLE_TYPE);
			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", "USSD");
		        jheader.put("requestType", "NONFINAF");
		        jheader.put("userId", userid);
		        
		        
		        jbody.put("bndlOperator", operate);
		  
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
		    	
				System.out.println("TURN-UP-TIME: [getdataBoundles]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
				resp =new EmbedlyServiceCaller().callService(requestJSON);
				
				logger.info("TURN-UP-TIME: [getdataBoundles]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
				System.out.println("[ServiceRequestClient][getdataBoundles][RESPONSE:] ["+resp+"]");
				if("00".equals(resp.getString("responseCode"))) {
					JSONArray finaldata=new JSONArray();
					JSONArray  received=new JSONArray();
					
					received=resp.getJSONArray("data");
					for (int i = 0; i < received.length(); i++) {
						JSONObject jsonObject=new JSONObject();
						jsonObject=received.getJSONObject(i);
						if(BOUNBLE_TYPE.equals(jsonObject.getString("bndlCategory").toUpperCase())) {
							System.out.println(jsonObject.getString("bndlCategory").toUpperCase());
							JSONObject jsonObject1=new JSONObject();
							jsonObject1.put("amount", jsonObject.getString("amount"));
							jsonObject1.put("dataplanDesc", jsonObject.getString("dataplanDesc"));
							jsonObject1.put("dataPlan", jsonObject.getString("dataPlan"));
							finaldata.put(jsonObject1);
							System.out.println(finaldata);
						}
						
						
					}
					resp.put("data", finaldata);
					
				}	
			System.out.println("[ServiceRequestClient][getdataBoundles][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		//{"respdesc":"SUCCESS","accountno":"1611329446","respcode":"00"}

		return resp;

	}
	
	public static JSONObject buyAirtime(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {

			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", "USSD");
		        jheader.put("requestType", "FIN");
		        jheader.put("userId", request.getString("mobile")  );
		        
		        
		        jbody.put("userId",  request.getString("mobile") );
		        jbody.put("drAccount",  request.getString("debitAccount") );
		        jbody.put("drAccountName",  request.getString("debitAccountName") );
		        jbody.put("creditMobile",  request.getString("creditMobile") );
		        jbody.put("rechargeMobile",  request.getString("rechargeMobile") );
		        jbody.put("mobileNetwork",  request.getString("mobileNetwork") );
		        jbody.put("amount",  request.getString("amount") );
		        jbody.put("currency",  "NGN");
		        jbody.put("narration", "narration" );
		        jbody.put("drCurrency",  "NGN" );
		        jbody.put("crCurrency","NGN" );
		        
		        JSONObject walletAuthorization=new JSONObject();
		        walletAuthorization.put("userId", request.getString("mobile") );
		        walletAuthorization.put("serviceCode", "CUSAIRTIME");
		        walletAuthorization.put("serviceType", "FINANCIAL");
		        walletAuthorization.put("amount", request.getString("amount") );
		        walletAuthorization.put("txnPin", request.getString("txnPin") );
		        
		        jbody.put("walletAuthorization", walletAuthorization);
		        
		        
		  
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
		    	
				System.out.println("TURN-UP-TIME: [buyAirtime]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
				resp =new EmbedlyServiceCaller().callService(requestJSON);

				logger.info("TURN-UP-TIME: [buyAirtime]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][buyAirtime][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}


		return resp;

	}
	
	
	
	

	public static JSONObject buyData(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {

			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", "USSD");
		        jheader.put("requestType", "FIN");
		        jheader.put("userId", request.getString("mobile")  );
		        
		        
		     
		        
		        jbody.put("userId",  request.getString("mobile") );
		        jbody.put("drAccount",  request.getString("draccount") );
		        jbody.put("drAccountName",  request.getString("debitAccountName") );
		        jbody.put("creditMobile",  request.getString("creditMobile") );
		        jbody.put("rechargeMobile",  request.getString("rechargeMobile") );
		        jbody.put("dataplan",  request.getString("dataplan") );
		        jbody.put("dataplandesc",  request.getString("dataplandesc") );
		        
		        jbody.put("mobileNetwork",  request.getString("network") );
		        jbody.put("amount",  request.getString("txnamount") );
		        jbody.put("currency",  "NGN");
		        jbody.put("narration", "narration" );
		        jbody.put("drCurrency",  "NGN" );
		        jbody.put("crCurrency","NGN" );
		        
		        JSONObject walletAuthorization=new JSONObject();
		        walletAuthorization.put("userId", request.getString("mobile") );
		        walletAuthorization.put("serviceCode", "CUSAIRDATA");
		        walletAuthorization.put("serviceType", "FINANCIAL");
		        walletAuthorization.put("amount", request.getString("txnamount") );
		        walletAuthorization.put("txnPin", request.getString("pin") );
		        
		        jbody.put("walletAuthorization", walletAuthorization);
		        
		        
		  
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
		    	
				System.out.println("TURN-UP-TIME: [buyData]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
				resp =new EmbedlyServiceCaller().callService(requestJSON);

				logger.info("TURN-UP-TIME: [buyData]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][buyData][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}


		return resp;

	}
	
	
	
	
	

	public static JSONObject loadBank(String userid)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {

			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", "USSD");
		        jheader.put("requestType", "NONFIN");
		        jheader.put("userId", userid);
		        
		        
		        jbody.put("userId",userid);
		     
		  
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
		    	
				System.out.println("TURN-UP-TIME: [loadBank]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
				resp =new EmbedlyServiceCaller().callService(requestJSON);

				logger.info("TURN-UP-TIME: [loadBank]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][loadBank][RESPONSE:] ["+resp+"]");
			
			
			
			if("00".equals(resp.getString("responseCode"))) {
				JSONArray finaldata=new JSONArray();
				JSONArray  received=new JSONArray();
				
				received=resp.getJSONObject("data").getJSONArray("banksdata");
				for (int i = 0; i < received.length(); i++) {
					JSONObject jsonObject=new JSONObject();
					jsonObject=received.getJSONObject(i);
					
						JSONObject jsonObject1=new JSONObject();
						jsonObject1.put("cbncode", jsonObject.getString("nibssCode"));
						jsonObject1.put("bname", jsonObject.getString("bankName"));
						finaldata.put(jsonObject1);
					
					
					
				}
				resp.put("data", finaldata);
				
			}	
			
			System.out.println("[ServiceRequestClient][loadBank][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}


		return resp;

	}
	

	public static JSONObject otherBankACCNameEnq(JSONObject json)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {

			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", "USSD");
		        jheader.put("requestType", "FIN");
		        jheader.put("userId", json.getString("mobile"));
		        
		        
		        jbody.put("userId",json.getString("mobile"));
		        jbody.put("accountNumber",json.getString("beneficiaryaccount"));
		        jbody.put("countryId",json.getString("countryId"));
		        jbody.put("bankCode",json.getString("bankcode"));
		     
		  
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
		    	
				System.out.println("TURN-UP-TIME: [otherBankACCNameEnq]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
				resp =new EmbedlyServiceCaller().callService(requestJSON);

				logger.info("TURN-UP-TIME: [otherBankACCNameEnq]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][otherBankACCNameEnq][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}


		return resp;

	}
	
	
	
	
	
	
	public static JSONObject walletToOtherBank(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {

			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", "USSD");
		        jheader.put("requestType", "FIN");
		        jheader.put("userId", request.getString("mobile")  );
		        
		        
		        
		        
//		        requestJSON.put("mobile", mobileNo);
//				requestJSON.put("BeneficiaryAccountNumber", getJsonData(storeData, "BENIF_ACC_NO"));
//				requestJSON.put("BeneficiaryAccountName", getJsonData(storeData, "BENIF_ACC_NAME"));
//				requestJSON.put("TransactionLocation", "Lagos");
//				requestJSON.put("txnamount", getJsonData(storeData, "AMOUNT"));
//				requestJSON.put("pin", getJsonData(storeData, "PIN"));
//				requestJSON.put("beneficiaryaccount", getJsonData(storeData, "BENIF_ACC_NO"));
//				requestJSON.put("beneficiaryname", getJsonData(storeData, "BENIF_ACC_NAME")); 
//				requestJSON.put("bankcode", getJsonData(storeData, "GET_BANK_CODE"));
//				requestJSON.put("draccount", getJsonData(storeData, "ACC_NO"));
//				requestJSON.put("walletholdername", Walletservicemanager.getcustomerName(mobileNo));
//				
		        
				jbody.put("userId",  request.getString("mobile") );
				jbody.put("amount",  request.getString("txnamount") );
		        jbody.put("mobileNumber",  request.getString("mobile"));
		        jbody.put("drAccount",  request.getString("draccount") );
		        jbody.put("fromAcctName",  request.getString("walletholdername") );
		        jbody.put("beneficiaryAccount",  request.getString("beneficiaryaccount") );
		        jbody.put("beneficiaryName",  request.getString("beneficiaryname") );
		        jbody.put("beneficiaryBankCode",  request.getString("bankcode") );
		        jbody.put("kycLevel",  "01" );
		        jbody.put("currency",  "NGN");
		        jbody.put("narration", "NGN" );
		        jbody.put("drcurrency",  "NGN" );
		        jbody.put("crcurrency","NGN" );
		        
		        JSONObject walletAuthorization=new JSONObject();
		        walletAuthorization.put("userId", request.getString("mobile") );
		        walletAuthorization.put("serviceCode", "CUSWAL2OTHAC");
		        walletAuthorization.put("serviceType", "FINANCIAL");
		        walletAuthorization.put("amount", request.getString("txnamount") );
		        walletAuthorization.put("txnPin", request.getString("pin") );
		        
		        jbody.put("walletAuthorization", walletAuthorization);
		        
		        
		  
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
		    	
				System.out.println("TURN-UP-TIME: [walletToOtherBank]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
				resp =new EmbedlyServiceCaller().callService(requestJSON);

				logger.info("TURN-UP-TIME: [walletToOtherBank]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][walletToOtherBank][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}


		return resp;

	}
	
	
	public static JSONObject fetchBillercat(String userid)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		JSONObject requestJSON = new JSONObject();
		JSONObject jheader = new JSONObject();
		JSONObject jbody = new JSONObject();
		try {

			 jheader.put("ip", "NA");
				jheader.put("imeiNo" , "NA");
				jheader.put("serialNo" , "NA");
		        jheader.put("version", "V.1.0.0");
				jheader.put("deviceType" , "NA");
				jheader.put("osType" , "NA");
		        jheader.put("channel", "USSD");
		        jheader.put("requestType", "NONFINAF");
		        jheader.put("userId", userid);
		        
		        
		        jbody.put("userId", userid);
		  
		    	requestJSON.put("jheader", jheader);
		    	requestJSON.put("jbody", jbody);
			
			
			
		    	
				System.out.println("TURN-UP-TIME: [fetchBiller]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
				resp =new EmbedlyServiceCaller().callService(requestJSON);

				logger.info("TURN-UP-TIME: [fetchBiller]" +" TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
				
				
				if("00".equals(resp.getString("responseCode"))) {
					JSONArray finaldata=new JSONArray();
					JSONArray  received=new JSONArray();
					
					received=resp.getJSONArray("data");
					for (int i = 0; i < received.length(); i++) {
						JSONObject jsonObject=new JSONObject();
						jsonObject=received.getJSONObject(i);
						
							JSONObject jsonObject1=new JSONObject();
							jsonObject1.put("catId", jsonObject.getString("catId"));
							jsonObject1.put("name", jsonObject.getString("name"));
							finaldata.put(jsonObject1);
						
						
						
					}
					resp.put("data", finaldata);
					
				}	
				
				
			System.out.println("[ServiceRequestClient][fetchBiller][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		//{"respdesc":"SUCCESS","accountno":"1611329446","respcode":"00"}

		return resp;

	}
	
	
	
	
	
	//FBN Service 
	public static JSONObject getwalletbal(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			
			
			JSONObject jrequest = new JSONObject();
			JSONObject jheader = new JSONObject();

			jheader.put("userid", request.getString("mobile"));
			jheader.put("ip", "102.212.247.210");
			jheader.put("timestamp", System.currentTimeMillis()+"");
			jheader.put("requestType", "GET_WALLET_BY_AC_NUMBER");
			jheader.put("channel", request.getString("channel"));
			jrequest.put("jheader", jheader);

			JSONObject jbody = new JSONObject();

			jbody.put("accountNumber", request.getString("accountno"));

			jrequest.put("jbody", jbody);
			
			System.out.println("[ServiceRequestClient][getwalletbal][REQUEST:] ["+jrequest+"]");
			
			System.out.println("TURN-UP-TIME: [getwalletbal]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(jrequest);
			logger.info("TURN-UP-TIME: [getwalletbal]" +" getwalletbal TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][getwalletbal][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

	

		return resp;

	}

	//requestJSON.put("requesttype", "STMT");

	public static JSONObject getwalletministatement(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			request.put("requesttype", "STMT");
			System.out.println("[ServiceRequestClient][getwalletministatement][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [getwalletministatement]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [getwalletministatement]" +" getwalletministatement TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][getwalletministatement][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		//{"respdesc":"SUCCESS","accountno":"1611329446","respcode":"00"}

		return resp;

	}

	//requestJSON.put("requesttype", "TRANSAC");

	public static JSONObject buyairtimeordata(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {
			System.out.println("[ServiceRequestClient][buyairtimeordata][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [buyairtimeordata]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			//resp =WalletINSWPaybillServiceCaller.route(request);
			logger.info("TURN-UP-TIME: [buyairtimeordata]" +" wallettowallettransfer TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][buyairtimeordata][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}

	
	
	public static JSONObject standingwallettowallettransferrequest(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		
		try {

			request.put("requesttype", "CREATERECURRINGPAYMENT");
			System.out.println("[ServiceRequestClient][standingwallettowallettransferrequest][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [wallettowallettransfer]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("request===>"+request);
			resp =new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [standingwallettowallettransferrequest]" +" standingwallettowallettransferrequest TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][standingwallettowallettransferrequest][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}
	
	
	public static JSONObject WalletStateCollections(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		request = new JSONObject();
		try {

			
			System.out.println("[ServiceRequestClient][WalletStateCollections][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [WalletStateCollections]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp = new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [WalletStateCollections]" +" WalletStateCollections TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][WalletStateCollections][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}
	
	public static JSONObject walletselfAccountTrasnfer(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			request.put("requesttype", "WALLET2WALLET");
			System.out.println("[ServiceRequestClient][walletselfAccountTrasnfer][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [walletselfAccountTrasnfer]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("request===>"+request);
			resp =new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [wallettowallettransfer]" +" walletselfAccountTrasnfer TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][walletselfAccountTrasnfer][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}


	public static JSONObject wallettofbnacctransferrequest(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			request.put("requesttype", "WALLET2OWNBANK");
			System.out.println("[ServiceRequestClient][wallettofbnacctransferrequest][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [wallettofbnacctransferrequest]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [wallettofbnacctransferrequest]" +" wallettofbnacctransferrequest TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][wallettofbnacctransferrequest][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}
	
	public static JSONObject standingwallettofbnacctransferrequest(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			request.put("requesttype", "CREATERECURRINGPAYMENT");
			System.out.println("[ServiceRequestClient][standingwallettofbnacctransferrequest][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [standingwallettofbnacctransferrequest]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp = new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [standingwallettofbnacctransferrequest]" +" standingwallettofbnacctransferrequest TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][standingwallettofbnacctransferrequest][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}
	
	
	
	
	
	

	public static JSONObject wallettoniptransferrequest(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			request.put("requesttype", "WALLET2OTHERBANK");
			System.out.println("[ServiceRequestClient][wallettoniptransferrequest][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [wallettoniptransferrequest]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			String mobile=request.getString("mobile") ;
			
			resp =new EmbedlyServiceCaller().callService(request);
			
			logger.info("TURN-UP-TIME: [wallettoniptransferrequest]" +" wallettoniptransferrequest TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][wallettoniptransferrequest][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}
	
	public static JSONObject standingwallettoniptransferrequest(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			request.put("requesttype", "CREATERECURRINGPAYMENT");
			System.out.println("[ServiceRequestClient][standingwallettoniptransferrequest][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [standingwallettoniptransferrequest]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [standingwallettoniptransferrequest]" +" standingwallettoniptransferrequest TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][standingwallettoniptransferrequest][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}


	public static JSONObject walletToOtherWalletTransferRequest(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			request.put("requesttype", "WALLET2OTHERWALLET");
			System.out.println("[ServiceRequestClient][wallettoniptransferrequest][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [wallettoniptransferrequest]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [wallettoniptransferrequest]" +" wallettoniptransferrequest TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][wallettoniptransferrequest][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}
	
	public static JSONObject standingwalletToOtherWalletTransferRequest(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			request.put("requesttype", "CREATERECURRINGPAYMENT");
			System.out.println("[ServiceRequestClient][standingwalletToOtherWalletTransferRequest][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [standingwalletToOtherWalletTransferRequest]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [standingwalletToOtherWalletTransferRequest]" +" standingwalletToOtherWalletTransferRequest TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][standingwalletToOtherWalletTransferRequest][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}
	
	public static JSONObject  standingpaybillRequest(JSONObject request)
	{

		JSONObject resp=null;
		try {

			request.put("requesttype", "CREATERECURRINGPAYMENT" );
			logger.debug("[ServiceRequestClient][standingpaybillRequest][REQUEST:] ["+request+"]");
			resp =new EmbedlyServiceCaller().callService(request);		
			logger.debug("[ServiceRequestClient][standingpaybillRequest][RESPONSE:] ["+resp+"]");
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return resp;
	}

	public static JSONObject standingairtimedatarecharge(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			request.put("requesttype", "CREATERECURRINGPAYMENT");
			System.out.println("[ServiceRequestClient][standingairtimedatarecharge][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [airtimedatarecharge]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp = new EmbedlyServiceCaller().callService(request);			
			logger.info("TURN-UP-TIME: [standingairtimedatarecharge]" +" standingairtimedatarecharge TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][standingairtimedatarecharge][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}


	public static JSONObject standinginstrustionbuyairtime(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {
			request.put("requesttype", "CREATERECURRINGPAYMENT");
			
			System.out.println("[ServiceRequestClient][standinginstrustionbuyairtime][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [standinginstrustionbuyairtime]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp = new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [standinginstrustionbuyairtime]" +" wallettowallettransfer TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][standinginstrustionbuyairtime][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}


	
	

	public static JSONObject getBillers(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		String str=null;
		try {

			request.put("requesttype", "BILLERS");
			System.out.println("[ServiceRequestClient][getBillers][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [getBillers]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			str =new EmbedlyServiceCaller().callService(request).toString();
			//  str =hardcoderesponse.hardcodegetbillers().toString().replaceAll("\\|", "");
			resp=new JSONObject(str);
			logger.info("TURN-UP-TIME: [getBillers]" +" getBillers TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][getBillers][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}

	public static JSONObject getBillerspkagenew(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		String str=null;
		try {
			System.out.println("=============");
			request.put("requesttype", "BILLERCPACKAGES");

			System.out.println("[ServiceRequestClient][getBillers][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [getBillers]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			str =new EmbedlyServiceCaller().callService(request).toString();
			//  str =hardcoderesponse.hardcodegetbillers().toString().replaceAll("\\|", "");
			resp=new JSONObject(str);
			logger.info("TURN-UP-TIME: [getBillers]" +" getBillers TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][getBillers][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}
	public static JSONObject getBillerspackg(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			request.put("requesttype", "BILLERCPACKAGES");
			System.out.println("[ServiceRequestClient][getBillerspackg][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [getBillerspackg]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [getBillerspackg]" +" getBillerspackg TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][getBillerspackg][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}

	public static JSONObject paybillNameEnq(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			request.put("requesttype", "PAYBILLNAMEENQ");
			System.out.println("[ServiceRequestClient][paybillNameEnq][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [paybillNameEnq]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [paybillNameEnq]" +" paybillNameEnq TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][paybillNameEnq][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}

	public static JSONObject ownBankAcctToWalletFunding(JSONObject requestJSON) {
		long stime = System.currentTimeMillis();
		JSONObject responseJSON = new JSONObject();
		try {
			responseJSON.put("respcode", "02");
			responseJSON.put("respdesc", "Something Went Wrong.Please Try again.");

			requestJSON.put("requesttype", "OWNBANKTOWALLETFUND");
			logger.debug("Username ["+requestJSON.getString("mobile")+"] Reqest [" + requestJSON+"]");
			logger.debug("[ServiceRequestClient][ownBankAcctToWalletFunding][REQUEST:] ["+requestJSON+"]");
			logger.debug("TURN-UP-TIME: [ownBankAcctToWalletFunding]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			responseJSON =new EmbedlyServiceCaller().callService(requestJSON);
			
			logger.debug("TURN-UP-TIME: [getTelcoPackages]" +" getTelcoPackages TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][ownBankAcctToWalletFunding][RESPONSE:] ["+responseJSON+"]");


		}catch (Exception e) {
			e.printStackTrace();
		}
		return responseJSON;
	}



	public static JSONObject getTelcoPackages(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			request.put("requesttype", "OPERATORDATAPLANS");
			System.out.println("[ServiceRequestClient][getTelcoPackages][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [getTelcoPackages]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			//resp =hardcoderesponse.getdataplanes();
			logger.info("TURN-UP-TIME: [getTelcoPackages]" +" getTelcoPackages TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][getTelcoPackages][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}


	public static JSONObject getdataPlane(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			request.put("requesttype", "DATAPLANDET");
			System.out.println("[ServiceRequestClient][getdataPlane][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [getdataPlane]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			//   resp =Hardcorderesponce.getdataplanes(request);
			logger.info("TURN-UP-TIME: [getdataPlane]" +" getdataPlane TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][getdataPlane][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}

	public static JSONObject airtimedatarecharge(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			request.put("requesttype", "DATARECHARGE");
			System.out.println("[ServiceRequestClient][airtimedatarecharge][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [airtimedatarecharge]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [airtimedatarecharge]" +" airtimedatarecharge TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][airtimedatarecharge][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}



	public static JSONObject bet9jacustomervalidate(JSONObject request)
	{
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {

			request.put("requesttype", "BET9JACUSTVALIDATION");
			request.put("reqtype", "BET9JACUSTVALIDATION");
			System.out.println("[ServiceRequestClient][bet9ja Customer Validate][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [bet9ja Customer Validate]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [bet9ja Customer Validate]" +" bet9ja Customer Validate TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][bet9ja Customer Validate][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;

	}

	public static JSONObject bet9jaDeposit(JSONObject request) {
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {



			request.put("requesttype", "BET9JACUSTDEPOSIT");
			request.put("reqtype", "BET9JACUSTDEPOSIT");
			System.out.println("[ServiceRequestClient][bet9ja Deposit][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [bet9ja Deposit]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [bet9ja Deposit]" +" bet9ja Deposit TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][bet9ja Deposit][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;
	}

	public static JSONObject bet9jaSaveCardDeposit(JSONObject request) {
		long stime = System.currentTimeMillis();
		JSONObject resp=null;
		try {



			request.put("requesttype", "CHARGE_AUTH");
			System.out.println("[ServiceRequestClient][bet9ja SaveCard Deposit][REQUEST:] ["+request+"]");
			System.out.println("TURN-UP-TIME: [bet9ja SaveCard Deposit]" +" REQUEST CONNECT START ["+(System.currentTimeMillis()-stime)+"]");
			resp =new EmbedlyServiceCaller().callService(request);
			logger.info("TURN-UP-TIME: [bet9ja SaveCard Deposit]" +" bet9ja SaveCard Deposit TOTAL TIME ["+(System.currentTimeMillis()-stime)+"]");
			System.out.println("[ServiceRequestClient][bet9ja SaveCard Deposit][RESPONSE:] ["+resp+"]");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resp;
	}

	public static JSONObject  getCustDetailsByAcc(JSONObject request)
	{
		JSONObject response = null;
		try {
			request.put("requesttype", "OWNBANKACCTENQ");
			System.out.println("[ServiceRequestClient][getCustDetailsByAcc][REQUEST:] ["+request+"]");
			response =new EmbedlyServiceCaller().callService(request);
			System.out.println("[ServiceRequestClient][getCustDetailsByAcc][RESPOSE:] ["+response.toString()+"]");
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return response;
	}
	
	public static JSONObject  cashoutfee(JSONObject request)
	{
		JSONObject response = null;
		try {
			request.put("requesttype", "CASHOUTFEEINFO");
			System.out.println("[ServiceRequestClient][cashoutfee][REQUEST:] ["+request+"]");
			response =new EmbedlyServiceCaller().callService(request);
			System.out.println("[ServiceRequestClient][cashoutfee][RESPOSE:] ["+response.toString()+"]");
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return response;
	}
	
	public static JSONObject  successCashWithdrawalToken(JSONObject request)
	{
		JSONObject response = null;
		try {
			request.put("requesttype", "CASHOUTTOKENGEN");
			System.out.println("[ServiceRequestClient][successCashWithdrawalToken][REQUEST:] ["+request+"]");
			response =new EmbedlyServiceCaller().callService(request);
			System.out.println("[ServiceRequestClient][successCashWithdrawalToken][RESPOSE:] ["+response.toString()+"]");
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return response;
	}

	public static JSONObject  verifyMerchantFee(JSONObject request)
	{
		JSONObject response = null;
		String merchantresp =null;
		try {
			
			request.put("requesttype", "FETCHMERCHANTFEE");
			System.out.println("[ServiceRequestClient][verifyMerchantFee][REQUEST:] ["+request+"]");
			merchantresp = new EmbedlyServiceCaller().callService(request).toString();
			System.out.println("[ServiceRequestClient][verifyMerchantFee][RESPOSE:] ["+merchantresp.toString()+"]");
			response=new JSONObject(merchantresp);
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return response;
	}

	public static JSONObject  merchantPaymentSuccess(JSONObject request)
	{
		JSONObject response = null;
		String merchantresp =null;
		try {
			
			request.put("requesttype", "WALLET2MERCHANT");
			System.out.println("[ServiceRequestClient][merchantPaymentSuccess][REQUEST:] ["+request+"]");
			merchantresp = new EmbedlyServiceCaller().callService(request).toString();
			System.out.println("[ServiceRequestClient][merchantPaymentSuccess][RESPOSE:] ["+merchantresp.toString()+"]");
			response=new JSONObject(merchantresp);
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return response;
	}
	
	public static JSONObject  oneacrCustomeridVerification(JSONObject request)
	{
		JSONObject response = null;
		String merchantresp =null;
		try {
			
			request.put("requesttype", "VALIDATEMERCUSTOMER");
			System.out.println("[ServiceRequestClient][oneacrCustomeridVerification][REQUEST:] ["+request+"]");
			merchantresp = new EmbedlyServiceCaller().callService(request).toString();
			System.out.println("[ServiceRequestClient][oneacrCustomeridVerification][RESPOSE:] ["+merchantresp.toString()+"]");
			response=new JSONObject(merchantresp);
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return response;
	}
	
	public static JSONObject  resendOtp(JSONObject request)
	{
		JSONObject response = null;
		String merchantresp =null;
		try {
			
			request.put("requesttype", "MIGRATECUSTOTPRESEND");
			System.out.println("[ServiceRequestClient][resendOtp][REQUEST:] ["+request+"]");
			merchantresp = new EmbedlyServiceCaller().callService(request).toString();
			System.out.println("[ServiceRequestClient][resendOtp][RESPOSE:] ["+merchantresp.toString()+"]");
			response=new JSONObject(merchantresp);
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return response;
	}
	
	public static JSONObject  getaccountfromMobile(String mobileno)
	{
		String responseString = null;
		JSONObject response=null;
		try {
			
			System.out.println("[ServiceRequestClient][getaccountfromMobile][mobileno:] ["+mobileno+"]");
//			responseString = new MobileToAccount().fetchAccountInfo(mobileno).toString();
//			responseString=hardcoderesponse.hardcoderesp("GET_ACCOUNTS");
			System.out.println("[ServiceRequestClient][getaccountfromMobile][RESPOSE:] ["+responseString+"]");
			response=new JSONObject(responseString);
		} catch (JSONException e) {
			e.printStackTrace();
		}
		
		return response;
	}






	public static String getacc(String mobileNo) {
		// TODO Auto-generated method stub
		return null;
	}






	public static JSONObject getaccountbyUsername(String username) {
		// TODO Auto-generated method stub
		return null;
	}






	public static JSONObject getcustInfo(String string) {
		// TODO Auto-generated method stub
		return null;
	}






	public static JSONObject getaccfornonreg(JSONObject request) {
		// TODO Auto-generated method stub
		return null;
	}
	
	}



