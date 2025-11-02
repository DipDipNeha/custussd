package com.pscs.ussd.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.apache.log4j.Logger;

import com.pscs.moneyx.util.ConnectionHelper;


public class CampaignNoteDao {

	private static Logger logger = Logger.getLogger(CampaignNoteDao.class);
	
	public static  String getcampNote(String userid) 
	{
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String assTempType ="";
		String campNote="";
		StringBuffer data = new StringBuffer();

		try {
			
			conn = ConnectionHelper.getConnection();
			String Query = "select distinct ASS_TEMP_TYPE from CAMP_ASSIGN where trunc(sysdate) "
					+ "between to_date(FROMTIME,'dd/mm/yyyy')  and  to_date(TOTIME,'dd/mm/yyyy')  and CHANNEL in ('ALL','USSD') AND STATUS='A'";
			
			logger.info("Get Camp Note Query ["+Query+"]");
			logger.info("User Name ["+userid+"]");

			pstmt = conn.prepareStatement(Query);
			rs = pstmt.executeQuery();

			while(rs.next()) 
			{
				assTempType = rs.getString(1);
				System.out.println("assTempType|"+assTempType);
				data.append( getcampNoteByTempType( userid, assTempType )) ;
				//System.out.println("assTempType|"+assTempType+"|data|"+data.toString());
			}
			
			logger.info("userid|"+userid+"|assTempType|"+assTempType);
			
			//if(!"NA".equals(assTempType))
				campNote = data.toString();
			
			logger.info("userid|"+userid+"|assTempType|"+assTempType);
			
			
		} catch (SQLException  ex) {

			ex.printStackTrace();
		}
		finally
		{
			ConnectionHelper.closeResultSet(rs);
			ConnectionHelper.closeStatement(pstmt);
			ConnectionHelper.closeConnection(conn);
		}
		
		return campNote;

	}
	
	public static  String getcampNoteByTempType	(String userid , String assTempType) 
	{
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String campNote="";

		try {
			conn = ConnectionHelper.getConnection();
			String Query = "";
			
			String template="",firstName="";
			
			if("Customer ID".equals(assTempType))
			{
				
				Query ="select CTM.TEMPLATE,CTM.TEMPLATE_ID,MCM.FIRST_NAME,to_date(CA.FROMTIME,'dd/mm/yyyy'),MCI.MOBILE_NUMBER,MCM.CUSTOMER_CODE"
						+ " from CAMP_ASSIGN CA,CAMP_TEMPLATE_MASTER CTM,MOB_CUSTOMER_MASTER MCM,MOB_CONTACT_INFO MCI "
						+ " where MCM.id=MCI.CUST_ID  AND MCM.CUSTOMER_CODE=CA.ASS_TEMP_VAL  AND CA.TEMP_NAME=CTM.TEMPLATE_ID "
						+ " AND MCI.MOBILE_NUMBER=? AND trunc(sysdate) between to_date(CA.FROMTIME,'dd/mm/yyyy') "
						+ " and  to_date(CA.TOTIME,'dd/mm/yyyy') and CA.CHANNEL in ('ALL','USSD') AND CA.STATUS='A'";
				
			}else if("Product Name".equals(assTempType))
			{
				
				Query ="select CTM.TEMPLATE,CTM.TEMPLATE_ID,MCM.FIRST_NAME,to_date(CA.FROMTIME,'dd/mm/yyyy'),MCI.MOBILE_NUMBER,MCM.CUSTOMER_CODE "
						+ " from CAMP_ASSIGN CA,CAMP_TEMPLATE_MASTER CTM,MOB_CUSTOMER_MASTER MCM,MOB_CONTACT_INFO MCI "
						+ " where MCM.id=MCI.CUST_ID  AND MCM.M_PRD_CODE=CA.ASS_TEMP_VAL  AND CA.TEMP_NAME=CTM.TEMPLATE_ID "
						+ " AND MCI.MOBILE_NUMBER=? AND trunc(sysdate) between to_date(CA.FROMTIME,'dd/mm/yyyy')  and  to_date(CA.TOTIME,'dd/mm/yyyy') and CA.CHANNEL in ('ALL','USSD') AND CA.STATUS='A'";
				
			}else if("Mobile Number".equals(assTempType))
			{
				
				Query ="select CTM.TEMPLATE,CTM.TEMPLATE_ID,MCM.FIRST_NAME,to_date(CA.FROMTIME,'dd/mm/yyyy'),MCI.MOBILE_NUMBER,MCM.CUSTOMER_CODE from CAMP_ASSIGN CA,CAMP_TEMPLATE_MASTER CTM,MOB_CUSTOMER_MASTER MCM,MOB_CONTACT_INFO MCI  "
						+ " where MCM.id=MCI.CUST_ID  AND MCI.MOBILE_NUMBER='234'||CA.ASS_TEMP_VAL  AND CA.TEMP_NAME=CTM.TEMPLATE_ID "
						+ " AND MCI.MOBILE_NUMBER=?  AND trunc(sysdate) between to_date(CA.FROMTIME,'dd/mm/yyyy')  and  to_date(CA.TOTIME,'dd/mm/yyyy') and CA.CHANNEL in ('ALL','USSD') AND CA.STATUS='A'";
				
			}
			
			logger.info("getcampNoteByTempType Query ["+Query+"]");
			logger.info("User Name ["+userid+"] assTempType ["+assTempType+"]");

			pstmt = conn.prepareStatement(Query);
			pstmt.setString(1, userid);
			rs = pstmt.executeQuery();

			if(rs.next()) 
			{
				
				template = rs.getString(1);
				firstName = rs.getString(3);
				//campNote = template.replace("$CUSTOMER_NAME$", firstName).split(" ")[0];
				campNote = template.replace("$CUSTOMER_NAME$", getfname(firstName));
				//System.out.println(campNote);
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
		
		return campNote;

	}
	
	public static void main(String[] args) {
		
		try{
			
			System.out.println("Hi program");
			System.out.println(getcampNote("2348028512049"));//2348028512049
			
			//String message=getcampNote("2348028512049");
			//System.out.println(message);
			System.out.println("bye program");
			
			/*String str = "HAPPY ESTHER $CUSTOMER_NAME$";
			str ="Hi $CUSTOMER_NAME$, Happy Vinayaka chaviti";
			String firstname = " sravanb";
			System.out.println(str.replace("$CUSTOMER_NAME$", firstname));*/
			
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			
		}
	}
	
	public static String getfname(String name)
	   {
	    String fname="";
	    if(name != null && name.trim().length()>0)
	    {
	     name = name.trim();
	     if(name.indexOf(" ")>0)
	     {
	      fname=name.split(" ")[0];
	     }
	     else
	     {
	      fname= name;
	     }
	     fname= fname.toLowerCase();
	     fname= fname.substring(0, 1).toUpperCase()+fname.substring(1);
	    }
	    return fname;
	   }
}
