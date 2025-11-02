package com.pscs.ussd.customer.serviceprocessors;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.log4j.Logger;

import com.pscs.moneyx.util.ConnectionHelper;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.CustomervalidationQry;
import com.pscs.ussd.util.Utilities;

public class Walletservicemanager extends Utilities implements CoreConstants,CustomervalidationQry {
	private static final String String = null;
	static Logger logger = Logger.getLogger(Walletservicemanager.class);
	public static  String IsValidCustomerPin(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		String PWD="";
		try {
			conn = ConnectionHelper.getConnection();
			String Query=CustomervalidationQry.getCustomerPin;
			System.out.println("Query--->"+Query);
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if(rs.next()) 
			{
				PWD=rs.getString(1);
				
			}
			System.out.println("Is Valid Customer Pin: "+PWD);
		} catch (SQLException  ex) {

			ex.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		//System.out.println("Boolean values::"+bool);
		
		return PWD;

	}
	public static  String getcustomerwalletacc(String mobile,String Channel)
	{

		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs=null;
		String qry=null;
		String accno="";
		try
		{
			connection = ConnectionHelper.getConnection();
			
				qry=CustomervalidationQry.GET_WALLET_ACC;
			
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, mobile);
			rs=pstmt.executeQuery();
			
			if(rs.next())
			{
				accno=rs.getString("ACC_NO");
			}
			System.out.println("Account no: "+accno);
			//walletaccType=accno+"-WA";
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return accno;
		
	}


}
