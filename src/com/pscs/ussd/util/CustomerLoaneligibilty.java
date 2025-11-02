package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.pscs.moneyx.clickatel.processor.SessionManger;
import com.pscs.moneyx.util.ConnectionHelper;

public class CustomerLoaneligibilty {

	public static boolean insertcustomerloanelibilty(org.json.JSONObject request) {
		boolean bool =false;
		Connection connection = null;//CUSTOMER_LOAN_ELIGIBILTY
		PreparedStatement pstmt = null;
		int rs = 0;
		boolean status = false;
		String customerid=null;
		String customername=null;
		String channel=null;
		String eligibleinterstrate=null;
		String eligibleloantenor=null;
		String eligible=null;
		String eligibleloanmaxamount=null;
		String monthlyinstaltmentamount=null;
		String accountnumber=null;
		int customerscore=0;
		String status1=null;
		String loaneligiltystatus=null;
		String mobileno=null;
		String payref=null;
		try {
			connection = ConnectionHelper.getConnection();
			connection.setAutoCommit(false);

			try {
				//mobileno = request.getString("mobile");
				payref = request.has("payref")?request.getString("payref"):"";
				accountnumber =request.has("accountnumber")?request.getString("accountnumber"):"";
				customername=request.has("customername")?request.getString("customername"):"";
				eligibleinterstrate=request.has("eligibleinterstrate")?request.getString("eligibleinterstrate"):"";
				eligibleloantenor=request.has("eligibleloantenor")?request.getString("eligibleloantenor"):"";
				eligible=request.has("eligible")?request.getString("eligible"):"";
				eligibleloanmaxamount=request.has("eligibleloanmaxamount")?request.getString("eligibleloanmaxamount"):"";
				monthlyinstaltmentamount=request.has("monthlyinstaltmentamount")?request.getString("monthlyinstaltmentamount"):"";
				customerscore=(int) (request.has("customerscore")?request.get("customerscore"):"");
				status1=request.has("status1")?request.getString("status1"):"";
				loaneligiltystatus=request.has("loaneligiltystatus")?request.getString("loaneligiltystatus"):"";
				mobileno=request.has("mobile")?request.getString("mobile"):"";
				customerid=request.has("customerid")?request.getString("customerid"):"";

			} catch (org.json.JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Mobileno:->"+mobileno +"total Request :"+request.toString());
			String Query = "insert into CUSTOMER_LOAN_ELIGIBILTY (SLO,CUSTOMER_NAME,CUSTOMERID,ELIGIBLEINTERESTRATE,ELIGIBLELOANTENOR,ELIGIBILITY,ELIGIBLEMAXLOANAMOUNT"
					+",MONTHLYINSTALLMENTAMOUNT,ACCOUNTNUMBER,CUSTOMERSCORE,STATUS,LOANELIGIBILITYSTATUS,TRANS_DATE,MOBILE_NO) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,sysdate,?)";
			pstmt = connection.prepareStatement(Query);
			pstmt.setString(1, payref);
			pstmt.setString(2, customername);
			pstmt.setString(3, customerid);
			pstmt.setString(4, eligibleinterstrate);
			pstmt.setString(5, eligibleloantenor);
			pstmt.setString(6, eligible);
			pstmt.setString(7, eligibleloanmaxamount);
			pstmt.setString(8, monthlyinstaltmentamount);
			pstmt.setString(9, accountnumber);
			pstmt.setInt(10, customerscore);
			pstmt.setString(11, "Y");
			pstmt.setString(12, loaneligiltystatus);
			pstmt.setString(13, mobileno);

			status = !pstmt.execute();
			connection.commit();
			System.out.println("Final Status ["+status+"]");
			return bool;
		} catch (SQLException ex) {
			try {
				connection.rollback();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
			return bool;
		}
		finally
		{
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}

	}
	
	public static boolean insertnoncustomerloanelibilty(String mobile,String account) {
		boolean bool =false;
		Connection connection = null;//CUSTOMER_LOAN_ELIGIBILTY
		PreparedStatement pstmt = null;
		int rs = 0;
		boolean status = false;
		String mobileno=null;
		String payref=null;
		try {
			connection = ConnectionHelper.getConnection();
			connection.setAutoCommit(false);

			String Query = "insert into CUSTOMER_LOAN_ELIGIBILTY (SLO,CUSTOMER_NAME,CUSTOMERID,ELIGIBLEINTERESTRATE,ELIGIBLELOANTENOR,ELIGIBILITY,ELIGIBLEMAXLOANAMOUNT"
					+",MONTHLYINSTALLMENTAMOUNT,ACCOUNTNUMBER,CUSTOMERSCORE,STATUS,LOANELIGIBILITYSTATUS,TRANS_DATE,MOBILE_NO) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,sysdate,?)";
			pstmt = connection.prepareStatement(Query);
			pstmt.setString(1, payref);
			pstmt.setString(2, SessionManger.getcustomername(mobile));
			pstmt.setString(3, SessionManger.getcustid(mobile));
			pstmt.setString(4, "");
			pstmt.setString(5, "");
			pstmt.setString(6, "");
			pstmt.setString(7, "");
			pstmt.setString(8, "");
			pstmt.setString(9, "");
			pstmt.setString(10, "");
			pstmt.setString(11, "N");
			pstmt.setString(12, "");
			pstmt.setString(13, mobileno);

			status = !pstmt.execute();
			connection.commit();
			System.out.println("Final Status ["+status+"]");
			return bool;
		} catch (SQLException ex) {
			try {
				connection.rollback();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
			return bool;
		}
		finally
		{
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}

	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

			String str="{\"respdesc\":\"SUCCESS\",\"preapprovedloandata\":{\"eligibilityStatusResponse\":{\"customerID\":\"003234693\",\"responseMessage\":\"Eligibility details successfully fetched for customer: 003234693\",\"responseCode\":\"00\"},\"eligibilityResponse\":[{\"eligibleInterestRate\":\".05\",\"eligibleLoanTenor\":\"3\",\"eligibility\":\"ELIGIBLE\","
					+ "\"eligibleMaxLoanAmount\":\"11103\",\"monthlyInstallmentAmount\":\"3701.31\",\"accountNumber\":\"0024208519\",\"customerScore\":0,\"status\":\"PRE-APPROVED\"}]},"
					+ "\"userstatus\":\"A\",\"isValid\":\"SUCCESS~NOSMS~OLD~others\",\"campaign_note\":\"NA\",\"segmentcode\":\"others\",\"respcode\":\"00\"}";
			
			try {
				JSONObject json=new JSONObject(str);
				System.out.println(json.getJSONObject("preapprovedloandata"));
				System.out.println(json.getJSONObject("preapprovedloandata").getJSONObject("eligibilityStatusResponse"));
				JSONObject getstatus=json.getJSONObject("preapprovedloandata").getJSONObject("eligibilityStatusResponse");
				JSONArray getjson=json.getJSONObject("preapprovedloandata").getJSONArray("eligibilityResponse");
				System.out.println("janaki-->"+getjson);
				JSONObject request=new JSONObject();
				for(int i = 0; i < getjson.length(); i++)
				{
				      JSONObject objects = getjson.getJSONObject(i);
				      System.out.println("objects "+objects);
				      String customerid=objects.getString("eligibleInterestRate");
				      System.out.println(customerid);
				     request.put("customerid",getstatus.getString("customerID"));
						//request.put("customername",SessionManger.getcustomername(getjson.getString("mobilno")));
						//request.put("customername",SessionManger.getcustomername(getjson.getString("mobile")));
						request.put("customername","testjanaki");
						request.put("eligibleinterstrate",objects.getString("eligibleInterestRate"));
						request.put("eligibleloantenor",objects.getString("eligibleLoanTenor"));
						request.put("eligible",objects.getString("eligibility"));
						request.put("eligibleloanmaxamount",objects.getString("eligibleMaxLoanAmount"));
						request.put("monthlyinstaltmentamount",objects.getString("monthlyInstallmentAmount"));
						request.put("accountnumber",objects.getString("accountNumber"));
						request.put("customerscore",objects.get("customerScore"));
						request.put("status1",objects.getString("status"));
				        request.put("loaneligiltystatus","Y");
				        request.put("mobile","2345555555555");
				       
				}
				
				
		        System.out.println(insertcustomerloanelibilty(request));
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			

	}
	
	public static boolean insertloanelibilty(String jsonrequest,String Mobile,String payref)
	{
		boolean status = false;
		
		try {
			JSONObject json=new JSONObject(jsonrequest);
			//System.out.println(json.getJSONObject("preapprovedloandata"));
			System.out.println(json.getJSONObject("eligibilityStatusResponse"));
			JSONObject getstatus=json.getJSONObject("eligibilityStatusResponse");
			JSONArray getjson=json.getJSONArray("eligibilityResponse");
			System.out.println("janaki-->"+getjson);
			JSONObject request=new JSONObject();
			for(int i = 0; i < getjson.length(); i++)
			{
			      JSONObject objects = getjson.getJSONObject(i);
			      System.out.println("objects "+objects);
			      String customerid=objects.getString("eligibleInterestRate");
			      System.out.println(customerid);
			     request.put("customerid",getstatus.getString("customerID"));
					//request.put("customername",SessionManger.getcustomername(getjson.getString("mobilno")));
					//request.put("customername",SessionManger.getcustomername(getjson.getString("mobile")));
					request.put("customername",SessionManger.getcustomername(Mobile));
					request.put("eligibleinterstrate",objects.getString("eligibleInterestRate"));
					request.put("eligibleloantenor",objects.getString("eligibleLoanTenor"));
					request.put("eligible",objects.getString("eligibility"));
					request.put("eligibleloanmaxamount",objects.getString("eligibleMaxLoanAmount"));
					request.put("monthlyinstaltmentamount",objects.getString("monthlyInstallmentAmount"));
					request.put("accountnumber",objects.getString("accountNumber"));
					request.put("customerscore",objects.get("customerScore"));
					request.put("status1",objects.getString("status"));
			        request.put("loaneligiltystatus","Y");
			        request.put("mobile",Mobile);
			        request.put("payref",payref);
			       
			}
			
			status= insertcustomerloanelibilty(request);
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return status;
	}
	
	public static  int updatedcustomeraccepta(String slon) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		int count=0;
		try {
			
			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			String Query1 ="UPDATE CUSTOMER_LOAN_ELIGIBILTY SET LOAN_ACCEPT =? WHERE SLO=?";
			
			
				pstmt = conn.prepareStatement(Query1);
				pstmt.setString(1, "A");
				pstmt.setString(2, slon);
				//pstmt.setString(2, mobileno);
			
			
			 count = pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException  ex) {
			try {
				conn.rollback();
			} catch (SQLException e) {
				e.printStackTrace();
			}
			ex.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return count;

	}
	

}
