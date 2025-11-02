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

public class AgentsDetailsDAO {

	static Logger logger = Logger.getLogger(AgentsDetailsDAO.class);
	
	public static boolean validatestateforagents(String state) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		int count = 0;
		try {
			logger.debug("State-->" + state);
			conn = ConnectionHelper.getConnection();
			String query = "";
			query = "SELECT count(*) from AGENT_DATA where  STATE=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, state.toUpperCase());
			rs = pstmt.executeQuery();
			if (rs.next()) {
				count = rs.getInt(1);
			}
			if (count > 0) {
				bool = true;
			}
			logger.debug("state count-->" + bool);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;
	}
	
	public static JSONObject getlocalGovrnforAgents(String state, String frist3latter) {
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

			query = "select DISTINCT LGA from AGENT_DATA where UPPER(LGA) like " + frist3latter
					+ " and UPPER(STATE)=UPPER(?)";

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
	
	public static JSONObject getlocalGovrnbrach(String state,String localgovrnment)
	{
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		JSONArray jsonarry=new JSONArray();
		JSONObject resp=new JSONObject();
		try {
		conn = ConnectionHelper.getConnection();
		String query ="";
		
		query ="select DISTINCT BRANCHNAME from AGENT_DATA where LGA=? and STATE=? and STATUS='ACTIVE'";

		
		logger.debug("query-->"+query);
		logger.debug("State-->"+state.toUpperCase());
		logger.debug("localgovrnment-->"+localgovrnment.toUpperCase());
		pstmt = conn.prepareStatement(query);
		pstmt.setString(1, localgovrnment.toUpperCase());
		pstmt.setString(2, state.toUpperCase());
		rs = pstmt.executeQuery();
		while(rs.next())
		{
			jsonarry.put(rs.getString(1));
		}
		
		try {
			if(jsonarry.length()>0)
			{
			resp.put("respcode", "00");
			resp.put("respdesc", "success");
			resp.put("Branch_list", jsonarry);
			}
			else
			{
				resp.put("respcode", "01");
				resp.put("respdesc", "fail");
			}
				
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		} catch (SQLException e) {
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return resp;
	}
	
	public static JSONObject getAgentInfo(String branch)
	{
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		JSONObject resp=new JSONObject();
		JSONArray arr=new JSONArray();
		//String branchAddress=null;
		try {
		conn = ConnectionHelper.getConnection();
		String query ="";
		
		query ="select AGENTNAME,MOBILE,ADDRESS from AGENT_DATA where UPPER(BRANCHNAME)=UPPER(?)";

		
		logger.debug("query-->"+query);
		logger.debug("branch-->"+branch.toUpperCase());
		pstmt = conn.prepareStatement(query);
		//pstmt.setString(1, frist3latter);
		pstmt.setString(1, branch.toUpperCase());
		rs = pstmt.executeQuery();
		while(rs.next())
		{
			arr.put(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3));
			/*arr.put(rs.getString(2));
			arr.put(rs.getString(3));*/
			}
		
		try {
			if(arr.length()>0)
			{
			resp.put("respcode", "00");
			resp.put("respdesc", "success");
			resp.put("agent_list", arr);
			}
			else
			{
				resp.put("respcode", "01");
				resp.put("respdesc", "fail");
			}
			
		} catch (Exception e) {

			e.printStackTrace();
		}
		
		} catch (SQLException e) {
			e.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return resp;
	}

	public static void main(String[] args) throws JSONException {/*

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
		

	*/
		/*JSONObject msg=getlocalGovrnforAgents("delta", "uvw");
		System.out.println("-----"+msg);*/
		
		/*JSONObject msg=getlocalGovrnbrach("DELTA", "Uvwie");
		System.out.println(msg);*/
		JSONObject mes=getAgentInfo("EFFURUN MAIN");
		System.out.println("----"+mes);
		
		
		
	}
}
