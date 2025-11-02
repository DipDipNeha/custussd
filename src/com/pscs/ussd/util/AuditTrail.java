package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.apache.log4j.Logger;

import com.pscs.moneyx.util.ConnectionHelper;

public class AuditTrail {

	Logger logger=Logger.getLogger(AuditTrail.class);
	public static String DBTYPE = ConnectionHelper.DBTYPE;	
	public static  boolean InsertAudit(String mobileNo){
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean bool = false;
		String auditQry=null; 
		String ip="";
		try {
			System.out.println("Insert Audit trail");
			
			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			
			
			if (DBTYPE.equals("ORACLE")) {
				auditQry=CustomervalidationQry.auditQry_oracle;
			}	if (DBTYPE.equals("MYSQL")) {
				auditQry=CustomervalidationQry.auditQry_mysql;
			}else {
				auditQry=CustomervalidationQry.auditQry_postgress;
			}
			
		
			pstmt = conn.prepareStatement(auditQry);
			pstmt.setString(1, "MOBILE_USSD");
			pstmt.setString(2, "CUSTOMER ACTIVATED");
			pstmt.setString(3, GetuserID.getUserID(mobileNo));
			pstmt.setString(4, "USSD");
			pstmt.setString(5, "");
			pstmt.setString(6, "");
			pstmt.setString(7, "");
			pstmt.setString(8, "");
			pstmt.setString(9, "");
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
		}
		finally
		{
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}
}
