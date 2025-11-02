package com.pscs.ussd.util;

public class Queries {
	public final static String GET_AB_PROFILE = "{call USSDUTILSPKG.getagencybankingprofile(?,?,?)}";
	public final static String GET_MB_PROFILE = "{call USSDUTILSPKG.getmobilebankingprofile(?,?,?)}";
	public final static String GET_SP_MAIN = "{call USSDUTILSPKG.getservicepackmain(?,?,?,?,?)}";
	public final static String GET_SP_CHILDREN = "{call USSDUTILSPKG.getservicepackchildren(?,?,?)}";
	public final static String GET_PRODUCTS = "{call USSDUTILSPKG.getOpenAccproducts(?,?)}";
	public final static String GET_SESSION = "{call USSDUTILSPKG.getsession(?,?,?,?,?)}";
	public final static String GET_SESSION_ORANGE = "{call USSDUTILSPKG.getSessionID(?,?,?,?)}";
	public final static String GET_SCHOOL_DETAILS = "{call USSDUTILSPKG.getschooldetails(?,?,?)}";
	public final static String GET_CARDS = "{call USSDUTILSPKG.getcards(?,?,?)}";
	public final static String GET_TOTAL_TRANLOG = "{call USSDUTILSPKG.getTranlogSum(?,?,?,?,?,?)}";
	public final static String VERIFY_PRE_POSTING = "{call USSDUTILSPKG.verifyPrePosting(?,?,?,?)}";

	public final static String CREATE_SESSION = "{call USSDUTILSPKG.createsession(?,?,?,?,?,?)}";
	public final static String UPDATE_SESSION = "{call USSDUTILSPKG.updatesession(?,?,?,?,?,?,?,?)}";
	public final static String UPDATE_MB_PIN = "{call USSDUTILSPKG.updatemobilebankingpin(?,?,?,?,?)}";
	public final static String UPDATE_NA3_PIN = "{call USSDUTILSPKG.updatena3pin(?,?,?,?,?)}";

}
