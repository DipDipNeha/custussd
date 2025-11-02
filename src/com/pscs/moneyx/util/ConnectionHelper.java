package com.pscs.moneyx.util;


import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ResourceBundle;

public class ConnectionHelper {
	
	public static ResourceBundle dbConfig = ResourceBundle.getBundle("dbConfig");
	public static String DBTYPE=dbConfig.getString("DBTYPE").trim();
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {

		Connection con = getConnection();

		System.out.println("Connection established: " + (con != null));
		try {
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM users");
			while (rs.next()) {
				System.out.println(rs.getString("username"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static Connection getConnection()  {
		Connection con = null;
		
		try {
			if(DBTYPE.equals("MYSQL")) {
			String url = "jdbc:mysql://" + dbConfig.getString("host") + ":" + dbConfig.getString("port") + "/"
					+ dbConfig.getString("db") + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
			// Load MySQL driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection(url, dbConfig.getString("user"), dbConfig.getString("pass"));
			}
			else if(DBTYPE.equals("POSTGRESS")) {
				String url = "jdbc:postgresql://" + dbConfig.getString("host") + ":" + dbConfig.getString("port") + "/"
						+ dbConfig.getString("db");
				Class.forName("org.postgresql.Driver");
				con = DriverManager.getConnection(url, dbConfig.getString("user"), dbConfig.getString("pass"));
				
			}else {
				//Oracle 
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}

	public static Connection connectPostgres() {
		String url = "jdbc:postgresql://" + dbConfig.getString("host") + ":" + dbConfig.getString("port") + "/"
				+ dbConfig.getString("db");
		Connection con = null;
		try {
			Class.forName("org.postgresql.Driver");
			con = DriverManager.getConnection(url, dbConfig.getString("user"), dbConfig.getString("pass"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}
	
	public static void closeConnection(Connection con) {
        try {
            if(con != null && !con.isClosed()) {
                con.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	public static void closeStatement(Statement stmt) {
		try {
			if (stmt != null && !stmt.isClosed()) {
				stmt.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void closeResultSet(ResultSet rs) {
		try {
			if (rs != null && !rs.isClosed()) {
				rs.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void closePreparedStatement(PreparedStatement pstm) {
		try {
			if (pstm != null) {
			pstm.close(); 
			pstm = null; 
			}		 }
		  catch (Exception e) { e.printStackTrace(); 
		 }
	}
	public static void closeCallableStatement(CallableStatement callable) {
		try {
			if (callable != null) {
				callable.close();
				callable = null;
				// logger.debug("|closeCallableStatement| CallableStatement
				// Closed. ");
			}
		} catch (Exception e) {
			e.printStackTrace();;
		}
	}
	/*
	 * private static BoneCP connectionPool = null;
	 * 
	 * static { setupDataSource(); }
	 * 
	 * private static void setupDataSource() {
	 * 
	 * BoneCPConfig config = null; InputStream stream = null; try { // Loading JDBC
	 * Driver into the class. Class.forName("oracle.jdbc.driver.OracleDriver");
	 * 
	 * // loader = Thread.currentThread().getContextClassLoader(); stream =
	 * ConnectionHelper.class
	 * .getResourceAsStream("/configs/bone-cp-db-config.xml");
	 * 
	 * // setup the connection pool config = new BoneCPConfig(stream, "");
	 * config.setUser(new DBDesEncryption().decrypt(config.getUser()));
	 * config.setPassword(new DBDesEncryption().decrypt(config.getPassword()));
	 * 
	 * connectionPool = new BoneCP(config); // setup the connection pool
	 * 
	 * 
	 * setConnectionPool(connectionPool); } catch (SQLException e) {
	 * e.printStackTrace(); } catch (Exception e) { e.printStackTrace(); } finally {
	 * 
	 * try { config = null; if (stream != null) { stream.close(); } } catch
	 * (IOException e) { e.printStackTrace(); } } }
	 * 
	 * public static void shutdownConnPool() { BoneCP connectionPool = null; try {
	 * connectionPool = ConnectionHelper.getConnectionPool(); if (connectionPool !=
	 * null) { connectionPool.close(); connectionPool.shutdown(); // this method
	 * must be called only // once when the application stops. // you don't need to
	 * call it every time when you get a // connection from the Connection Pool } }
	 * catch (Exception e) { e.printStackTrace(); } }
	 * 
	 * public static Connection getConnection() throws SQLException {
	 * 
	 * Connection conn = null; try { conn = getConnectionPool().getConnection(); //
	 * will get a thread-safe connection from the BoneCP connection // pool. //
	 * synchronization of the method will be done inside BoneCP source // //
	 * logger.info(" |ConnectionHelper| Total Created Connections [" // +
	 * getConnectionPool().getTotalCreatedConnections() + "]"); //
	 * logger.info(" |ConnectionHelper| Total Free    Connections [" // +
	 * getConnectionPool().getTotalFree() + "]"); //
	 * logger.info(" |ConnectionHelper| Total Leased  Connections [" // +
	 * getConnectionPool().getTotalLeased() + "]"); // //
	 * logger.info(" |ConnectionHelper| Total Statements  Executed [" // +
	 * getConnectionPool().getStatistics() // .getStatementsExecuted() + "]"); // //
	 * logger.info(" |ConnectionHelper| Total Statements  Prepared [" // +
	 * getConnectionPool().getStatistics() // .getStatementsPrepared() + "]");
	 * 
	 * } catch (Exception e) { conn = null; e.printStackTrace(); } return conn; }
	 * 
	 * public static BoneCP getConnectionPool() { return connectionPool; }
	 * 
	 * public static void setConnectionPool(BoneCP connectionPool) {
	 * ConnectionHelper.connectionPool = connectionPool; }
	 * 
	 * 
	 * public static void closePool() {
	 * 
	 * connectionPool.close(); connectionPool.shutdown();
	 * 
	 * } public static void main(String[] args) throws SQLException {
	 * 
	 * Connection connection = ConnectionHelper.getConnection(); PreparedStatement
	 * stmt = connection .prepareStatement("select 1+1 from dual"); ResultSet rs =
	 * stmt.executeQuery();
	 * 
	 * while(rs.next()) { //System.out.println(rs.getInt(1)); }
	 * connectionPool.close(); connectionPool.shutdown(); } public static void
	 * closeResultSet(ResultSet rs) { try { if (rs != null) { rs.close(); rs = null;
	 * // logger.debug("|closeStatement| ResultSet Closed ... "); } } catch
	 * (Exception e) { e.printStackTrace(); } }
	 * 
	 * public static void closeStatement(Statement stmt) { try { if (stmt != null) {
	 * stmt.close(); stmt = null; //
	 * logger.debug("|closeStatement| Statement Closed. "); } } catch (Exception e)
	 * { e.printStackTrace(); } }
	 * 
	 * public static void closePreparedStatement(PreparedStatement pstmt) { try { if
	 * (pstmt != null) { pstmt.close(); pstmt = null; //
	 * logger.debug("|closePreparedStatement| PreparedStatement // Closed. "); } }
	 * catch (Exception e) { e.printStackTrace(); } }
	 * 
	 * public static void closeCallableStatement(CallableStatement callable) { try {
	 * if (callable != null) { callable.close(); callable = null; //
	 * logger.debug("|closeCallableStatement| CallableStatement // Closed. "); } }
	 * catch (Exception e) { e.printStackTrace();; } } public static void
	 * closeConnection(Connection con) { try { if (con != null) { con.close(); con =
	 * null; } } catch (Exception e) { e.printStackTrace(); } }
	 */
}



