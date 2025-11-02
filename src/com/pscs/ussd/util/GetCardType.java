package com.pscs.ussd.util;

import java.util.HashMap;

public class GetCardType {

	public static String getcard(String intput)
	{
		String prdcode="";
		HashMap map = new HashMap();
		map.put("1", "MasterCard");
		map.put("2", "Verve Card");
		map.put("3", "Visa Card");
		prdcode=(String)map.get(intput);
		return prdcode;
		
	}
}
