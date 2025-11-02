package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import org.json.JSONException;
import org.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;

public class CardlessCashRequest {

	
	public static  int InsertCardlassCashRequest(JSONObject json) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		int count=0;
		try {
			
			System.out.println("JAON REQUEST>>"+json);
			Timestamp timestamp = new Timestamp(System.currentTimeMillis());
			conn = ConnectionHelper.getConnection();
			String Query="INSERT INTO CARDLESS_CASH_REQUEST(SLNO,SELF_OR_3DPARTY,CHANNAL,ACC_NO,AMOUNT,TOKEN,BENIFICARY_MOB,SELF_MOB,TXN_TIME,STATUS,TRANS_TYPE,TRANS_TYPE_SERVICE)VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";
			pstmt = conn.prepareStatement(Query);
			
			try {
				pstmt.setString(1, Utilities.getUniqeID());
				pstmt.setString(2, json.getString("servicebyselfor3rd"));
				pstmt.setString(3, json.getString("channel"));
				pstmt.setString(4, json.getString("accountNo"));
				pstmt.setString(5, json.getString("amount"));
				pstmt.setString(6, json.getString("token"));
				pstmt.setString(7, json.getString("beficiary_mob")==null?"":json.getString("beficiary_mob"));
				pstmt.setString(8, json.getString("MobileNo"));
				pstmt.setTimestamp(9, timestamp);
				pstmt.setString(10, "R");
				pstmt.setString(11, json.getString("transaction"));
				pstmt.setString(12, json.getString("service"));
				count= pstmt.executeUpdate();
				conn.commit();
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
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
		return count;

	}
}
