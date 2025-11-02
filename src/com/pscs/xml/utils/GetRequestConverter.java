package com.pscs.xml.utils;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.apache.log4j.Logger;
/**
 * 
 * @author Rajkumar Pandey
 *
 */
public class GetRequestConverter {
	static Logger log = Logger.getLogger(GetRequestConverter.class);
	public static Map<String, String> parse(Map<String, String[]> request)
	{
		Map<String, String> requestMap = new HashMap<>();
		
		Iterator< String> names =request.keySet().iterator();
		
		while (names.hasNext()) {
			String name = (String) names.next();
			log.debug("Key["+name+"] Value["+(String)request.get(name)[0]+"]");
			requestMap.put(name, (String)request.get(name)[0]);
			
		}
		return requestMap;
	}

}
