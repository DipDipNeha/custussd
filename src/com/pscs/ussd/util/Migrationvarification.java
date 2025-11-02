package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.pscs.moneyx.util.ConnectionHelper;

public class Migrationvarification {
	static org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(Migrationvarification.class);
	
	public static  org.json.JSONObject existMigrationtable(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		PreparedStatement pstmt1 = null;
		ResultSet rs1 = null;
		boolean bool = false;
		int count=0;
		String Query="SELECT COUNT(*) AS COUNT FROM customer_migration_tbl WHERE  MOBILE_NUMBER=? AND MIGRATION_STATUS='N'";
		String Qryexist="select amt.ACCT_NO as ACCT_NO from customer_migration_tbl cmt, acc_migration_tbl amt" 
						+" where  cmt.MOBILE_NUMBER= amt.MOBILE_NUMBER  and cmt.MOBILE_NUMBER=?";			
		org.json.JSONObject responce=null;
		String accno=null;
		try {
			responce=new org.json.JSONObject();
			try {
				responce.put("respcode", "78");
				responce.put("respdesc", "DEFAULT");
			conn = ConnectionHelper.getConnection();
			
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if(rs.next()) 
			{
				count=rs.getInt("COUNT");
				

				ConnectionHelper.closeResultSet(rs);
				ConnectionHelper.closeStatement(pstmt);
				
				if(count>0)
				{
					pstmt1 = conn.prepareStatement(Qryexist);
					pstmt1.setString(1, mobileNo);
					rs1 = pstmt1.executeQuery();
					if(rs1.next())
					{
						accno=rs1.getString(1);
					}
					logger.debug("Migration-account: "+accno);
					responce.put("respcode", "00");
					responce.put("respdesc", "SUCCESS");
					responce.put("account", accno);
				}
				else
				{
					responce.put("respcode", "01");
					responce.put("respdesc", "FAIL");
				}
				
			}
			
			System.out.println(responce);
			
			
			} catch (org.json.JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (SQLException  ex) {

			ex.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeResultSet(rs1);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeStatement(pstmt1);
			ConnectionHelper.closeConnection(conn);
		}
		logger.debug("Boolean values::"+bool);
		return responce;

	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		existMigrationtable("2348028999295");
	}

}
