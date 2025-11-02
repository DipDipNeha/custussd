package com.pscs.moneyx.clickatel.processor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Random;

import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import org.json.JSONArray;

import com.pscs.moneyx.clickatel.bean.DSADetails;
import com.pscs.moneyx.util.ConnectionHelper;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.CustomervalidationQry;
import com.pscs.ussd.util.Utilities;

public class SessionManger extends Utilities implements CoreConstants, CustomervalidationQry {
	static Logger logger = Logger.getLogger(SessionManger.class);

	public static String DBTYPE = ConnectionHelper.DBTYPE;

	public static Map<String, String> getSession(JSONObject sessionparams) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		Map<String, String> sessdata = null;
		ResultSet rs = null;
		String Query=null;
		try {
			sessdata = new Hashtable<String, String>();
			sessdata.put("obtained", "0");
			conn = ConnectionHelper.getConnection();

			if (DBTYPE.equals("ORACLE")) {
				Query=CustomervalidationQry.ContinuedSession_Query_oracle;
			}	if (DBTYPE.equals("MYSQL")) {
				Query=CustomervalidationQry.ContinuedSession_Query_mysql;
			}else {
				Query=CustomervalidationQry.ContinuedSession_Query_postgress;
			}
			

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, sessionparams.getString("msisdn"));
			pstmt.setString(2, sessionparams.getString("sessionid"));
			pstmt.setString(3, sessionparams.getString("network"));
			rs = pstmt.executeQuery();

			if (rs.next() && rs.getString("SESSION_STRING") != null) {
				sessdata.put("obtained", "1");
				sessdata.put("sessionstring", rs.getString("SESSION_STRING"));
				sessdata.put("pkID", rs.getString("ID"));
				sessdata.put("NEXTPAGE", rs.getString("NEXTPAGE"));
				sessdata.put("NEXTSERVICE", rs.getString("NEXTSERVICE"));
			}
		} catch (SQLException | JSONException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return sessdata;

	}

	public static Map<String, Long> getLimits(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		Map<String, Long> limitInfo = null;
		ResultSet rs = null;
		try {

			conn = ConnectionHelper.getConnection();

			String Query = "SELECT DAILY_AMT,DAILY_TXN,PER_AMT FROM USSD_REQUEST WHERE COMMON_ID=(SELECT COMMON_ID FROM USER_LOGIN_CREDENTIALS WHERE LOGIN_USER_ID=?)";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				limitInfo = new Hashtable<String, Long>();
				limitInfo.put("DAILY_AMT", rs.getLong("DAILY_AMT"));
				limitInfo.put("DAILY_TXN", rs.getLong("DAILY_TXN"));
				limitInfo.put("PER_AMT", rs.getLong("PER_AMT"));
			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return limitInfo;

	}

	public static DSADetails getDSADetails(String mobNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		DSADetails details = null;
		ResultSet rs = null;
		try {
			conn = ConnectionHelper.getConnection();

			String Query = "SELECT ur.EMPNO as EMPNO,ur.USERID as USERID,ur.BRANCH_DETAILS as BRANCH_DETAILS,"
					+ "ur.DAILY_AMT as DAILY_AMT,ur.DAILY_TXN as DAILY_TXN,ur.PER_AMT as PER_AMT,ui.RM_CODE as RM_CODE "
					+ "from USSD_REQUEST ur,USER_INFORMATION ui where ur.COMMON_ID = ui.COMMON_ID AND ur.COMMON_ID="
					+ "(select COMMON_ID from AGENT_INFO_COMMON where MOBILE_NO=?)";
			// '2348033808725'
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				details = new DSADetails();

				details.setEmpNo(rs.getString("EMPNO"));
				details.setUserId(rs.getString("USERID"));
				details.setBranchDetails(rs.getString("BRANCH_DETAILS"));
				details.setDailyAmoutlimit(rs.getLong("DAILY_AMT"));
				details.setDailyTransactionLimit(rs.getInt("DAILY_TXN"));
				details.setPerTransactionAmountLimit(rs.getLong("PER_AMT"));
				details.setRmCode(rs.getString("RM_CODE"));
			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return details;

	}

	public static String getCustomerBranchCode(String mobNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String Branch = "";
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT MAD.BRANCH_CODE FROM MOB_ACCT_DATA MAD ,MOB_CONTACT_INFO MCI WHERE MAD.CUST_ID=MCI.CUST_ID and PRIM_FLAG ='P' and MCI.MOBILE_NUMBER=?";
			// '2348033808725'
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobNo);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				Branch = rs.getString(1);
			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return Branch;

	}

	public static Hashtable<String, String> getContinuedSession(JSONObject sessionparams) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		Hashtable<String, String> sessdata = null;
		ResultSet rs = null;
		String Query =null;
		try {
			conn = ConnectionHelper.getConnection();

			
			if (DBTYPE.equals("ORACLE")) {
				Query=CustomervalidationQry.ContinuedSession_Query_oracle;
			}	if (DBTYPE.equals("MYSQL")) {
				Query=CustomervalidationQry.ContinuedSession_Query_mysql;
			}else {
				Query=CustomervalidationQry.ContinuedSession_Query_postgress;
			}
			
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, sessionparams.getString(REQUEST_KEY_MSISDN));
			pstmt.setString(2, CONTINUE);
			pstmt.setString(3, sessionparams.getString(REQUEST_KEY_MNOID));

			rs = pstmt.executeQuery();

			// if(rs.next() && rs.getString("SESSION_STRING") != null &&
			// isValidSession(rs.getString("DATE_UPDATED"), 30))
			if (rs.next() && rs.getString("SESSION_STRING") != null) {
				sessdata = new Hashtable<>();
				sessdata.put("obtained", "1");
				sessdata.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, rs.getString("SESSION_STRING"));
				sessdata.put("pkID", rs.getString("ID"));
				sessdata.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, rs.getString("NEXTPAGE"));
				sessdata.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, rs.getString("NEXTSERVICE"));
			}
		} catch (SQLException | JSONException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return sessdata;

	}

	public static Map<String, String> getUSSDSession(JSONObject sessionparams) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		PreparedStatement pstmt2 = null;
		PreparedStatement pstmt3 = null;
		Map<String, String> sessdata = null;
		ResultSet rs = null;
		ResultSet rs1 = null;
		String sessionQuery = null;
		String continueSessionQuery = null;
		String insertContinueSession = null;
		String newSessionQuery = null;
		try {
			conn = ConnectionHelper.getConnection();
			sessdata = new HashMap<String, String>();
			sessdata.put("obtained", "0");

			if (DBTYPE.equals("ORACLE")) {
				continueSessionQuery = CustomervalidationQry.continueSessionQuery_oracle;

				sessionQuery = CustomervalidationQry.sessionQuery_oracle;
				insertContinueSession = CustomervalidationQry.insertContinueSession_oracle;
				newSessionQuery = CustomervalidationQry.newSessionQuery_oracle;
			}
			if (DBTYPE.equals("MYSQL")) {
				continueSessionQuery = CustomervalidationQry.continueSessionQuery_mysql;

				sessionQuery = CustomervalidationQry.sessionQuery_mysql;
				insertContinueSession = CustomervalidationQry.insertContinueSession_mysql;
				newSessionQuery = CustomervalidationQry.newSessionQuery_mysql;
			}
			else {
				continueSessionQuery = CustomervalidationQry.continueSessionQuery_postgress;

				sessionQuery = CustomervalidationQry.sessionQuery_postgress;
				insertContinueSession = CustomervalidationQry.insertContinueSession_postgress;
				newSessionQuery = CustomervalidationQry.newSessionQuery_postgress;
			}

			pstmt = conn.prepareStatement(sessionQuery);
			pstmt.setString(1, sessionparams.getString(REQUEST_KEY_MSISDN));
			pstmt.setString(2, sessionparams.getString(REQUEST_KEY_SESSIONID));
			pstmt.setString(3, sessionparams.getString(REQUEST_KEY_MNOID));

			rs = pstmt.executeQuery();

			if (rs.next()) {
				logger.debug("Getting Existing SessionId [" + sessionparams.getString(REQUEST_KEY_SESSIONID)
						+ " For Mobile No [" + sessionparams.getString(REQUEST_KEY_MSISDN) + "]");
				sessdata.put("obtained", "1");
				sessdata.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, rs.getString("SESSION_STRING"));
				sessdata.put("pkID", rs.getString("ID"));
				sessdata.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, rs.getString("NEXTPAGE"));
				sessdata.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, rs.getString("NEXTSERVICE"));
				sessdata.put(CoreConstants.REQUEST_KEY_NEW_SESSION, "true");
			} else {
				if (!"Y".equals(sessionparams.getString(SHORTCODE_FLAG))) {
					pstmt1 = conn.prepareStatement(continueSessionQuery);
					pstmt1.setString(1, sessionparams.getString(REQUEST_KEY_MSISDN));
					pstmt1.setString(2, sessionparams.getString(REQUEST_KEY_MNOID));

					rs1 = pstmt1.executeQuery();
					if (rs1.next()) {
						if (CONTINUE.equals(rs1.getString("STATUS"))) {
							logger.debug(
									"Creating link to New SessionId [" + sessionparams.getString(REQUEST_KEY_SESSIONID)
											+ "] with Old SessionId [" + rs1.getString("SESSIONID")
											+ "] for mobile no [" + sessionparams.getString(REQUEST_KEY_MSISDN) + "]");
							long pk = getPrimaryKey();
							conn.setAutoCommit(false);
							pstmt2 = conn.prepareStatement(insertContinueSession);
							pstmt2.setLong(1, pk);
							pstmt2.setString(2, sessionparams.getString(REQUEST_KEY_MSISDN));
							pstmt2.setString(3, sessionparams.getString(REQUEST_KEY_SESSIONID));
							pstmt2.setString(4, rs1.getString("SESSION_STRING"));
							pstmt2.setString(5, CONTINUE);
							pstmt2.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
							pstmt2.setString(7,
									isGoodString(rs1.getString("CURRENTPAGE")) ? rs1.getString("CURRENTPAGE")
											: rs1.getString("NEXTPAGE"));
							pstmt2.setString(8,
									isGoodString(rs1.getString("CURRENTSERVICE")) ? rs1.getString("CURRENTSERVICE")
											: rs1.getString("NEXTSERVICE"));
							pstmt2.setString(9,
									isGoodString(rs1.getString("CURRENTPAGE")) ? rs1.getString("CURRENTPAGE")
											: rs1.getString("NEXTPAGE"));
							pstmt2.setString(10,
									isGoodString(rs1.getString("CURRENTSERVICE")) ? rs1.getString("CURRENTSERVICE")
											: rs1.getString("NEXTSERVICE"));
							pstmt2.setString(11, sessionparams.getString(REQUEST_KEY_MNOID));
							pstmt2.setString(12, rs1.getString("SESSIONID"));

							int resp = pstmt2.executeUpdate();

							conn.commit();
							// insert old to new session

							sessdata.put("obtained", "1");
							sessdata.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, rs1.getString("SESSION_STRING"));
							sessdata.put("pkID", String.valueOf(pk));
							sessdata.put(CoreConstants.RESPONSE_KEY_NEXTPAGE,
									isGoodString(rs1.getString("CURRENTPAGE")) ? rs1.getString("CURRENTPAGE")
											: rs1.getString("NEXTPAGE"));
							sessdata.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE,
									isGoodString(rs1.getString("CURRENTSERVICE")) ? rs1.getString("CURRENTSERVICE")
											: rs1.getString("NEXTSERVICE"));
							sessdata.put(CoreConstants.REQUEST_KEY_NEW_SESSION, "false");
						} else {
							logger.debug("New Session [" + sessionparams.getString(REQUEST_KEY_SESSIONID)
									+ "] for Mobile No [" + sessionparams.getString(REQUEST_KEY_MSISDN) + "]");

							long pk = getPrimaryKey();
							conn.setAutoCommit(false);
							pstmt3 = conn.prepareStatement(newSessionQuery);

							pstmt3.setLong(1, pk);
							pstmt3.setString(2, sessionparams.getString(REQUEST_KEY_MSISDN));
							pstmt3.setString(3, sessionparams.getString(REQUEST_KEY_SESSIONID));
							pstmt3.setString(4, "0");
							pstmt3.setTimestamp(5, new Timestamp(System.currentTimeMillis()));
							pstmt3.setString(6, sessionparams.getString(REQUEST_KEY_MNOID));
							pstmt3.setString(7, sessionparams.getString(SHORTCODE_FLAG));
							pstmt3.setString(8, sessionparams.getString(REQUEST_KEY_SHORTCODE));
							int resp = pstmt3.executeUpdate();

							conn.commit();
							// insert old to new session

							sessdata.put("obtained", "0");
							sessdata.put("pkID", String.valueOf(pk));
							sessdata.put(CoreConstants.REQUEST_KEY_NEW_SESSION, "true");
						}

					} else {
						// ID,MSISDN,SESSIONID,STATUS,DATE_CREATED,OPERATORID
						logger.debug("New Session [" + sessionparams.getString(REQUEST_KEY_SESSIONID)
								+ "] for Mobile No [" + sessionparams.getString(REQUEST_KEY_MSISDN) + "]");

						long pk = getPrimaryKey();
						conn.setAutoCommit(false);
						pstmt3 = conn.prepareStatement(newSessionQuery);

						pstmt3.setLong(1, pk);
						pstmt3.setString(2, sessionparams.getString(REQUEST_KEY_MSISDN));
						pstmt3.setString(3, sessionparams.getString(REQUEST_KEY_SESSIONID));
						pstmt3.setString(4, "0");
						pstmt3.setTimestamp(5, new Timestamp(System.currentTimeMillis()));
						pstmt3.setString(6, sessionparams.getString(REQUEST_KEY_MNOID));
						pstmt3.setString(7, sessionparams.getString(SHORTCODE_FLAG));
						pstmt3.setString(8, sessionparams.getString(REQUEST_KEY_SHORTCODE));

						int resp = pstmt3.executeUpdate();

						conn.commit();
						// insert old to new session

						sessdata.put("obtained", "0");
						sessdata.put("pkID", String.valueOf(pk));
						sessdata.put(CoreConstants.REQUEST_KEY_NEW_SESSION, "true");
					}
				} else {

					// ID,MSISDN,SESSIONID,STATUS,DATE_CREATED,OPERATORID
					logger.debug("Short code New Session [" + sessionparams.getString(REQUEST_KEY_SESSIONID)
							+ "] for Mobile No [" + sessionparams.getString(REQUEST_KEY_MSISDN) + "]");

					long pk = getPrimaryKey();
					conn.setAutoCommit(false);
					pstmt3 = conn.prepareStatement(newSessionQuery);

					pstmt3.setLong(1, pk);
					pstmt3.setString(2, sessionparams.getString(REQUEST_KEY_MSISDN));
					pstmt3.setString(3, sessionparams.getString(REQUEST_KEY_SESSIONID));
					pstmt3.setString(4, "0");
					pstmt3.setTimestamp(5, new Timestamp(System.currentTimeMillis()));
					pstmt3.setString(6, sessionparams.getString(REQUEST_KEY_MNOID));
					pstmt3.setString(7, sessionparams.getString(SHORTCODE_FLAG));
					pstmt3.setString(8, sessionparams.getString(REQUEST_KEY_SHORTCODE));
					int resp = pstmt3.executeUpdate();

					conn.commit();
					// insert old to new session

					sessdata.put("obtained", "0");
					sessdata.put("pkID", String.valueOf(pk));
					sessdata.put(CoreConstants.REQUEST_KEY_NEW_SESSION, "true");

				}

			}

		} catch (SQLException | JSONException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeResultSet(rs1);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeStatement(pstmt1);
			ConnectionHelper.closeStatement(pstmt2);
			ConnectionHelper.closeStatement(pstmt3);
			ConnectionHelper.closeConnection(conn);
		}
		return sessdata;

	}

	// UPDATE MOB_USSD_ACTIVITIES SET NEXTPAGE = v_nextpage,NEXTSERVICE =
	// v_nextservice,STATUS = v_status, SESSION_STRING=v_sessionstring,
	// DATE_UPDATED=SYSDATE WHERE SESSIONID = v_sessionid AND MSISDN=v_msisdn;

	public static boolean UpdateSession(String msisdn, String sessionID, String sessionstring, String status,
			String nextpage, String nextservice, boolean isSessionOut, String msg) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		ResultSet rs = null;
		boolean bool = false;
		String Query =null,updateQuery=null,updateSessionQuery=null;

		try {
			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			
			if (DBTYPE.equals("ORACLE")) {
				Query = CustomervalidationQry.updateSession_oracle;
				updateQuery = CustomervalidationQry.updateQuery_oracle;
				updateSessionQuery = CustomervalidationQry.updateSessionQuery_oracle;
			}
			if (DBTYPE.equals("MYSQL")) {
				Query = CustomervalidationQry.updateSession_mysql;
				updateQuery = CustomervalidationQry.updateQuery_mysql;
				updateSessionQuery = CustomervalidationQry.updateSessionQuery_mysql;
			} else {
				Query = CustomervalidationQry.updateSession_postgress;
				updateQuery = CustomervalidationQry.updateQuery_postgress;
				updateSessionQuery = CustomervalidationQry.updateSessionQuery_postgress;
			}
			
			
			
			if (isSessionOut) {
				logger.debug("Updating session id [" + sessionID + "] for Mobile No [" + msisdn
						+ "] type 3 and 4 with status [" + status + "]");
				pstmt1 = conn.prepareStatement(updateSessionQuery);
				pstmt1.setString(1, msg);
				pstmt1.setString(2, status);
				pstmt1.setString(3, sessionID);
				pstmt1.setString(4, msisdn);

				int i = pstmt1.executeUpdate();
				conn.commit();
			} else {

				pstmt = conn.prepareStatement(Query);
				pstmt.setString(1, sessionID);
				pstmt.setString(2, msisdn);
				rs = pstmt.executeQuery();

				if (rs.next()) {
					pstmt1 = conn.prepareStatement(updateQuery);
					pstmt1.setString(1, rs.getString("NEXTPAGE"));
					pstmt1.setString(2, rs.getString("NEXTSERVICE"));
					pstmt1.setString(3, nextpage);
					pstmt1.setString(4, nextservice);
					pstmt1.setString(5, status);
					pstmt1.setString(6, sessionstring);
					pstmt1.setString(7, sessionID);
					pstmt1.setString(8, msisdn);
					int i = pstmt1.executeUpdate();
					conn.commit();
					bool = true;
				}
			}

		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeStatement(pstmt1);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}

	public static boolean IsDSAExists(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;

		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT COUNT(*) AS DSACOUNT FROM AGENT_INFO_COMMON WHERE MOBILE_NO=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				int count = rs.getInt("DSACOUNT");
				if (count >= 1) {
					bool = true;
				}
			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}

	public static boolean IsAGENTExists(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;

		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT COUNT(*) AS AGENTCOUNT FROM AGENT_INFO_COMMON WHERE MOBILE_NO=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				int count = rs.getInt("AGENTCOUNT");
				if (count >= 1) {
					bool = true;
				}
			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}

	public static String getacc(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String accountNo = "";
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT MAD.ACCT_NO FROM MOB_ACCT_DATA MAD ,MOB_CONTACT_INFO MCI WHERE MAD.CUST_ID=MCI.CUST_ID and PRIM_FLAG ='P' and MCI.MOBILE_NUMBER=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				accountNo = rs.getString(1);

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return accountNo;

	}

	public static String getprimaryAcBranchcode(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String branchcoe = "";
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT MAD.BRANCH_CODE FROM MOB_ACCT_DATA MAD ,MOB_CONTACT_INFO MCI WHERE MAD.CUST_ID=MCI.CUST_ID and PRIM_FLAG ='P' and MCI.MOBILE_NUMBER=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				branchcoe = rs.getString(1);

			}
			System.out.println("Branchcode:" + branchcoe);
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return branchcoe;

	}

	public static int IsAGENTExistsCount(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		int count = 0;

		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT COUNT(*) AS AGENTCOUNT FROM AGENT_INFO_COMMON WHERE MOBILE_NO=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				count = rs.getInt("AGENTCOUNT");

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return count;

	}

	public static boolean IsCUSTExists(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;

		try {
			conn = ConnectionHelper.getConnection();
			// conn = MobConnectionHelper.getConnection();
			String Query = "SELECT COUNT(*) AS CUSTCOUNT FROM AGENT_INFO_COMMON WHERE MOBILE_NO=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				int count = rs.getInt("CUSTCOUNT");
				if (count >= 1) {
					bool = true;
					logger.debug("Cust Availble");
				}
			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		logger.debug("Boolean values::" + bool);
		return bool;

	}

	public static boolean IsValidCustomer(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		int count = 0;
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT COUNT(*) AS COUNT FROM MOB_CONTACT_INFO WHERE  MOBILE_NUMBER=?";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				count = rs.getInt("COUNT");
				if (count > 0) {
					bool = true;
				}

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		logger.debug("Boolean values::" + bool);
		return bool;

	}

	public static boolean IsValidCustomerformobile(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		int count = 0;
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT COUNT(*) AS COUNT FROM MOB_CONTACT_INFO WHERE  MOBILE_NUMBER=?";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				count = rs.getInt("COUNT");
				if (count > 0) {
					bool = true;
				}

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		logger.debug("Boolean values::" + bool);
		return bool;

	}

	public static String IsValidCustomerStatus(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		String status = "";
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT MA.STATUS AS CUSTSTATUS FROM MOB_CONTACT_INFO MC,MOB_CUSTOMER_MASTER MA WHERE MC.CUST_ID=MA.ID AND MC.MOBILE_NUMBER=? ";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				status = rs.getString("CUSTSTATUS");

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		logger.debug("Boolean values::" + bool);
		return status;
	}

	public static String CustomerActivityStatus(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		String status = "";
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT MA.USSD_STATUS AS STATUS FROM MOB_CONTACT_INFO MC,MOB_CUSTOMER_MASTER MA WHERE MC.CUST_ID=MA.ID AND MC.MOBILE_NUMBER=? ";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				status = rs.getString("STATUS");
				System.out.println("ussd activities status: " + status);

			}

		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		// logger.debug("Boolean values::"+bool);
		return status;
	}

	public static String CustomerWalletActivity(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		String status = "";
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT MA.W_USSD_STATUS AS STATUS FROM MOB_CONTACT_INFO MC,MOB_CUSTOMER_MASTER MA WHERE MC.CUST_ID=MA.ID AND MC.MOBILE_NUMBER=? ";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				status = rs.getString("STATUS");
				logger.debug("ussd wallet Activity status: " + status);

			}

		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		// logger.debug("Boolean values::"+bool);
		return status;
	}

	public static String IsValidCustomerPin(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		String PWD = "";
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT MA.TXN_PIN FROM MOB_CUSTOMER_MASTER MA,MOB_CONTACT_INFO MCI WHERE MCI.CUST_ID=MA.ID and MCI.MOBILE_NUMBER=? AND (MCI.CUST_TYPE='M' or MCI.CUST_TYPE='B')";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				PWD = rs.getString(1);

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		// System.out.println("Boolean values::"+bool);

		return PWD;

	}

	public static String IsValidCustomerwalletPin(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		String PWD = "";
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT MA.TXN_PIN FROM MOB_CUSTOMER_MASTER MA,MOB_CONTACT_INFO MCI WHERE MCI.CUST_ID=MA.ID and MCI.MOBILE_NUMBER=? AND MCI.CUST_TYPE='M'";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				PWD = rs.getString(1);

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		// System.out.println("Boolean values::"+bool);

		return PWD;

	}

	public static String IsValidwalletCustomerPin(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		String PWD = "";
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT MA.TXN_PIN FROM MOB_CUSTOMER_MASTER MA,MOB_CONTACT_INFO MCI WHERE MCI.CUST_ID=MA.ID and MCI.MOBILE_NUMBER=? AND MCI.CUST_TYPE='W'";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				PWD = rs.getString(1);

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		// System.out.println("Boolean values::"+bool);

		return PWD;

	}

	public static String getCustomerStatus(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		String status = "";
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT MA.STATUS FROM MOB_CUSTOMER_MASTER MA,MOB_CONTACT_INFO MCI WHERE MA.ID=MCI.CUST_ID and MCI.MOBILE_NUMBER=?";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				status = rs.getString(1);

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		logger.debug("Boolean values::" + bool);
		return status;

	}

	public static boolean IsCustAccountNoExistornot(String mobileNo, String AccountNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		String status = "";
		int count = 0;
		try {
			conn = ConnectionHelper.getConnection();
			// conn = MobConnectionHelper.getConnection();
			// String Query = "SELECT COUNT(*) AS CUSTCOUNT FROM AGENT_INFO_COMMON WHERE
			// MOBILE_NO=?";
			String Query = "SELECT COUNT(*) FROM AGENT_INFO_COMMON where MOBILE_NO=? and ACCOUNT_NO=?";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			pstmt.setString(2, AccountNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				count = rs.getInt(1);
				if (count > 0) {
					bool = true;
				}

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		logger.debug("Boolean values::" + bool);
		return bool;

	}

	// String Query="SELECT STATUS FROM user_information ui where common_id=(select
	// COMMON_ID from AGENT_INFO_COMMON where MOBILE_NO=?"
	public static String getDSAStatus(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String bool = "";

		try {
			conn = ConnectionHelper.getConnection();
			String Query = "select USER_STATUS from USER_INFORMATION where COMMON_ID=(select COMMON_ID from AGENT_INFO_COMMON where MOBILE_NO=?)";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				bool = rs.getString("USER_STATUS");

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}

	public static String getAGENTBranchCode(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String bool = "";

		try {
			conn = ConnectionHelper.getConnection();
			String Query = "select LOCATION from USER_INFORMATION where COMMON_ID=(select COMMON_ID from AGENT_INFO_COMMON where MOBILE_NO=?)";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				bool = rs.getString("LOCATION");

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}

	public static String getAGENTStatus(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String bool = "";

		try {
			conn = ConnectionHelper.getConnection();
			String Query = "select USER_STATUS from USER_INFORMATION where COMMON_ID=(select COMMON_ID from AGENT_INFO_COMMON where MOBILE_NO=?)";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				bool = rs.getString("USER_STATUS");

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}

	public static org.json.JSONObject getStatusofAGENTorDSA(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String bool = "";
		org.json.JSONObject json = null;
		org.json.JSONObject resultJson = null;
		String AGENT_TYPE = "";
		try {
			json = new org.json.JSONObject();

			conn = ConnectionHelper.getConnection();
			// AuditTrail.InsertAudit(mobileNo);
			int count = IsAGENTExistsCount(mobileNo);
			if (count >= 1) {
				resultJson = CheckInterNalorExternal(mobileNo);
				logger.debug("resultJson:" + resultJson);
				try {
					json.put("COUNT", count);
					json.put("AGENT_TYPE", resultJson.getString("AGENT_TYPE"));
					json.put("USER_STATUS", resultJson.getString("USER_STATUS"));
				} catch (org.json.JSONException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			} else {
				try {
					json.put("COUNT", count);
					json.put("AGENT_TYPE", "INTERNAL");
				} catch (org.json.JSONException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

		} catch (Exception ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return json;

	}

	public static org.json.JSONObject CheckInterNalorExternal(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String bool = "";
		org.json.JSONObject json = null;
		try {
			json = new org.json.JSONObject();
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT AIC.AGENT_TYPE,UI.USER_STATUS FROM AGENT_INFO_COMMON AIC,USER_INFORMATION UI where AIC.COMMON_ID=UI.COMMON_ID AND AIC.COMMON_ID=(select COMMON_ID from AGENT_INFO_COMMON where MOBILE_NO=?)";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				try {
					json.put("AGENT_TYPE", rs.getString(1));
					json.put("USER_STATUS", rs.getString(2));
				} catch (org.json.JSONException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}

		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return json;

	}

	public static boolean updateDSAStatus(String mobileNo, String status) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean bool = false;

		try {
			conn = ConnectionHelper.getConnection();
			String Query = "update USER_INFORMATION set USER_STATUS=? where COMMON_ID=(select ULC.COMMON_ID from USER_LOGIN_CREDENTIALS where ULC.LOGIN_USER_ID=?)";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, status);
			pstmt.setString(2, mobileNo);
			pstmt.executeUpdate();
			bool = true;
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}

	public static boolean updateDSAPINnStatus(String mobileNo, String status, String pin, String rmCode,
			String rmName) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmtpin = null;
		boolean bool = false;

		try {
			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			/*
			 * String Query =
			 * "update USER_INFORMATION set USER_STATUS=?, RM_CODE=?, RM_NAME=? where COMMON_ID=(select COMMON_ID from USER_LOGIN_CREDENTIALS where LOGIN_USER_ID=?)"
			 * ; String Querypin =
			 * "update USER_LOGIN_CREDENTIALS set PASSWORD=? where LOGIN_USER_ID=?";
			 */
			String Query = "update USER_INFORMATION set USER_STATUS=?, RM_CODE=?, RM_NAME=? where COMMON_ID=(select COMMON_ID from AGENT_INFO_COMMON where MOBILE_NO=?)";
			String Querypin = "update AGENT_INFO_COMMON set TPIN=? where MOBILE_NO=?";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, status);
			pstmt.setString(2, rmCode);
			pstmt.setString(3, rmName);
			pstmt.setString(4, mobileNo);
			pstmt.executeUpdate();
			pstmtpin = conn.prepareStatement(Querypin);
			pstmtpin.setString(1, pin);
			pstmtpin.setString(2, mobileNo);
			pstmtpin.executeUpdate();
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
			ConnectionHelper.closeStatement(pstmtpin);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}

	public static boolean updateCUSTPINnStatus(String mobileNo, String pin, String AccNO) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmtpin = null;
		boolean bool = false;

		try {
			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			String Query = "UPDATE MOB_CUSTOMER_MASTER SET STATUS=?,TXN_PIN=? WHERE ID=(SELECT CUST_ID FROM MOB_CONTACT_INFO WHERE MOBILE_NUMBER=?)";
			// String QuryupdateAcc="UPDATE MOB_ACCT_DATA SET ACCT_NO=? WHERE
			// CUST_ID=(SELECT CUST_ID FROM MOB_CONTACT_INFO WHERE MOBILE_NUMBER=?)";
			pstmt = conn.prepareStatement(Query);
			String custstatus = SessionManger.getCustomerStatus(mobileNo);// change by after discussion
			if ("N".equals(custstatus)) {
				pstmt.setString(1, "U");
			} else {
				pstmt.setString(1, "U");// change by sravan 23/08/2017 status A to U
			}
			pstmt.setString(2, pin);
			pstmt.setString(3, mobileNo);
			int status = pstmt.executeUpdate();
			conn.commit();
			if (status > 0) {
				bool = true;

			}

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
			ConnectionHelper.closeStatement(pstmtpin);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}

	public static boolean updateCUSTDesiredPIN(String mobileNo, String pin) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmtpin = null;
		boolean bool = false;

		try {
			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			logger.debug("[BEFORE N STATUS CUSTOMER][MSISDN] [" + mobileNo + "]");
			String Query = "UPDATE MOB_CUSTOMER_MASTER SET STATUS=?,TXN_PIN=? WHERE ID=(SELECT CUST_ID FROM MOB_CONTACT_INFO WHERE MOBILE_NUMBER=?)";
			String Query1 = "UPDATE MOB_CUSTOMER_MASTER SET TXN_PIN=? WHERE ID=(SELECT CUST_ID FROM MOB_CONTACT_INFO WHERE MOBILE_NUMBER=?)";
			String custstatus = SessionManger.getCustomerStatus(mobileNo);
			if ("N".equals(custstatus)) {
				pstmt = conn.prepareStatement(Query);
				pstmt.setString(1, "U");
				pstmt.setString(2, pin);
				pstmt.setString(3, mobileNo);
			} else {
				pstmt = conn.prepareStatement(Query1);
				pstmt.setString(1, pin);
				pstmt.setString(2, mobileNo);
			}

			int status = pstmt.executeUpdate();
			conn.commit();

			if (status > 0) {
				bool = true;
				logger.debug("[AFTER N STATUS CUSTOMER CHANGE TO U][MSISDN] [" + mobileNo
						+ "] date of change state from N to A " + getDate());

			}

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
			ConnectionHelper.closeStatement(pstmtpin);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}

	public static String getDate() {

		Date date = new Date();

		SimpleDateFormat formate = new SimpleDateFormat("dd-MMM-yyyy");

		return formate.format(date);

	}

	public static boolean updateDesirepin(String mobileNo, String pin) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmtpin = null;
		boolean bool = false;

		try {
			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			logger.debug("[BEFORE N STATUS CUSTOMER][MSISDN] [" + mobileNo + "]");
			String Query = "UPDATE MOB_CUSTOMER_MASTER SET STATUS=?,TXN_PIN=? WHERE ID=(SELECT CUST_ID FROM MOB_CONTACT_INFO WHERE MOBILE_NUMBER=?)";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, "U");
			pstmt.setString(2, pin);
			pstmt.setString(3, mobileNo);

			int status = pstmt.executeUpdate();
			conn.commit();

			if (status > 0) {
				bool = true;
				logger.debug("[AFTER N STATUS CUSTOMER CHANGE TO U][MSISDN] [" + mobileNo + "]");

			}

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
			ConnectionHelper.closeStatement(pstmtpin);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}

	public static int updateAccountNo(String mobileNo, String AccNO) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmtpin = null;
		int count = 0;
		try {
			logger.debug("Mobile [" + mobileNo + "]" + " " + "AccountNo [" + AccNO + "]");
			logger.debug("update Account No");
			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			String Query = "UPDATE MOB_ACCT_DATA SET ACCT_NO =? WHERE PRIM_FLAG ='P' AND CUST_ID=(SELECT CUST_ID FROM MOB_CONTACT_INFO WHERE MOBILE_NUMBER=?)";
			// String QuryupdateAcc="UPDATE MOB_ACCT_DATA SET ACCT_NO=? WHERE
			// CUST_ID=(SELECT CUST_ID FROM MOB_CONTACT_INFO WHERE MOBILE_NUMBER=?)";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, AccNO);
			pstmt.setString(2, mobileNo);
			logger.debug("update Account No!!!");
			count = pstmt.executeUpdate();
			conn.commit();
			if (count > 0) {
				return count;
			}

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
			ConnectionHelper.closeStatement(pstmtpin);
			ConnectionHelper.closeConnection(conn);
		}
		return count;

	}

	public static boolean updatePin(String mobileNo, String pin) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean bool = false;

		try {

			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			String Query = "UPDATE MOB_CUSTOMER_MASTER SET TXN_PIN=? WHERE ID=(SELECT CUST_ID FROM MOB_CONTACT_INFO WHERE MOBILE_NUMBER=?)";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, pin);
			pstmt.setString(2, mobileNo);
			int count = pstmt.executeUpdate();
			conn.commit();
			if (count > 0) {
				bool = true;
			}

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

	public static boolean updatestatus(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean bool = false;

		try {
			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			String Query = "update USER_INFORMATION SET USER_STATUS='A' where COMMON_ID=(SELECT COMMON_ID FROM USER_LOGIN_CREDENTIALS WHERE LOGIN_USER_ID=?)";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			pstmt.executeUpdate();
			conn.commit();
			bool = true;
			// System.out.println("boolboolbool:"+bool);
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

	public static boolean createSession(JSONObject sessionparams) {
		boolean bool = false;
		Connection conn = null;
		PreparedStatement pstmt = null;
		Hashtable<Object, Object> toreturn = null;
		int rs = 0;
		try {
			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			toreturn = new Hashtable<Object, Object>();
			long pk = getPrimaryKey();
			toreturn.put("insertID", pk);
			String Query = "insert into MOB_USSD_ACTIVITIES (ID,MSISDN,SESSIONID,STATUS,DATE_CREATED,OPERATORID) VALUES(?,?,?,?,?,?)";
			pstmt = conn.prepareStatement(Query);
			pstmt.setLong(1, pk);
			pstmt.setString(2, sessionparams.getString("msisdn"));
			pstmt.setString(3, sessionparams.getString("sessionid"));
			pstmt.setString(4, sessionparams.getString("0"));
			pstmt.setDate(5, new java.sql.Date(System.currentTimeMillis()));
			pstmt.setString(6, sessionparams.getString("network"));
			rs = pstmt.executeUpdate();
			conn.commit();
			bool = true;
			pstmt.close();
			return bool;
		} catch (SQLException | JSONException ex) {
			try {
				conn.rollback();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
			return bool;
		} finally {
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}

	}

	public static String getDSAPin(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String password = "";

		try {
			conn = ConnectionHelper.getConnection();

			String Query = "SELECT TPIN FROM AGENT_INFO_COMMON where MOBILE_NO=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				password = rs.getString("TPIN");

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return password;

	}

	// CUST RESET PIN
	public static String getOtpvalidation(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String password = "";

		try {
			conn = ConnectionHelper.getConnection();

			String Query = "SELECT MA.OTP AS OTP FROM MOB_CONTACT_INFO MC,MOB_CUSTOMER_MASTER MA WHERE MC.CUST_ID=MA.ID AND MC.MOBILE_NUMBER=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				password = rs.getString("OTP");

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return password;

	}

	public static String ResetPin(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String password = "";

		try {
			conn = ConnectionHelper.getConnection();

			String Query = "SELECT TPIN FROM AGENT_INFO_COMMON where MOBILE_NO=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				password = rs.getString("TPIN");

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return password;

	}

	public static boolean updateRMCode(String rmcode, String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean bool = false;

		try {

			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			String Query = "UPDATE USER_INFORMATION SET RM_CODE=? WHERE COMMON_ID=(select COMMON_ID from USER_LOGIN_CREDENTIALS where  LOGIN_USER_ID=?)";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, rmcode);
			pstmt.setString(2, mobileNo);
			int i = pstmt.executeUpdate();
			conn.commit();
			bool = true;
		} catch (SQLException ex) {
			try {
				conn.rollback();
			} catch (SQLException e) {
				e.printStackTrace();
			}
			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}

	public static String getBranchCode(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String branchcode = "";

		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT LOCATION FROM USER_INFORMATION  WHERE COMMON_ID=(select COMMON_ID from AGENT_INFO_COMMON where MOBILE_NO=?)";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				branchcode = rs.getString("LOCATION");

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return branchcode;

	}

	public static int updateBranchCode(String branchCode, String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		int count = 0;
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "UPDATE USER_INFORMATION SET LOCATION=? WHERE COMMON_ID=(SELECT COMMON_ID FROM AGENT_INFO_COMMON WHERE MOBILE_NO=?)";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, branchCode);
			pstmt.setString(2, mobileNo);
			logger.debug("Query: " + Query);
			count = pstmt.executeUpdate();
			conn.commit();
			if (count > 0) {
				return count;
			} else {
				return count;
			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return count;

	}

	public static long getPrimaryKey() {
		SimpleDateFormat outformat = new SimpleDateFormat("yyddMMHmmss");
		String refID = null;

		try {
			String year = outformat.format(new Date());

			Random rnd = new Random();
			int n = 1000 + rnd.nextInt(9000);
			refID = year + n;
			Long refidint = Long.parseLong(refID);

			return refidint;

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return (Long) 0L;
	}

	// insert into MOB_USSD_ACTIVITIES
	// (ID,MSISDN,SESSIONID,STATUS,DATE_CREATED,OPERATORID)
	// values(v_primarykey, v_msisdn,v_sessionid,'0',SYSDATE,v_operatorid);
	public static org.json.JSONObject merchantPaymentRequest(org.json.JSONObject json) {

		Connection conn = null;
		PreparedStatement pstmt = null;
		int rs = 0;
		org.json.JSONObject resp = null;
		try {
			conn = ConnectionHelper.getConnection();
			resp = new org.json.JSONObject();
			conn.setAutoCommit(false);
			long pk = getPrimaryKey();
			String Query = "insert into MERCHANT_PAYMENT (SLNO,MERCHANT_REF_NO,AMOUT,TXN_DATE,USER_ID,STATUS) VALUES(?,?,?,sysdate,?,?)";
			pstmt = conn.prepareStatement(Query);
			pstmt.setLong(1, pk);
			try {
				pstmt.setString(2, json.getString("MERCHANT_REFNO"));
				pstmt.setString(3, json.getString("ENTER_AMOUNT"));
				pstmt.setString(4, json.getString("USSD_LOGIN_ID"));
				pstmt.setString(5, "R");
			} catch (org.json.JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			rs = pstmt.executeUpdate();
			if (rs > 0) {
				try {
					resp.put("respCode", "00");
				} catch (org.json.JSONException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			} else {
				try {
					resp.put("respCode", "01");
				} catch (org.json.JSONException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			conn.commit();
			pstmt.close();
			return resp;
		} catch (SQLException ex) {
			try {
				conn.rollback();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
			return resp;
		} finally {
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}

	}

	public static org.json.JSONObject getokenDetaisl(String refNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		org.json.JSONObject request = null;
		try {
			conn = ConnectionHelper.getConnection();
			request = new org.json.JSONObject();
			int count = getokencount(refNo);
			if (count > 0) {
				String Query = "select CHANNAL,TRANS_TYPE,TRANS_TYPE_SERVICE,STATUS from CARDLESS_CASH_REQUEST where TOKEN=?";
				pstmt = conn.prepareStatement(Query);
				pstmt.setString(1, refNo);
				rs = pstmt.executeQuery();
				if (rs.next()) {
					try {
						request.put("CHANNAL", rs.getString("CHANNAL"));
						request.put("TRANS_TYPE", rs.getString("TRANS_TYPE"));
						request.put("TRANS_TYPE_SERVICE", rs.getString("TRANS_TYPE_SERVICE"));
						request.put("STATUS", rs.getString("STATUS"));
						request.put("respCode", "00");
					} catch (org.json.JSONException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

				}
			} else {
				try {
					request.put("respCode", "01");
				} catch (org.json.JSONException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return request;

	}
	//

	public static int getokencount(String refNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		org.json.JSONObject request = null;
		int count = 0;
		try {
			conn = ConnectionHelper.getConnection();
			request = new org.json.JSONObject();
			String Query = "Select COUNT(*) AS TOKENCOUNT FROM CARDLESS_CASH_REQUEST where TOKEN=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, refNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				count = rs.getInt("TOKENCOUNT");

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return count;

	}

	public static int calCalToken(String refNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		org.json.JSONObject request = null;
		int count = 0;
		try {
			conn = ConnectionHelper.getConnection();
			request = new org.json.JSONObject();
			// String Query = "Select COUNT(*) AS TOKENCOUNT FROM CARDLESS_CASH_REQUEST
			// where TOKEN=?";
			String Query = "UPDATE CARDLESS_CASH_REQUEST SET STATUS='C' WHERE TOKEN=?";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, refNo);
			count = pstmt.executeUpdate();
			conn.commit();
			if (count > 0) {
				return count;
			}

		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return count;

	}

	public static void gettimeTimeDiff() {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Timestamp tm = null;
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "Select TXN_TIME FROM CARDLESS_CASH_REQUEST where TOKEN=?";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, "4615597937");
			rs = pstmt.executeQuery();

			if (rs.next()) {
				tm = rs.getTimestamp("TXN_TIME");

			}
			// 2017-03-22 16:03:58.18
			System.out.println("Get Time Stamp::" + tm);

			Timestamp timestamp = new Timestamp(System.currentTimeMillis());
			System.out.println("Current Time stamp: " + timestamp);
			long milliseconds1 = tm.getTime();
			long milliseconds2 = timestamp.getTime();
			long diff = milliseconds2 - milliseconds1;
			/*
			 * long diffSeconds = diff / 1000;
			 * System.out.println("Method 1 ["+diffSeconds+"]");
			 */
			long diffMinutes = diff / (60 * 1000);
			System.out.println("Method 1 [" + diffMinutes + "]");
			if (diffMinutes <= 20) {
				System.out.println("Action OK");
			} else {
				System.out.println("Action  Not OK");
			}

		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}

	}

	public static String getcustomername(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String cust_name = null;

		try {
			conn = ConnectionHelper.getConnection();

			String Query = "select FIRST_NAME from  MOB_CUSTOMER_MASTER WHERE ID=(SELECT CUST_ID FROM MOB_CONTACT_INFO WHERE MOBILE_NUMBER=?)";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				cust_name = rs.getString("FIRST_NAME");

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return cust_name;

	}

	public static String getcustomercode(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String customercode = null;

		try {
			conn = ConnectionHelper.getConnection();

			String Query = "select CUSTOMER_CODE from  MOB_CUSTOMER_MASTER WHERE ID=(SELECT CUST_ID FROM MOB_CONTACT_INFO WHERE MOBILE_NUMBER=?)";

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				customercode = rs.getString("CUSTOMER_CODE");

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return customercode;

	}

	public static String checkTypeofCustomer(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		String status = "";
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT CUST_TYPE FROM MOB_CONTACT_INFO WHERE  MOBILE_NUMBER=?";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				status = rs.getString("CUST_TYPE") == null ? "NA" : rs.getString("CUST_TYPE");

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		logger.debug("Boolean values::" + bool);
		return status;
	}

	public static String getWalletCustomerstatus(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		String status = "";
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT MA.W_STATUS AS CUSTSTATUS FROM MOB_CONTACT_INFO MC,MOB_CUSTOMER_MASTER MA WHERE MC.CUST_ID=MA.ID AND MC.CUST_TYPE='W' AND  MC.MOBILE_NUMBER=?";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				status = rs.getString("CUSTSTATUS");

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		logger.debug("Boolean values::" + bool);
		return status;
	}

	public static boolean updatemigrationdatastatus(String mobileNo, String status) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean bool = false;

		try {
			conn = ConnectionHelper.getConnection();
			String Query = "update CUSTOMER_MIGRATION_TBL set MIGRATION_STATUS=? WHERE  MOBILE_NUMBER=?";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, status);
			pstmt.setString(2, mobileNo);
			pstmt.executeUpdate();
			bool = true;
			conn.commit();
			logger.debug("MIGRATE-USER:[" + mobileNo + "] STATUS:[" + bool + "]");
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return bool;

	}

	public static JSONObject checkwithtypeofAccount(String MobileNo) {
		Connection connection = null;
		PreparedStatement pstmt = null;
		String qry = "SELECT MAD.ACCT_NO FROM MOB_ACCT_DATA MAD ,MOB_CONTACT_INFO MCI WHERE MAD.CUST_ID=MCI.CUST_ID and PRIM_FLAG ='P' and MOBILE_NUMBER=?";
		String qry1 = "SELECT MAD.ACCT_NO FROM WALLET_ACCT_DATA MAD ,MOB_CONTACT_INFO MCI WHERE MAD.CUST_ID=MCI.CUST_ID and PRIM_FLAG ='P' and MOBILE_NUMBER=?";
		String AccountNo = null;
		ResultSet rs = null;
		String custstatus = null;
		JSONObject responce = null;
		String acc_status = null;
		try {
			responce = new JSONObject();
			custstatus = SessionManger.checkTypeofCustomer(MobileNo);
			System.out.println("STATUS: " + custstatus);
			connection = ConnectionHelper.getConnection();
			if ("M".equals(custstatus) || "B".equals(custstatus)) {
				acc_status = chekaccountstatus(MobileNo);
				pstmt = connection.prepareStatement(qry);
			} else {
				pstmt = connection.prepareStatement(qry1);
				acc_status = "W";
			}
			pstmt.setString(1, MobileNo);

			rs = pstmt.executeQuery();
			logger.debug("res: " + rs);
			if (rs.next()) {
				AccountNo = rs.getString(1);
			}
			System.out.println("account: : " + AccountNo);
			responce.put("AccountNo", AccountNo);
			responce.put("customer_status", custstatus);
			responce.put("acc_status", acc_status);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return responce;

	}

	public static String chekaccountstatus(String mobileno) {
		Connection connection = null;
		PreparedStatement pstmt = null;

		String qry = "SELECT MAD.ACCOUNT_STATUS FROM MOB_ACCT_DATA MAD ,MOB_CONTACT_INFO MCI WHERE MAD.CUST_ID=MCI.CUST_ID and PRIM_FLAG ='P' and MOBILE_NUMBER=?";
		ResultSet rs = null;
		String Status = null;
		try {
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(qry);
			pstmt.setString(1, mobileno);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				Status = rs.getString(1) == null ? "NA" : rs.getString(1);
			}
			logger.debug("Status" + Status);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			ConnectionHelper.closePreparedStatement(pstmt);
			ConnectionHelper.closeConnection(connection);
		}
		return Status;

	}

	public static boolean getcustomercustid(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt1 = null;
		ResultSet rs1 = null;
		String custid = "";
		boolean status = false;
		String checkinaccountdate = null;
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "select CUST_ID from MOB_CONTACT_INFO where MOBILE_NUMBER=?";
			System.out.println("Query->"+Query);
			pstmt1 = conn.prepareStatement(Query);
			pstmt1.setString(1, mobileNo);
			rs1 = pstmt1.executeQuery();
			if (rs1.next()) {
				custid = rs1.getString("CUST_ID");
			}
			if (custid != null) {
				status = true;
			}
			System.out.println("CUST ID::" + custid + " STATUS::" + status);

		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs1);
			ConnectionHelper.closeStatement(pstmt1);
			ConnectionHelper.closeConnection(conn);
		}
		return status;

	}

	public static int updateprimAccountNo(String mobileNo, String AccNO) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmtpin = null;
		PreparedStatement pstmt2 = null;
		int count = 0;
		String custid = "";

		try {
			logger.debug("Mobile [" + mobileNo + "]" + " " + "AccountNo [" + AccNO + "]");
			logger.debug("update Account No");
			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			custid = getcustid(mobileNo);
			pstmt2 = conn.prepareStatement(
					"INSERT INTO  MOB_ACCT_DATA(ID,CUST_ID,ACCT_NO,ACCT_NAME,BRANCH_CODE,ACCT_TYPE,ALIAS_NAME,APP_TYPE,ACCT_STATUS,PRIM_FLAG,DATE_CREATED,CREATED_BY,ISO_CURRENCY_CODE,REG_STATUS,INSTITUTE,AUTH_FLAG) "
							+ "values(MOB_ACCT_DATA_ID_SEQ.NEXTVAL,?,?,?,?,?,?,'MOBILE','A','P',sysdate,'MISACC',?,'Registered','INSTID2','AUP')");

			// SessionManger.getcustomername(requestparams.getString(REQUEST_KEY_MSISDN))
			pstmt2.setString(1, custid);
			pstmt2.setString(2, AccNO);
			pstmt2.setString(3, SessionManger.getcustomername(mobileNo));
			pstmt2.setString(4, "");
			pstmt2.setString(5, "");
			pstmt2.setString(6, SessionManger.getcustomername(mobileNo));
			pstmt2.setString(7, "");
			count = pstmt2.executeUpdate();
			conn.commit();
			if (count > 0) {
				return count;
			}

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
			ConnectionHelper.closeStatement(pstmtpin);
			ConnectionHelper.closeConnection(conn);
		}
		return count;

	}

	public static String getcustid(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		ResultSet rs = null;
		ResultSet rs1 = null;
		String custid = "";
		int count = 0;
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "select CUST_ID from MOB_CONTACT_INFO where MOBILE_NUMBER=?";
			String CountQuery = "select count(*) as COUNT from MOB_CONTACT_INFO where MOBILE_NUMBER=?";
			pstmt = conn.prepareStatement(CountQuery);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				count = rs.getInt("COUNT");
				logger.debug("COUNT: " + count);

			}
			if (count == 1) {
				pstmt1 = conn.prepareStatement(Query);
				pstmt1.setString(1, mobileNo);
				rs1 = pstmt1.executeQuery();
				if (rs1.next()) {
					custid = rs1.getString("CUST_ID");
				}
			} else {

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeResultSet(rs1);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeStatement(pstmt1);
			ConnectionHelper.closeConnection(conn);
		}
		return custid;

	}

	public static JSONArray getaccountswithbala(org.json.JSONObject Stringjson) {
		String returnval = "";
		JSONArray jsarry = null;
		org.json.JSONObject objects = null;
		String account = null;
		String actwithbal = null;
		JSONArray accarry = new JSONArray();
		// Stringjson="{\"Accounts\":[{\"actcur\":\"NGN\",\"product\":\"SA_019\",\"actwithbal\":\"200,000.40\",\"account\":\"0050579548\",\"status\":\"ACCOUNT
		// OPEN - NO DEBIT\",\"actname\":\"ISEDU
		// YUSUF\"},{\"actcur\":\"NGN\",\"product\":\"SA_014\",\"actwithbal\":\"5,022.80\",\"account\":\"0064434279\",\"status\":\"ACCOUNT
		// OPEN - NO DEBIT\",\"actname\":\"NA ISEDU
		// YUSUF\"},{\"actcur\":\"NGN\",\"product\":\"SA_014\",\"actwithbal\":\"0.00\",\"account\":\"0064059214\",\"status\":\"ACCOUNT
		// OPEN - NO DEBIT\",\"actname\":\"NA ISEDU
		// YUSUF\"},{\"actcur\":\"NGN\",\"product\":\"CA_100\",\"actwithbal\":\"9,943,836.98\",\"account\":\"0040841945\",\"status\":\"ACCOUNT
		// OPEN REGULAR\",\"actname\":\"ISEDU
		// YUSUF\"},{\"actcur\":\"NGN\",\"product\":\"SA_009\",\"actwithbal\":\"383,134.91\",\"account\":\"0042001143\",\"status\":\"ACCOUNT
		// OPEN REGULAR\",\"actname\":\"ISEDU OLIVIA OTE\"}],\"rescode\":\"00\"}";

		try {
			// org.json.JSONObject obj=new org.json.JSONObject(Stringjson);

			jsarry = Stringjson.getJSONArray("Accounts");
			// jsarry=checkrep.getJSONArray("Accounts");
			for (int i = 0; i < jsarry.length(); i++) {
				objects = jsarry.getJSONObject(i);

				logger.debug(objects.getString("account") + "==" + objects.getString("product"));
				account = objects.getString("account");
				actwithbal = objects.getString("actwithbal");
				returnval = account + "-" + actwithbal;
				accarry.put(returnval);

			}
		} catch (org.json.JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return accarry;

	}

	public static String getCustomerchannelstatus(String mobileNo) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean bool = false;
		String status = "";
		try {
			conn = ConnectionHelper.getConnection();
			String Query = "SELECT MA.USSD_STATUS FROM MOB_CUSTOMER_MASTER MA,MOB_CONTACT_INFO MCI WHERE MA.ID=MCI.CUST_ID and MCI.MOBILE_NUMBER=?";
			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, mobileNo);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				status = rs.getString(1);

			}
		} catch (SQLException ex) {

			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		logger.debug("Boolean values::" + bool);
		return status;

	}

	public static int updatechanellstatus(String mobileno) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		int count = 0;
		try {

			conn = ConnectionHelper.getConnection();
			conn.setAutoCommit(false);
			String Query1 = "UPDATE MOB_CUSTOMER_MASTER SET USSD_STATUS =?,CHANNEL_DEACTIVE_DATE=sysdate WHERE ID=(SELECT CUST_ID FROM MOB_CONTACT_INFO  WHERE MOBILE_NUMBER=?)";
			String Query2 = "UPDATE MOB_CUSTOMER_MASTER SET USSD_STATUS =?,CHANNEL_ACTIVATE_DATE=sysdate WHERE ID=(SELECT CUST_ID FROM MOB_CONTACT_INFO  WHERE MOBILE_NUMBER=?)";

			String custstatus = SessionManger.getCustomerchannelstatus(mobileno);
			if ("A".equals(custstatus)) {
				pstmt = conn.prepareStatement(Query1);
				System.out.println("STATUS A TO L CHANNEL");
				pstmt.setString(1, "L");
				// pstmt.setString(2, mobileno);
			} else if ("L".equals(custstatus)) {
				pstmt = conn.prepareStatement(Query2);
				System.out.println("STATUS L TO A CHANNEL");
				pstmt.setString(1, "A");
			}

			pstmt.setString(2, mobileno);
			count = pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException ex) {
			try {
				conn.rollback();
			} catch (SQLException e) {
				e.printStackTrace();
			}
			ex.printStackTrace();
		} finally {
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		return count;

	}

	public static void main(String Args[]) {
		// gettimeTimeDiff();
		// System.out.println(updateprimAccountNo("2348028512049","12321232"));
		// System.out.println(getcustomercustid("2348028512049"));
		// System.out.println(getaccountswithbala(""));
		System.out.println(getprimaryAcBranchcode("2348028512049"));
	}
}
