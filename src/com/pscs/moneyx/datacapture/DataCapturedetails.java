package com.pscs.moneyx.datacapture;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.commons.lang3.ObjectUtils.Null;
import org.apache.log4j.Logger;
import org.json.JSONException;
import org.json.JSONObject;

import com.ibm.wsdl.util.StringUtils;
import com.pscs.moneyx.util.ConnectionHelper;

public class DataCapturedetails {

	static Logger logger = Logger.getLogger(DataCapturedetails.class);
	
	public static  JSONObject isvalidateRegisterthisMonth(String accountnumber,String customercode) {
		System.out.println("checkcustcode----->"+accountnumber+"-----"+customercode);
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String validate=null;
		String Query=null;
		JSONObject response=null;
		String customerName=null;
		try {
			response=new JSONObject();
			response.put("respcode", "09");
			response.put("respdesc", "This is not Primary Account Number Please try again!");
			conn = ConnectionHelper.getConnection();
			Query="select DECODE(TRUNC(DATE_CREATED,'MON'),TRUNC(SYSDATE,'MON'),'Y','N') OP from mob_customer_master where ID=(select CUST_ID from MOB_ACCT_DATA where ACCT_NO=? AND PRIM_FLAG='P')";
			System.out.println("hello");
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, accountnumber);
			rs = pstmt.executeQuery();
			if(rs.next()) 
			{
				validate=rs.getString(1);
				if("Y".equals(validate))
				{
					if(AccountExistornot(customercode))
					{
						response.put("respcode", "02");
						response.put("respdesc", "A/c already data captured");
					}
					else
					{
						customerName=getcustomername(customercode);
						response.put("respcode", "00");
						response.put("respdesc", "success");
						response.put("custname", customerName);
					}
				}
				else
				{
					response.put("respcode", "01");
					response.put("respdesc", "A/c not registered this month");
				}

			}
			
		} catch (SQLException  ex ) {

			ex.printStackTrace();
		}
		catch (JSONException  ex ) {

			ex.printStackTrace();
		}
		finally
		{
			Query=null;
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return response;

	}
	
	public static  boolean AccountExistornot(String customercode) {
		System.out.println("accounntcheck in accountexist :"+customercode);
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		int count=0;
		String Query=null;
		try {
			conn = ConnectionHelper.getConnection();

			Query="select count(*) from RMCODE_TBL where CUSTOMER=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, customercode);
			rs = pstmt.executeQuery();

			if(rs.next()) 
			{
				count=rs.getInt(1);
				if(count>0)
				{
					bool=true;
				}

			}
		} catch (SQLException  ex) {

			ex.printStackTrace();
		}
		finally
		{
			Query=null;
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		logger.debug("Boolean values::"+bool);
		return bool;

	}
	
	/*public static  String getBranchName(String branchcode) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		String branchname=null;
		String brn=null;
		String Query=null;
		try {
			conn = ConnectionHelper.getConnection();

			Query="select CLUSTER_NAME from CLUSTER_TBL where CLUSTER_ID=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, branchcode);
			rs = pstmt.executeQuery();
			//brn="NO";
			if(rs.next()) 
			{
				branchname=rs.getString(1);

			}
			if(branchname == null || branchname.length()==0)
			{
				branchname="NO";
			}
			//System.out.println("branchname-->"+branchname);
		} catch (SQLException  ex) {

			ex.printStackTrace();
		}
		finally
		{
			Query=null;
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return branchname;

	}*/
	
	
	public static  JSONObject getBranchName(String branchcode) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String branchname="";
		String Query=null;
		JSONObject response=null;
		try {
			response =new JSONObject();
			conn = ConnectionHelper.getConnection();

			Query="select CLUSTER_NAME from CLUSTER_TBL where CLUSTER_ID=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, branchcode);
			rs = pstmt.executeQuery();
			if(rs.next())
			{
			branchname=rs.getString(1);
			}


			if(branchname.length()>0)
			{
			response.put("respcode", "00");
			response.put("respdesc", "Success");
			response.put("branchname", branchname);
			}
			else
			{
			response.put("respcode", "01");
			response.put("respdesc", "Please enter a valid branch name!");
			}
			
		} catch (SQLException  ex) {

			ex.printStackTrace();
		}
		catch (JSONException  ex ) {

			ex.printStackTrace();
		}
		finally
		{
			Query=null;
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return response;

	}
	
	
	public static  String getCustomercode(String accountnumer) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String cust_code =null;;
		String Query=null;
		try {
			conn = ConnectionHelper.getConnection();

			Query="select CUSTOMER_CODE from MOB_CUSTOMER_MASTER where id=(select CUST_ID from MOB_ACCT_DATA where ACCT_NO=? AND PRIM_FLAG='P')";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, accountnumer);
			rs = pstmt.executeQuery();
			if(rs.next()) 
			{
				cust_code = rs.getString("CUSTOMER_CODE");

			}
			
		} catch (SQLException  ex) {

			ex.printStackTrace();
		}
		
		finally
		{
			Query=null;
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return cust_code;

	}
	
	public static  String getcustomername(String customercode) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String cust_name =null;
		System.out.println("customercode in getcusname"+customercode);
		
		try {
			conn = ConnectionHelper.getConnection();
			
			String Query = 	"select FIRST_NAME from  MOB_CUSTOMER_MASTER WHERE CUSTOMER_CODE=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, customercode);
			rs = pstmt.executeQuery();

			if(rs.next()) 
			{
				cust_name = rs.getString("FIRST_NAME");

			}
			if(cust_name==null || cust_name.length()==0)
			{
				cust_name="NO Name";
			}
		} catch (SQLException  ex) {

			ex.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return cust_name;

	}
	
	public static boolean insertRMcode(String cuscode, String rmcode, String accname, String introducer,String channel) {
		System.out.println("check results"+cuscode+"----"+rmcode+"---->"+accname+"-------->"+introducer);
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean bool = false;
		String fndagent = null;
		
		try {
			System.out.println("Insert into RMCODE");

			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			fndagent = "INSERT INTO RMCODE_TBL(CUSTOMER,RMCODE,MAKER_ID,MAKER_DT,INTRODUCER,CHANNEL) "
					+ " VALUES (?,?,?,sysdate,?,?)";
			pstmt = conn.prepareStatement(fndagent);
			pstmt.setString(1, cuscode);
			pstmt.setString(2, rmcode);
			pstmt.setString(3, accname);
			pstmt.setString(4, introducer);
			pstmt.setString(5, channel);
			pstmt.executeUpdate();
			conn.commit();
			bool = true;
		} catch (SQLException ex) {
			try {
				conn.rollback();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//System.out.println(isvalidateRegisterthisMonth("2348030896697","006106573"));
		//System.out.println(getBranchName("999"));
		//System.out.println(getcustomername("2347034565511"));
		/*JSONObject bname=getBranchName("680");
		System.out.println("bname---->"+bname);*/
	}

}
