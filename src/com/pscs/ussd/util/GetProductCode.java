package com.pscs.ussd.util;

import java.util.HashMap;
import java.util.Map;

public class GetProductCode {

	public static String getPrdCodeNew(String input)
	{
		String prdcode="";
		HashMap map = new HashMap();
		map.put("1", "SA_017");
		map.put("2", "SA_020");
		map.put("3", "TDSS");
		prdcode=(String)map.get(input);
		return prdcode;
		
	}
	public static String getChannal(String intput)
	{
		String prdcode="";
		HashMap map = new HashMap();
		map.put("1", "ATM");
		map.put("2", "AGENT");
		prdcode=(String)map.get(intput);
		return prdcode;
		
	}
	public static String getselforthirdparty(String intput)
	{
		String prdcode="";
		HashMap map = new HashMap();
		map.put("1", "SELF");
		map.put("2", "THIRDPARTY");
		prdcode=(String)map.get(intput);
		return prdcode;
		
	}
	
	public static String getPurchageType(String intput)
	{
		String prdcode="";
		HashMap map = new HashMap();
		map.put("1", "UTME");
		map.put("2", "DE");
		prdcode=(String)map.get(intput);
		return prdcode;
		
	}
	
	public static void main(String args[])
	{
		GetProductCode g=new GetProductCode();
		System.out.println(g.getPrdCodeNew("3"));
	}
}
