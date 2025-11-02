package com.pscs.ussd.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Hashtable;

import org.apache.log4j.Logger;

import com.pscs.moneyx.util.ConnectionHelper;
import com.pscs.ussd.util.CoreConstants;

public class cache_functions {
	private static Logger logger = Logger.getLogger(cache_functions.class);

	public static Hashtable<String, String> getPrompts() {

		String sql = "SELECT TPL_NAME,TPL_MSG FROM MOB_SERVICE_RESPONSE_TEMPLATES";
		Connection connection = null;
		Hashtable<String, String> resp = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			resp = new Hashtable<String, String>();
			connection = ConnectionHelper.getConnection();
			ps = connection.prepareStatement(sql);

			//ps.setInt(1, 1);// active template
			rs = ps.executeQuery();
			if (rs != null) {
				resp.put(CoreConstants.RESPONSE_KEY_STATUS, "0");

				if (rs.isBeforeFirst() && rs.isAfterLast()) {
					resp.put(CoreConstants.RESPONSE_KEY_STATUS, "0");
				} else {
					resp.put(CoreConstants.RESPONSE_KEY_STATUS, "1");
					while (rs.next()) {
						resp.put(rs.getString("TPL_NAME"),
								rs.getString("TPL_MSG"));
					}
					logger.debug("Successfully loaded templates");
				}
			} else {
				resp.put(CoreConstants.RESPONSE_KEY_STATUS, "0");

			}

		} catch (Exception e) {
			resp.put(CoreConstants.RESPONSE_KEY_STATUS, "0");
			logger.error("Exception occured inside cache function..", e);
		} finally {
			sql = null;
			try {
				if (rs != null) {
					rs.close();
					rs = null;
				}
				if (ps != null) {
					ps.close();
					ps = null;
				}
				if (connection != null) {
					connection.close();
					connection = null;
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		return resp;

	}
}
