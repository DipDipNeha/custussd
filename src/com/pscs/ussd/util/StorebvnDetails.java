package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.pscs.moneyx.clickatel.processor.SessionManger;
import com.pscs.moneyx.util.ConnectionHelper;

public class StorebvnDetails {

	public static boolean insertbvndetails(org.json.JSONObject request) {
		boolean bool =false;
		Connection connection = null;
		PreparedStatement pstmt = null;
		boolean status = false;
		String username=null;
		String bvn=null;
		String primeAccount=null;
		try {
			connection = ConnectionHelper.getConnection();
			connection.setAutoCommit(false);
		  
			 try {
				username=request.getString("mobile");
				 primeAccount=SessionManger.getacc(request.getString("mobile"));
				 bvn=request.getString("bvn");
			} catch (org.json.JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			String Query = "insert into STORE_BVN_DET (MOBILE,BVN,ACCOUNT,TRNS_DATE) VALUES(?,?,?,sysdate)";
			pstmt = connection.prepareStatement(Query);
			pstmt.setString(1, username);
			pstmt.setString(2, bvn);
			pstmt.setString(3, primeAccount);
			status = !pstmt.execute();
			connection.commit();
			System.out.println("Final Status ["+status+"]");
			return status;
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
	public static  boolean IsMobileExist(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;

		try {
			conn = ConnectionHelper.getConnection();
			String Query = 	"SELECT COUNT(*) AS MOBCOUNT FROM STORE_BVN_DET WHERE MOBILE=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if(rs.next()) 
			{
				int count = rs.getInt("MOBCOUNT");
				if(count>=1)
				{
					bool= true;
				}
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
		return bool;

	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*org.json.JSONObject request=new org.json.JSONObject();
		try {
			request.put("mobile","2348028999295");
			request.put("bvn","22175561982");
		} catch (org.json.JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
		
		System.out.println(IsMobileExist("2348027483727"));
	}

}
