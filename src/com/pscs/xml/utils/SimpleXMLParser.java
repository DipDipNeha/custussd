package com.pscs.xml.utils;


import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

/**
 * 
 * @author Rajkumar Pandey
 *
 */
public class SimpleXMLParser {

	public static Map<String, String> parseXML(String request) 
	{
		SimpleXMLHandler handler = new SimpleXMLHandler();
		try 
		{
			
			SAXParserFactory factory = SAXParserFactory.newInstance();
			SAXParser parser = factory.newSAXParser();
			InputStream data = new ByteArrayInputStream(request.getBytes());
			parser.parse(data, handler);

		} 
		catch (java.lang.IllegalArgumentException e) {
			e.printStackTrace();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return handler.getMap();

	}
	
	
	public static void main(String[] args) throws Exception 
	{
		String xml ="<ussd><msisdn>M</msisdn><sessionid>S</sessionid><type>T</type><network>N</network><msg>MSG</msg></ussd>";
		
		Map<String, String> request = SimpleXMLParser.parseXML(xml);
		
		Iterator<String> names =request.keySet().iterator();
		
		while (names.hasNext()) {
			String name = (String) names.next();
			//System.out.println(name+" = "+request.get(name));
			
		}
		
	}

}

