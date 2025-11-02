package com.pscs.xml.utils;

import com.pscs.moneyx.clickatel.bean.ResponseBean;
/**
 * 
 * @author Rajkumar Pandey
 *generates following format response \n 
 *<ussd>
 *<type>T</type><msg>MSG</msg>
 *<premium><cost>C</cost><ref>R</ref></premium>
 *</ussd>
 */
public class ClickaTelResponseGenerator {

	public static String call(ResponseBean responseBean)
	{
		StringBuffer responseXML = new StringBuffer();
		responseXML.append("<ussd><type>").append(responseBean.getType());
		responseXML.append("</type><msg>").append(responseBean.getMsg()).append("</msg>");
		if(responseBean.getPremium() != null)
		{
			responseXML.append("<premium>");
			if(responseBean.getPremium().getCost() !=null)
			{
				responseXML.append("<cost>").append(responseBean.getPremium().getCost()).append("</cost>");
			}
			if(responseBean.getPremium().getRef() !=null)
			{
				responseXML.append("<ref>").append(responseBean.getPremium().getRef()).append("</ref>");
			}
			responseXML.append("</premium>");
		}
		responseXML.append("</ussd>");
		
		return responseXML.toString();
	}
	
}
	