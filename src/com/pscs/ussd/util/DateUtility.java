package com.pscs.ussd.util;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateUtility {
	
	public static String getDate(String input)
	{
		SimpleDateFormat formatter = new SimpleDateFormat("ddMMyyyy");
		Calendar calobj = Calendar.getInstance();
		String date="";
		if("1".equals(input))
		{
			date=formatter.format(calobj.getTime());
			System.out.println(formatter.format(calobj.getTime()));
			return formatter.format(calobj.getTime());
		}
		else if("2".equals(input))
		{
			calobj.add(Calendar.DATE, -7);
			System.out.println(formatter.format(calobj.getTime()));
			return formatter.format(calobj.getTime());
		}
		else if("3".equals(input))
		{
			calobj.add(Calendar.DATE, -30);
			System.out.println(formatter.format(calobj.getTime()));
			return formatter.format(calobj.getTime());
		}
		return date;
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DateUtility d=new DateUtility();
		String da=d.getDate("1");
		
	}

}
