package com.pscs.ussd.db;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.sql.Types;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Hashtable;
import java.util.Random;

import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.moneyx.util.ConnectionHelper;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.Queries;

import oracle.jdbc.OracleTypes;

/**
 * @author user1
 *
 */
public class mob_ussd_activities {

	String childs = "";
	JSONObject json, json2, json3 = null;
	JSONArray payments = new JSONArray();
	JSONArray reports = new JSONArray();
	JSONArray reports2 = new JSONArray();
	JSONArray reports3 = new JSONArray();

	private Logger logger = Logger.getLogger(mob_ussd_activities.class);

	/**
	 * 
	 * @return Json object
	 */
	public JSONObject checkMnoActive(String columnname, String operatorid) {
		JSONObject responseJSON = null;
		String sql = "select " + columnname + " FROM MN_OPERATORS WHERE OPERATORID = ?";
		Connection connection = null;
		PreparedStatement pstmt = null;
		JSONObject json = null;
		ResultSet rs = null;
		JSONArray details = null;

		try {
			logger.debug("|checkMnoActive| Inside Get Limits.");
			responseJSON = new JSONObject();
			details = new JSONArray();
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(sql);
			pstmt.setString(1, operatorid);
			rs = pstmt.executeQuery();

			responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");

			int count = 0;
			while (rs.next()) {
				json = new JSONObject();
				json.put("SUPPORTS_PINLESS", rs.getString(1));
				details.put(json);
				json = null;
				count++;
			}

			if (count < 1) {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");
			} else {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "1");
			}

			responseJSON.put("activedetails", details);
			logger.debug("|checkMnoActive| Successfully executed.");
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			logger.error("|checkMnoActive| SQLException occured..", sqle);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|checkMnoActive| Exception occured..", e);
		} finally {
			details = null;
			closeResultSet(rs);
			closePreparedStatement(pstmt);
			closeConnection(connection);
		}
		return responseJSON;
	}

	/**
	 * 
	 * @return Json object
	 */
	public JSONObject getLimits(String serviceid) {
		JSONObject responseJSON = null;
		String sql = "select FROM_VALUE,TO_VALUE,FREQUENCY from MOB_PRODUCTS_SERVICE_MAP WHERE SERVICE_ID='" + serviceid
				+ "'";
		Connection connection = null;
		PreparedStatement pstmt = null;
		JSONObject json = null;
		ResultSet rs = null;
		JSONArray details = null;

		try {
			logger.debug("|getLimits| Inside Get Limits.");
			responseJSON = new JSONObject();
			details = new JSONArray();
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(sql);

			rs = pstmt.executeQuery();

			responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");

			int count = 0;
			while (rs.next()) {
				json = new JSONObject();
				json.put("FROM_VALUE", rs.getString(1));
				json.put("TO_VALUE", rs.getString(2));
				json.put("FREQUENCY", rs.getString(3));
				details.put(json);
				json = null;
				count++;
			}

			if (count < 1) {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");
			} else {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "1");
			}

			responseJSON.put("limitdetails", details);
			logger.debug("|getLimits| Successfully executed.");
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			logger.error("|getLimits| SQLException occured..", sqle);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|getLimits| Exception occured..", e);
		} finally {
			details = null;
			closeResultSet(rs);
			closePreparedStatement(pstmt);
			closeConnection(connection);
		}
		return responseJSON;
	}

	/**
	 * 
	 * @return Json object
	 */
	public JSONObject getTotalTranlogAmount(String serviceid, String msisdn, long diff) {
		JSONObject responseJSON = null;
		Connection connection = null;
		CallableStatement cstmt = null;
		JSONObject json = null;
		ResultSet rs = null;
		JSONArray details = null;

		try {
			logger.debug("|getTotalTranlogAmount|Obtaining tranlog amount for SERVICEID=" + serviceid + "|MSISDN="
					+ msisdn + "|DAY DIFFERENCE:" + diff);
			responseJSON = new JSONObject();
			details = new JSONArray();
			connection = ConnectionHelper.getConnection();
			cstmt = connection.prepareCall(Queries.GET_TOTAL_TRANLOG);
			cstmt.setString(1, msisdn);
			cstmt.setString(2, serviceid);
			cstmt.setString(3, "S");
			cstmt.setLong(4, diff);
			cstmt.registerOutParameter(5, Types.VARCHAR);
			cstmt.registerOutParameter(6, OracleTypes.CURSOR);
			cstmt.executeQuery();

			rs = (ResultSet) cstmt.getObject(6);

			responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");

			int count = 0;
			while (rs.next()) {
				json = new JSONObject();
				json.put("TOTAL", rs.getString(1));
				details.put(json);
				json = null;
				count++;
			}

			if (count < 1) {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");
			} else {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "1");
			}

			responseJSON.put("getTotalTranlogAmount", details);
			logger.debug("|getTotalTranlogAmount| Successfully executed.=" + responseJSON);
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			logger.error("|getTotalTranlogAmount| SQLException occured..", sqle);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|getTotalTranlogAmount| Exception occured..", e);
		} finally {
			details = null;
			closeResultSet(rs);
			closeCallableStatement(cstmt);
			closeConnection(connection);
		}
		return responseJSON;
	}

	public void updatePinStatus(String custid, int status) {

		String sql = "UPDATE MOB_CUSTOMER_MASTER SET PIN_STATUS=? WHERE ID=?";
		ResultSet rs = null;
		Connection connection = null;
		PreparedStatement pstmt = null;
		try {
			logger.debug("|updatePinStatus| Inside Update Pin Status.");
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(sql);
			pstmt.setInt(1, status);
			pstmt.setString(2, custid);

			pstmt.executeUpdate();

			connection.commit();
			logger.debug("|updatePinStatus| Successfully exeuted Update Pin Status.");
		} catch (SQLIntegrityConstraintViolationException ex) {
			ex.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {

				e1.printStackTrace();
			}
			logger.error("|updatePinStatus| SQLException occured..", ex);
		} catch (Exception e) {
			e.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {

				e1.printStackTrace();
			}
			logger.error("|updatePinStatus| Exception occured..", e);
		} finally {
			sql = null;
			closeResultSet(rs);
			closePreparedStatement(pstmt);
			closeConnection(connection);
		}

	}

	public void pinRetries(String custid, boolean increase) {

		String sql = null;
		Connection connection = null;
		PreparedStatement pstmt = null;

		try {
			logger.debug("|pinRetries| Inside Pin Tries.");
			if (increase) {
				sql = "UPDATE MOB_CUSTOMER_MASTER SET PIN_RETRIES=PIN_RETRIES+1,LAST_LOGIN_CHECK=sysdate WHERE ID=?";
			} else {
				sql = "UPDATE MOB_CUSTOMER_MASTER SET PIN_RETRIES= 0,LAST_LOGIN_CHECK=sysdate WHERE ID=?";
			}

			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(sql);
			pstmt.setString(1, custid);

			pstmt.executeUpdate();

			connection.commit();
			logger.debug("|pinRetries| Successfully executed pin retries.");
		} catch (SQLIntegrityConstraintViolationException ex) {
			ex.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {

				e1.printStackTrace();
			}
			logger.error("|pinRetries| SQLException occured..", ex);
		} catch (Exception e) {
			e.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {

				e1.printStackTrace();
			}
			logger.error("|pinRetries| Exception occured..", e);
		} finally {
			sql = null;
			closePreparedStatement(pstmt);
			closeConnection(connection);
		}

	}

	public void updateTranlog(String tranlogID, String status, String desc) {

		String sql = "UPDATE TRAN_LOG SET STATUS=?,STATUS_DESC=? WHERE TRANLOG_PK=?";
		Connection connection = null;
		PreparedStatement pstmt = null;
		try {
			logger.debug("|updateTranlog| Inside Session Update.");
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(sql);
			pstmt.setString(1, status);
			pstmt.setString(2, desc);
			pstmt.setString(3, tranlogID);

			pstmt.executeUpdate();

			connection.commit();
			logger.debug("|updateTranlog| Successfully executed update tranlog.");
		} catch (SQLIntegrityConstraintViolationException ex) {
			ex.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {

				e1.printStackTrace();
			}
			logger.error("|updateTranlog| SQLException occured..", ex);
		} catch (Exception e) {
			e.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {

				e1.printStackTrace();
			}
			logger.error("|updateTranlog| Exception occured..", e);
		} finally {
			sql = null;
			closePreparedStatement(pstmt);
			closeConnection(connection);
		}

	}

	public String insertTranlogMPESA(String tranlogID, String TRANLOG_PK, String TXN_ID, String TXN_TIME,
			String TXN_AMOUNT, String MSISDN, String STATUS, String DATE_CREATED, String TXN_TYPE, String INSTITUTE,
			String OPERATOR, String CREDIT_AC, String DEBIT_AC, String NARRATION, String CHANNELID, String POSTING_RRN,
			String CUST_ID, String PROCESSING_CODE, String STAN, String POSTING_DATE, String field90) {

		Date dNow = new Date();
		SimpleDateFormat ft = new SimpleDateFormat("dd-MM-yy");
		String date = ft.format(dNow);
		String sql = " ";
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean flag = false;
		String tranId = null;
		try {
			logger.debug("|insertTranlogMPESA| Inside Tranlog Mpesa.");
			sql = "INSERT INTO TRAN_LOG ( " + "TRANLOG_PK," + "TXN_ID," + "TXN_TIME," + "TXN_AMOUNT," + "MSISDN,"
					+ "STATUS," + "DATE_CREATED," + "TXN_TYPE," + "INSTITUTE," + "OPERATOR," + "CREDIT_AC,"
					+ "DEBIT_AC," + "NARRATION," + "CHANNELID," + "POSTING_RRN," + "CUST_ID," + "PROCESSING_CODE,"
					+ "STAN," + "POSTING_DATE,REVERSAL_STRING) VALUES (?,?,to_date('" + date
					+ "','DD-MM-RR'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(sql);
			pstmt.setString(1, tranlogID);
			pstmt.setString(2, tranlogID);
			pstmt.setString(3, TXN_AMOUNT);
			pstmt.setString(4, MSISDN);
			pstmt.setString(5, STATUS);
			pstmt.setTimestamp(6, oracleTimeStamp());
			pstmt.setString(7, TXN_TYPE);
			pstmt.setString(8, INSTITUTE);
			pstmt.setString(9, OPERATOR);
			pstmt.setString(10, CREDIT_AC);
			pstmt.setString(11, DEBIT_AC);
			pstmt.setString(12, NARRATION);
			pstmt.setString(13, CHANNELID);
			pstmt.setString(14, POSTING_RRN);
			pstmt.setString(15, CUST_ID);
			pstmt.setString(16, PROCESSING_CODE);
			pstmt.setString(17, STAN);
			pstmt.setTimestamp(18, oracleTimeStamp());
			pstmt.setString(19, field90);
			pstmt.executeUpdate();

			connection.commit();
			flag = true;
			logger.debug("|insertTranlogMPESA| successfully executed tranlog mpesa.");
		} catch (SQLIntegrityConstraintViolationException ex) {
			ex.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {

				e1.printStackTrace();
			}
			logger.error("|insertTranlogMPESA| SQLException occured..", ex);
		} catch (Exception e) {
			e.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {

				e1.printStackTrace();
			}
			logger.error("|insertTranlogMPESA| Exception occured..", e);
		} finally {
			sql = null;
			dNow = null;
			ft = null;
			date = null;
			closeResultSet(rs);
			closePreparedStatement(pstmt);
			closeConnection(connection);

			if (flag) {
				tranId = tranlogID;
			}

		}
		return tranId;

	}

	/**
	 * insertTranlog(tranlogID,"", "", "", amount, msisdn, tranloginsert, "",
	 * "BALINQ", "INSTID1", "OPID1", BFUBCREDITACCOUNT, "", Narration, "2", rrn,
	 * custid, processing, stan, "")
	 * 
	 * @return
	 */
	public String insertTranlog(String tranlogID, String TRANLOG_PK, String TXN_ID, String TXN_TIME, String TXN_AMOUNT,
			String MSISDN, String STATUS, String DATE_CREATED, String TXN_TYPE, String INSTITUTE, String OPERATOR,
			String CREDIT_AC, String DEBIT_AC, String NARRATION, String CHANNELID, String POSTING_RRN, String CUST_ID,
			String PROCESSING_CODE, String STAN, String POSTING_DATE) {

		Date dNow = new Date();
		SimpleDateFormat ft = new SimpleDateFormat("dd-MM-yy");
		String date = ft.format(dNow);
		String sql = " ";
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean flag = false;
		String tranId = null;
		try {
			logger.debug("|insertTranlog| Inside insert tranlog.");
			sql = "INSERT INTO TRAN_LOG ( " + "TRANLOG_PK," + "TXN_ID," + "TXN_TIME," + "TXN_AMOUNT," + "MSISDN,"
					+ "STATUS," + "DATE_CREATED," + "TXN_TYPE," + "INSTITUTE," + "OPERATOR," + "CREDIT_AC,"
					+ "DEBIT_AC," + "NARRATION," + "CHANNELID," + "POSTING_RRN," + "CUST_ID," + "PROCESSING_CODE,"
					+ "STAN," + "POSTING_DATE) VALUES (?,?,to_date('" + date
					+ "','DD-MM-RR'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(sql);
			pstmt.setString(1, tranlogID);
			pstmt.setString(2, tranlogID);
			pstmt.setString(3, TXN_AMOUNT);
			pstmt.setString(4, MSISDN);
			pstmt.setString(5, STATUS);
			pstmt.setTimestamp(6, oracleTimeStamp());
			pstmt.setString(7, TXN_TYPE);
			pstmt.setString(8, INSTITUTE);
			pstmt.setString(9, OPERATOR);
			pstmt.setString(10, CREDIT_AC);
			pstmt.setString(11, DEBIT_AC);
			pstmt.setString(12, NARRATION);
			pstmt.setString(13, CHANNELID);
			pstmt.setString(14, POSTING_RRN);
			pstmt.setString(15, CUST_ID);
			pstmt.setString(16, PROCESSING_CODE);
			pstmt.setString(17, STAN);
			pstmt.setTimestamp(18, oracleTimeStamp());
			pstmt.executeUpdate();

			connection.commit();
			logger.debug("|insertTranlog| succesfully executed tranlog insertion.");
			flag = true;
		} catch (SQLIntegrityConstraintViolationException ex) {
			ex.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {

				e1.printStackTrace();
			}
			logger.error("|insertTranlog| SQLException occured..", ex);
		} catch (Exception e) {
			e.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {

				e1.printStackTrace();
			}
			logger.error("|insertTranlog| Exception occured..", e);
		} finally {
			sql = null;
			dNow = null;
			ft = null;
			date = null;
			closeResultSet(rs);
			closePreparedStatement(pstmt);
			closeConnection(connection);

			if (flag) {
				tranId = tranlogID;
			}

		}
		return tranId;
	}

	public JSONObject getServicePacksMain(String subproduct, String institute, String operator) {

		Connection connection = null;
		CallableStatement cstmt = null;
		ResultSet rs = null;

		JSONArray details = null;
		JSONObject json = null;
		JSONObject responseJSON = null;

		try {
			logger.debug("|getServicePacksMain| Inside Get Service Packs Main.");
			details = new JSONArray();
			responseJSON = new JSONObject();
			connection = ConnectionHelper.getConnection();
			cstmt = connection.prepareCall(Queries.GET_SP_MAIN);

			cstmt.setString(1, subproduct);
			cstmt.setString(2, institute);
			cstmt.setString(3, operator);
			cstmt.registerOutParameter(4, Types.VARCHAR);
			cstmt.registerOutParameter(5, OracleTypes.CURSOR);
			cstmt.executeQuery();

			rs = (ResultSet) cstmt.getObject(5);
			int count = 0;
			while (rs.next()) {
				json = new JSONObject();

				json.put("MENU_TYPE", rs.getString(1));
				json.put("DISPLAY_NAME", rs.getString(2));
				json.put("TITLE", rs.getString(3));
				json.put("MENU_CODE", rs.getString(4));
				json.put("MENU_ORDER", rs.getString(5));
				json.put("USSD_PROCESSOR", rs.getString(6));
				json.put("PROCESSOR_METHOD", rs.getString(7));
				details.put(json);
				json = null;
				count++;
			}

			if (count < 1) {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");
			} else {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "1");
			}

			rs.close();
			responseJSON.put("spdetails", details);
			logger.debug("|getServicePacksMain| Successfully executed service pack main with Result="+responseJSON.toString());
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			logger.error("|getServicePacksMain| SQLException occured..", sqle);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|getServicePacksMain| Exception occured..", e);
		} finally {
			details = null;
			closeResultSet(rs);
			closeCallableStatement(cstmt);
			closeConnection(connection);
		}
		return responseJSON;
	}

	public JSONObject getServicePacksChildren(String menucode) {
		JSONObject responseJSON = new JSONObject();
		Connection connection = null;
		JSONObject json = null;
		ResultSet rs = null;
		JSONArray details = null;
		CallableStatement cstmt = null;

		try {
			logger.debug("|getServicePacksChildren| Inside GetServicePacks Children...");
			details = new JSONArray();
			connection = ConnectionHelper.getConnection();
			cstmt = connection.prepareCall(Queries.GET_SP_CHILDREN);

			cstmt.setString(1, menucode);
			cstmt.registerOutParameter(2, Types.VARCHAR);
			cstmt.registerOutParameter(3, OracleTypes.CURSOR);
			cstmt.executeQuery();

			rs = (ResultSet) cstmt.getObject(3);
			int count = 0;
			while (rs.next()) {
				json = new JSONObject();

				json.put("MENU_TYPE", rs.getString(1));
				json.put("DISPLAY_NAME", rs.getString(2));
				json.put("TITLE", rs.getString(3));
				json.put("MENU_CODE", rs.getString(4));
				json.put("MENU_ORDER", rs.getString(5));
				json.put("USSD_PROCESSOR", rs.getString(6));
				json.put("PROCESSOR_METHOD", rs.getString(7));
				details.put(json);
				json = null;
				count++;
			}

			if (count < 1) {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");
			} else {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "1");
			}

			rs.close();
			responseJSON.put("spdetails", details);
			logger.debug("|getServicePacksChildren| Successfully exit from getServicePacksChildren...");
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			logger.error("|getServicePacksChildren| Exception occured..", sqle);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|getServicePacksChildren| Exception occured..", e);
		} finally {
			json = null;
			details = null;
			closeResultSet(rs);
			closeCallableStatement(cstmt);
			closeConnection(connection);
		}
		return responseJSON;
	}

	public void insertSMS(String msisdn, String keys_value, String templateID) {

		Connection connection = null;
		PreparedStatement ps3 = null;
		String query = null;
		Random rnd = null;
		String reference = null;
		Date dNow = null;
		SimpleDateFormat ft = null;
		String date = null;
		try {
			logger.debug("|insertSMS| Inside Insert SMS ...");
			connection = ConnectionHelper.getConnection();
			rnd = new Random();
			int number = 10000000 + rnd.nextInt(99999999);
			reference = String.valueOf(number);
			dNow = new Date();
			ft = new SimpleDateFormat("dd-MM-yy");
			date = ft.format(dNow);
			query = "Insert into ALERTS (CARD_NO,MSG_DATE,FAX_NO,EMAIL_ID,MOBILE_NO,MESSAGE,APPL, "
					+ "FETCH_STATUS,MAILFROM,MAILTO,MAILCC,MAILBCC,SUBJECT,APPCODE,AGENCY_NAME,DETAILS,"
					+ " TXN_TYPE,TXN_REF_NO,RETRY_COUNT,RESDTTM,SENT_STATUS,DELIVERY_STATUS,REQSTATUSDTTM, "
					+ "TEMPLATE_ID,UNIQUE_ID,INBOUND_MESSAGE_ID,REQDTTM,IN_MESSAGE,OUT_MESSAGE) values"
					+ " (null,to_date('" + date + "','DD-MM-RR'),null,null," + msisdn
					+ ",null,'SMS','S',null,null,null,null,null,null,null,'In Progress',null,'" + reference
					+ "',0,to_date('" + date + "','DD-MM-RR'),null,null,null,'" + templateID + "',null,null,null,null,'"
					+ keys_value + "')";

			ps3 = connection.prepareStatement(query);

			ps3.executeUpdate();
			connection.commit();
			logger.debug("|insertSMS| Successfully inserted into alerts table...");
		} catch (Exception e) {
			e.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
				logger.error("|insertSMS| Exception at insertSMS, rolling back .....", e1);
			}
			logger.error("|insertSMS| Exception in insertSMS.....", e);
		} finally {
			query = null;
			rnd = null;
			reference = null;
			dNow = null;
			ft = null;
			date = null;
			closePreparedStatement(ps3);
			closeConnection(connection);
		}

	}

	public JSONObject LogInviteFriend(JSONObject object) {
		JSONObject responseJSON = null;
		String message = "";
		String sql = "{call appservices.logInviteFriend(?,?,?,?,?)}";
		CallableStatement cstmt = null;
		Connection connection = null;

		Date today = null;
		try {
			responseJSON = new JSONObject();
			today = new Date();
			logger.debug("|LogInviteFriend| Inside LogInviteFriend....");
			connection = ConnectionHelper.getConnection();
			cstmt = connection.prepareCall(sql);
			cstmt.setString(1, object.getString("guestName"));
			cstmt.setString(2, object.getString("guestMsisdn"));
			cstmt.setString(3, object.getString(CoreConstants.REQUEST_KEY_MSISDN));

			cstmt.setTimestamp(4, new java.sql.Timestamp(today.getTime()));
			cstmt.registerOutParameter(5, Types.VARCHAR);
			cstmt.executeQuery();
			message = cstmt.getString(5);

			logger.debug("|LogInviteFriend| Log Invite Friend message is [" + message + "]");
			responseJSON.put(CoreConstants.RESPONSE_KEY_MESSAGE, message);

		} catch (SQLException sqle) {
			sqle.printStackTrace();
			logger.error("|LogInviteFriend| SQLException in LogInviteFriend.....", sqle);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|LogInviteFriend| Exception in LogInviteFriend.....", e);

		} finally {
			today = null;
			message = null;
			sql = null;
			closeCallableStatement(cstmt);
			closeConnection(connection);
		}
		return responseJSON;
	}

	/**
	 * 
	 * @return Json object
	 */
	public JSONObject getProducts() {
		JSONObject responseJSON = null;
		Connection connection = null;
		JSONObject json = null;
		ResultSet rs = null;
		JSONArray details = null;
		CallableStatement cstmt = null;

		try {
			logger.debug("|getProducts| Inside Get Products.");
			details = new JSONArray();
			responseJSON = new JSONObject();
			connection = ConnectionHelper.getConnection();
			cstmt = connection.prepareCall(Queries.GET_PRODUCTS);

			cstmt.registerOutParameter(1, Types.VARCHAR);
			cstmt.registerOutParameter(2, OracleTypes.CURSOR);
			cstmt.executeQuery();

			rs = (ResultSet) cstmt.getObject(2);

			int count = 0;
			while (rs.next()) {
				json = new JSONObject();

				json.put("DESCRIPTION", rs.getString(1));
				json.put("PRODUCTID", rs.getString(2));
				details.put(json);
				json = null;
				count++;
			}

			if (count < 1) {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");

			} else {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "1");

			}

			rs.close();
			responseJSON.put("proddetails", details);
			logger.debug("|getProducts| successfully executed.");
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			logger.error("|getProducts| SQLException in Get Products.....", sqle);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|getProducts| Exception in Get Products .....", e);
		} finally {
			closeResultSet(rs);
			closeCallableStatement(cstmt);
			closeConnection(connection);

			json = null;
			details = null;
		}
		return responseJSON;
	}

	/**
	 * 
	 * @return Json object
	 */
	public JSONObject getBanksSearch(String searchstring) {
		JSONObject responseJSON = null;
//		String sql = "SELECT DISTINCT (SUBSTR(bk.BRANCHSORTCODE,0,2)) code,SUBSTR(bk.BANKNAME,0,INSTR(bk.BANKNAME,'-')-1) bname "
//				+ "FROM BANKS bk  where bk.BANKNAME IS NOT NULL AND SUBSTR(bk.BANKNAME,0,1)  in " + searchstring
//				+ "  ORDER BY BNAME";
		
		
		String sql = "select banksortcode as code, bankname as bname from MOB_KITS_BANKS where SUBSTR(BANKNAME,0,1) in "+searchstring+" and ACTIVE='1' order by bname";
		Connection connection = null;
		PreparedStatement pstmt = null;
		JSONObject json = null;
		ResultSet rs = null;
		JSONArray details = null;

		try {
			logger.debug("|getBanks| Inside Get Banks.");
			responseJSON = new JSONObject();
			details = new JSONArray();
			connection = ConnectionHelper.getConnection();
			pstmt = connection.prepareStatement(sql);

			rs = pstmt.executeQuery();

			responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");

			int count = 0;
			while (rs.next()) {
				json = new JSONObject();
				json.put("CODE", rs.getString(1));
				json.put("BNAME", rs.getString(2));
				details.put(json);
				json = null;
				count++;
			}

			if (count < 1) {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");
			} else {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "1");
			}

			rs.close();
			responseJSON.put("banks", details);
			logger.debug("|getBanks| successfully executed.");
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			logger.error("|getBanks| SQLException in Get Banks.....", sqle);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|getBanks| Exception in Get Banks .....", e);
		} finally {
			closeResultSet(rs);
			closePreparedStatement(pstmt);
			closeConnection(connection);

			json = null;
			details = null;
		}
		return responseJSON;
	}

	/**
	 * 
	 * @param object
	 * @return
	 */
	public JSONObject checkProfile(JSONObject object) {
		JSONObject responseJSON = null;

		CallableStatement cstmt = null;
		Connection connection = null;
		JSONObject json = null;
		ResultSet rs = null;
		JSONArray details = null;
		try {
			logger.debug("|checkProfile| Inside Check Profile.");
			responseJSON = new JSONObject();
			details = new JSONArray();
			connection = ConnectionHelper.getConnection();
			cstmt = connection.prepareCall(Queries.GET_MB_PROFILE);
			String msisdnpre = object.getString(CoreConstants.REQUEST_KEY_MSISDN);
			msisdnpre = msisdnpre.substring(3, msisdnpre.length());

			cstmt.setString(1, msisdnpre);
			cstmt.registerOutParameter(2, Types.VARCHAR);
			cstmt.registerOutParameter(3, OracleTypes.CURSOR);
			cstmt.executeQuery();

			rs = (ResultSet) cstmt.getObject(3);
			responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");

			int count = 0;
			while (rs.next()) {
				json = new JSONObject();

				json.put("custid", rs.getString(1));
				json.put("custcode", rs.getString(2));
				json.put("firstname", rs.getString(3));
				json.put("middlename", rs.getString(4));
				json.put("lastname", rs.getString(5));
				json.put("pin", rs.getString(6));
				json.put("pinretries", rs.getInt(7));
				json.put("pinstatus", rs.getInt(8));
				json.put("acctno", rs.getString(9));
				json.put("acctalias", rs.getString(10));
				json.put("producttype", rs.getString(11));
				json.put("institute", rs.getString(12));
				json.put("masterstatus", rs.getString(13));
				json.put("accountstatus", rs.getString(14));
				json.put("operator", rs.getString(15));
				json.put("docid", rs.getString(16));
				details.put(json);
				json = null;
				count++;
			}

			if (count < 1) {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");

			} else {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "1");

			}

			rs.close();
			responseJSON.put("profdetails", details);
			logger.debug("|checkProfile| Successfully executed check profile..");
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			logger.error("|checkProfile| SQLException in check profile.....", sqle);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|checkProfile| Exception in check profile.....", e);
		} finally {
			closeResultSet(rs);
			closeCallableStatement(cstmt);
			closeConnection(connection);
			json = null;
			details = null;

		}
		return responseJSON;
	}

	public JSONObject getCards(String acctno) {
		JSONObject responseJSON = null;

		CallableStatement cstmt = null;
		Connection connection = null;
		JSONObject json = null;
		ResultSet rs = null;
		JSONArray details = null;
		try {
			responseJSON = new JSONObject();
			details = new JSONArray();
			connection = ConnectionHelper.getConnection();
			cstmt = connection.prepareCall(Queries.GET_CARDS);

			cstmt.setString(1, acctno);
			cstmt.registerOutParameter(2, Types.VARCHAR);
			cstmt.registerOutParameter(3, OracleTypes.CURSOR);
			cstmt.executeQuery();

			rs = (ResultSet) cstmt.getObject(3);
			responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");

			int count = 0;

			while (rs.next()) {
				json = new JSONObject();

				json.put("pan", rs.getString(1));
				json.put("cardtype", rs.getString(2));
				json.put("limit", rs.getString(3));
				json.put("balance", rs.getString(4));
				json.put("cdstatus", rs.getString(5));
				json.put("cantopup", rs.getString(6));

				details.put(json);
				json = null;
				count++;
			}

			if (count < 1) {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");

			} else {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "1");

			}

			rs.close();
			responseJSON.put("carddetails", details);
			logger.debug("|getCards| Successfully executed get cards..");
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			logger.error("|getCards| SQLException in get cards.....", sqle);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|getCards| Exception in get cards.....", e);
		} finally {
			closeResultSet(rs);
			closeCallableStatement(cstmt);
			closeConnection(connection);
			json = null;
			details = null;

		}
		return responseJSON;
	}
	
	

	public JSONObject checkProfileAgency(JSONObject object) {
		JSONObject responseJSON = null;
		CallableStatement cstmt = null;
		Connection connection = null;
		JSONObject json = null;
		ResultSet rs = null;
		JSONArray details = null;
		try {
			logger.debug("|checkProfileAgency| Inside Check Profile checkProfileAgency.");
			responseJSON = new JSONObject();
			details = new JSONArray();
			connection = ConnectionHelper.getConnection();
			cstmt = connection.prepareCall(Queries.GET_AB_PROFILE);
			String msisdnpre = object.getString(CoreConstants.REQUEST_KEY_MSISDN);
			msisdnpre = msisdnpre.substring(3, msisdnpre.length());

			cstmt.setString(1, msisdnpre);
			cstmt.registerOutParameter(2, Types.VARCHAR);
			cstmt.registerOutParameter(3, OracleTypes.CURSOR);
			cstmt.executeQuery();

			rs = (ResultSet) cstmt.getObject(3);
			responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");

			int count = 0;
			while (rs.next()) {
				json = new JSONObject();
				json.put("merchantid", rs.getString(1));
				json.put("accountnumber", rs.getString(2));
				json.put("usertype", rs.getString(3));
				json.put("username", rs.getString(4));
				json.put("password", rs.getString(5));
				json.put("loginid", rs.getString(6));
				
				details.put(json);
				json = null;
				count++;
			}

			if (count < 1) {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "0");

			} else {
				responseJSON.put(CoreConstants.RESPONSE_KEY_STATUS, "1");

			}

			rs.close();
			responseJSON.put("profdetails", details);
			logger.debug("|checkProfileAgency| Successfully executed Check Profile checkProfileAgency.");
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			logger.error("|checkProfileAgency| SQLException in check profile checkProfileAgency.....", sqle);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|checkProfileAgency| Exception in check profile checkProfileAgency.....", e);
		} finally {
			closeResultSet(rs);
			closeCallableStatement(cstmt);
			closeConnection(connection);
			json = null;
			details = null;
		}
		return responseJSON;
	}
	
	

	public Hashtable<String, String> getSessionOrange(JSONObject sessionparams) {

		Connection connection = null;
		ResultSet rs = null;
		Hashtable<String, String> sessdata = null;
		CallableStatement cstmt = null;
		try {
			logger.debug("|getSessionOrange| Inside GetSessionOrange.");
			sessdata = new Hashtable<String, String>();
			sessdata.put("obtained", "0");

			connection = ConnectionHelper.getConnection();
			cstmt = connection.prepareCall(Queries.GET_SESSION_ORANGE);

			cstmt.setString(1, sessionparams.getString(CoreConstants.REQUEST_KEY_MSISDN));
			cstmt.setString(2, sessionparams.getString(CoreConstants.REQUEST_KEY_MNOID));
			cstmt.registerOutParameter(3, Types.VARCHAR);
			cstmt.registerOutParameter(4, OracleTypes.CURSOR);

			cstmt.executeQuery();

			rs = (ResultSet) cstmt.getObject(4);

			while (rs.next()) {
				if (rs.getString("SESSION_STRING") != null) {
					sessdata.put("obtained", "1");
					sessdata.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, rs.getString("SESSION_STRING"));
					sessdata.put("pkID", rs.getString("ID"));
					sessdata.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, rs.getString(CoreConstants.RESPONSE_KEY_NEXTPAGE));
					sessdata.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, rs.getString(CoreConstants.RESPONSE_KEY_NEXTSERVICE));
					sessdata.put(CoreConstants.REQUEST_KEY_SESSIONID, rs.getString(CoreConstants.REQUEST_KEY_SESSIONID));
					break;

				}

			}
			logger.debug("|checkProfileNa3| Successfully executed GetSessionOrange.");
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|getSessionOrange| Exception in get session orange.....", e);
		} finally {
			closeResultSet(rs);
			closeCallableStatement(cstmt);
			closeConnection(connection);
		}

		return sessdata;
	}

	public Hashtable<String, String> getSchoolDetails(String schoolcode) {

		Connection connection = null;
		ResultSet rs = null;
		Hashtable<String, String> sessdata = null;
		CallableStatement cstmt = null;
		try {
			logger.debug("|getSchoolDetails| Inside get school details.");
			sessdata = new Hashtable<String, String>();
			sessdata.put("obtained", "0");

			connection = ConnectionHelper.getConnection();
			cstmt = connection.prepareCall(Queries.GET_SCHOOL_DETAILS);

			cstmt.setString(1, schoolcode);
			cstmt.registerOutParameter(2, Types.VARCHAR);
			cstmt.registerOutParameter(3, OracleTypes.CURSOR);

			cstmt.executeQuery();

			rs = (ResultSet) cstmt.getObject(3);

			while (rs.next()) {

				sessdata.put("obtained", "1");
				sessdata.put("data", rs.getString("DESCRIPTION") + "!" + rs.getString("BFUB_CREDIT_ACCT"));

				break;

			}
			logger.debug("|getSchoolDetails| successfully got the schools.");
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|getSchoolDetails| Exception in get school details.....", e);
		} finally {
			closeResultSet(rs);
			closeCallableStatement(cstmt);
			closeConnection(connection);
		}

		return sessdata;
	}

	public Hashtable<String, String> getSession(JSONObject sessionparams) {

		Connection connection = null;
		ResultSet rs = null;
		Hashtable<String, String> sessdata = null;
		CallableStatement cstmt = null;
		try {
			logger.debug("|sessionUpdate| Inside Session Update.");
			sessdata = new Hashtable<String, String>();
			sessdata.put("obtained", "0");

			connection = ConnectionHelper.getConnection();
			cstmt = connection.prepareCall(Queries.GET_SESSION);

			cstmt.setString(1, sessionparams.getString(CoreConstants.REQUEST_KEY_MSISDN));
			cstmt.setString(2, sessionparams.getString(CoreConstants.REQUEST_KEY_SESSIONID));
			cstmt.setString(3, sessionparams.getString(CoreConstants.REQUEST_KEY_MNOID));
			cstmt.registerOutParameter(4, Types.VARCHAR);
			cstmt.registerOutParameter(5, OracleTypes.CURSOR);

			cstmt.executeQuery();

			rs = (ResultSet) cstmt.getObject(5);

			while (rs.next()) {
				if (rs.getString("SESSION_STRING") != null) {
					sessdata.put("obtained", "1");
					sessdata.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, rs.getString("SESSION_STRING"));
					sessdata.put("pkID", rs.getString("ID"));
					sessdata.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, rs.getString(CoreConstants.RESPONSE_KEY_NEXTPAGE));
					sessdata.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, rs.getString(CoreConstants.RESPONSE_KEY_NEXTSERVICE));
					break;

				}

			}

			logger.debug("|sessionUpdate| Inside Session Update.");
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|sessionUpdate| Exception occured..", e);
		} finally {
			closeResultSet(rs);
			closeCallableStatement(cstmt);
			closeConnection(connection);
		}

		return sessdata;
	}

	public void sessionUpdate(String msisdn, String sessionID, String sessionstring, String status, String nextpage,String nextservice) {

		Connection connection = null;
		CallableStatement cstmt = null;

		try {
			logger.debug("|sessionUpdate| Inside Session Update.");
			connection = ConnectionHelper.getConnection();

			cstmt = connection.prepareCall(Queries.UPDATE_SESSION);
			cstmt.setString(1, nextpage);
			cstmt.setString(2, nextservice);
			cstmt.setString(3, status);
			cstmt.setString(4, sessionstring);
			cstmt.setString(5, sessionID);
			cstmt.setString(6, msisdn);
			cstmt.registerOutParameter(7, Types.VARCHAR);
			cstmt.registerOutParameter(8, OracleTypes.CURSOR);
			cstmt.executeUpdate();
			logger.debug("|sessionUpdate| Successfully executed.");
		} catch (SQLIntegrityConstraintViolationException ex) {
			ex.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			logger.error("|sessionUpdate| SqlException occured..", ex);
		} catch (Exception e) {
			e.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			logger.error("|sessionUpdate| Exception occured..", e);
		} finally {
			closeCallableStatement(cstmt);
			closeConnection(connection);
		}

	}

	public void pinStatusUpdate(String customerid, String pinhash, int status, boolean isNa3) {
		Connection connection = null;
		CallableStatement cstmt = null;

		try {
			logger.debug("|pinStatusUpdate| Inside pinStatusUpdate...");
			connection = ConnectionHelper.getConnection();

			if (isNa3) {
				cstmt = connection.prepareCall(Queries.UPDATE_NA3_PIN);
			} else {
				cstmt = connection.prepareCall(Queries.UPDATE_MB_PIN);
			}
			cstmt.setString(1, pinhash);

			cstmt.setInt(2, status);
			cstmt.setString(3, customerid);
			cstmt.registerOutParameter(4, Types.VARCHAR);
			cstmt.registerOutParameter(5, OracleTypes.CURSOR);
			cstmt.executeUpdate();
			logger.debug("|pinStatusUpdate| Successfully executed query.");
		} catch (SQLIntegrityConstraintViolationException ex) {
			ex.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			logger.error("|pinStatusUpdate| SqlException occured..", ex);
		} catch (Exception e) {
			e.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {

				e1.printStackTrace();
			}
			logger.error("|pinStatusUpdate| Exception occured..", e);
		} finally {
			closeCallableStatement(cstmt);
			closeConnection(connection);
		}

	}

	public String verifyPrePosting(String msisdn, String accNo) {

		Connection connection = null;
		CallableStatement cstmt = null;
		try {
			logger.debug("|verifyPrePosting| Inside verifyPrePosting.....");
			connection = ConnectionHelper.getConnection();
			cstmt = connection.prepareCall(Queries.VERIFY_PRE_POSTING);
			cstmt.setString(1, accNo);
			cstmt.setString(2, msisdn.substring(3, msisdn.length()));

			cstmt.registerOutParameter(3, Types.VARCHAR);
			cstmt.registerOutParameter(4, Types.VARCHAR);
			cstmt.executeUpdate();
			logger.debug("|verifyPrePosting| Successfully executed the block.....Returning:" + cstmt.getString(4));

			return cstmt.getString(4);
		} catch (SQLIntegrityConstraintViolationException ex) {
			ex.printStackTrace();
			logger.error("|verifyPrePosting| SqlIntegrity Exception occured..", ex);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|verifyPrePosting| Exception occured..", e);
		} finally {
			closeCallableStatement(cstmt);
			closeConnection(connection);
		}

		return null;
	}

	public Hashtable<String, String> sessionInsert(JSONObject sessionparams) {

		Connection connection = null;
		CallableStatement cstmt = null;
		Hashtable<Object, Object> toreturn = null;
		try {
			logger.debug("|sessionInsert| Inside sessionInsert.....");
			toreturn = new Hashtable<Object, Object>();
			long pk = getPrimaryKey();
			toreturn.put("insertID", pk);
			connection = ConnectionHelper.getConnection();
			cstmt = connection.prepareCall(Queries.CREATE_SESSION);
			cstmt.setLong(1, pk);
			cstmt.setString(2, sessionparams.getString(CoreConstants.REQUEST_KEY_MSISDN));
			cstmt.setString(3, sessionparams.getString(CoreConstants.REQUEST_KEY_SESSIONID));
			cstmt.setString(4, sessionparams.getString(CoreConstants.REQUEST_KEY_MNOID));
			cstmt.registerOutParameter(5, Types.VARCHAR);
			cstmt.registerOutParameter(6, OracleTypes.CURSOR);
			cstmt.executeUpdate();
			logger.debug("|sessionInsert| Successfully executed the block.....");
		} catch (SQLIntegrityConstraintViolationException ex) {
			ex.printStackTrace();
			logger.error("|sessionInsert| SqlIntegrity Exception occured..", ex);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("|sessionInsert| Exception occured..", e);
		} finally {
			closeCallableStatement(cstmt);
			closeConnection(connection);
		}

		return null;
	}

	public static java.sql.Timestamp oracleTimeStamp() {

		java.util.Date today = new java.util.Date();
		return new java.sql.Timestamp(today.getTime());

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

	public static String getYear(String inPattern) {
		SimpleDateFormat outformat = new SimpleDateFormat(inPattern);
		try {
			String year = outformat.format(new Date());

			return year;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return null;
	}

	public static java.sql.Date oracleDate() {

		java.util.Date today = new java.util.Date();
		return new java.sql.Date(today.getTime());

	}

	public void closeConnection(Connection con) {
		try {
			if (con != null) {
				con.close();
				con = null;
			}
		} catch (Exception e) {
			logger.error("|closeConnection| e :|" + e.getMessage() + "|");
		}
	}

	public void closeResultSet(ResultSet rs) {
		try {
			if (rs != null) {
				rs.close();
				rs = null;
				// logger.debug("|closeStatement| ResultSet Closed ... ");
			}
		} catch (Exception e) {
			logger.error("|closeResultSet| e :|" + e + "|");
		}
	}

	public void closeStatement(Statement stmt) {
		try {
			if (stmt != null) {
				stmt.close();
				stmt = null;
				// logger.debug("|closeStatement| Statement Closed. ");
			}
		} catch (Exception e) {
			logger.error("|closeStatement| e :|" + e.getMessage() + "|");
		}
	}

	public void closePreparedStatement(PreparedStatement pstmt) {
		try {
			if (pstmt != null) {
				pstmt.close();
				pstmt = null;
				// logger.debug("|closePreparedStatement| PreparedStatement
				// Closed. ");
			}
		} catch (Exception e) {
			logger.error("|closePreparedStatement| e :|" + e.getMessage() + "|");
		}
	}

	public void closeCallableStatement(CallableStatement callable) {
		try {
			if (callable != null) {
				callable.close();
				callable = null;
				// logger.debug("|closeCallableStatement| CallableStatement
				// Closed. ");
			}
		} catch (Exception e) {
			logger.error("|CallableStatement| e :|" + e.getMessage() + "|");
		}
	}
}
