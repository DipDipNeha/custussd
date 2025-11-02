package scrap;

import org.json.JSONException;
import org.json.JSONObject;

import com.pscs.ussd.util.CommonServiceDao;

public class TestWork {
public static void main(String[] args) {
	//int n = 139;
	//Student [] a=new student[];
	
	
	
	String str="By Using Union Bank�s Loan Application Platform, I Irrevocably Indemnify The Bank Against Any Damage Or Loss Arising From Loan Disbursed To Me Via The Platform (see Unionbankng.com /loan Application For Full Details)";
	
	
	System.out.println("===="+str.substring(0, 116));
	System.out.println("===="+str.length());
	System.out.println("===="+str.substring(116, 216));
}

public static JSONObject  testcode()
{
	JSONObject resp=null;
	String str="{\"respdesc\":\"SUCCESS\",\"NIPENQDATA\":{\"kycLevel\":\"3\",\"destinationBankCode\":\"000016\",\"accountName\":\"ASOGBON,KEHINDE\",\"moduleCredentials\":null,\"requestModule\":null,"
			+ "\"sessionId\":\"000018181116105219000044878934\",\"accountNumber\":\"3019587032\",\"responseMessage\":\"Approved or completed successfully\",\"bankVerificationNumber\":\"22322049736\",\"channelCode\":3,\"responseCode\":\"00\"},\"respcode\":\"00\"}";
	
	
	try {
		resp=new JSONObject(str);
	} catch (JSONException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return resp;
}
}
