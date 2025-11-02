package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;

public class FindagentDAO {

	static Logger logger = Logger.getLogger(AuditTrail.class);

	public static boolean insertFindAgent(String mobileNo, String state, String lgov, String requestSms) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean bool = false;
		String fndagent = null;
		String ip = "";
		try {
			System.out.println("Insert into find agent");

			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			fndagent = "INSERT INTO FIND_AGENT(REF_NO,MOBILE_NO,STATE,L_GOVT,STATUS,SEND_REQUEST,REQUEST_DATE) "
					+ " VALUES (?,?,?,?,?,?,sysdate)";
			pstmt = conn.prepareStatement(fndagent);
			pstmt.setString(1, ""+System.currentTimeMillis());
			pstmt.setString(2, mobileNo);
			pstmt.setString(3, state);
			pstmt.setString(4, lgov);
			pstmt.setString(5, "P");
			pstmt.setString(6, requestSms);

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

	public static boolean validatestate(String state) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		int count = 0;
		try {
			conn = ConnectionHelper.getConnection();
			String query = "";

			query = "SELECT count(*) from AGENT_CONTACT_INFO where  R_STATE=?";

			logger.debug("query-->" + query);
			logger.debug("State-->" + state);
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, state.toUpperCase());
			rs = pstmt.executeQuery();
			if (rs.next()) {
				count = rs.getInt(1);
			}
			if (count > 0) {
				bool = true;
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;
	}

	public static JSONObject getlocalGovrn(String state, String frist3latter) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		JSONArray jsonarry = new JSONArray();
		JSONObject resp = new JSONObject();
		try {
			conn = ConnectionHelper.getConnection();
			String query = "";
			frist3latter = frist3latter.toUpperCase();
			frist3latter = (frist3latter.equalsIgnoreCase("")) ? null : "'" + frist3latter + "%'";

			query = "select DISTINCT RL_LGA from AGENT_CONTACT_INFO where UPPER(RL_LGA) like " + frist3latter
					+ " and UPPER(R_STATE)=UPPER(?)";

			logger.debug("query-->" + query);
			logger.debug("State-->" + state.toUpperCase());
			logger.debug("frist3latter-->" + frist3latter);
			pstmt = conn.prepareStatement(query);
			// pstmt.setString(1, frist3latter);
			pstmt.setString(1, state.toUpperCase());
			rs = pstmt.executeQuery();
			while (rs.next()) {
				jsonarry.put(rs.getString(1));
			}

			try {
				if (jsonarry.length() > 0) {
					resp.put("respcode", "00");
					resp.put("respdesc", "success");
					resp.put("local_govrn", jsonarry);
				} else {
					resp.put("respcode", "01");
					resp.put("respdesc", "fail");
				}

			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return resp;
	}


	public static String getAgentDetails(String state,String lgot)

	{
		System.out.println("check s&L"+state+" "+lgot);
		Connection connection = null;
		PreparedStatement pstmt=null;
		int count=0;
		ResultSet resultSet=null;
		StringBuilder sb=new StringBuilder();
		String str=null;
		try{
			connection = ConnectionHelper.getConnection(); 

			pstmt=connection.prepareStatement("select * from (select NVL(rtrim(ADDRESS,' '),' ')||' '||MOBILE_NUMBER from AGENT_CONTACT_INFO where upper(RL_LGA)=upper(?) and upper(r_state)=upper(?)) WHERE rownum<6");
			pstmt.setString(1, lgot);
			pstmt.setString(2, state);
			resultSet=pstmt.executeQuery();
			//sb.append("UnionDirect Agents in "+lgot);
			//sb.append("\n");
			while(resultSet.next()) {

				
				str=resultSet.getString(1);
				sb.append(resultSet.getString(1)+",");


			}
			System.out.println(sb.toString());

			connection.commit();
		}catch(Exception e)
		{
			e.printStackTrace();
		}

		finally
		{
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);

		}
		return sb.toString();

	}


	public static void main(String[] args) {

		String smsmessage=getAgentDetails("lagos12", "mushin");
		
		
		System.out.println("smsmessage-->"+smsmessage.length());
		int length=smsmessage.length();
		
		if(length>0)
		{
			System.out.println("UnionDirect Agents in"+"\n"+smsmessage);
		}
		else
		{
			System.out.println("Currently No UnionDirect Agents.Thanku");
		}
		

	}


}
