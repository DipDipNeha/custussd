package com.pscs.ussd.mnointerface;

import java.util.Hashtable;
import java.util.ResourceBundle;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

import org.apache.log4j.Logger;

import com.pscs.ussd.db.cache_functions;

@SuppressWarnings("serial")
public class RootInterface extends HttpServlet
{
	Hashtable<String, String> promptsmap = null;
	 ResourceBundle configBundle = null;
	Logger logger = Logger.getLogger(RootInterface.class);

	@Override
	public void init(ServletConfig servletConfig) throws ServletException
	{
		super.init(servletConfig);
		promptsmap = cache_functions.getPrompts();// String TEMPLATENAME, String TEMPLATE_MSG
		configBundle = ResourceBundle.getBundle("resource/config");
	}
	
	@Override
	public void destroy()
	{
		
		promptsmap = null;
		configBundle = null;
	}
	
	
	
	public void getMemoryConsumption(String mobilenumber){
//		System.gc();
//
//		int mb = 1024*1024;
//        
//        //Getting the runtime reference from system
//        Runtime runtime = Runtime.getRuntime();
//         
//       logger.info(mobilenumber+"|##### Heap utilization statistics [MB] #####");
//         
//        //Print used memory
//       logger.info(mobilenumber+"|Used Memory:"
//            + (runtime.totalMemory() - runtime.freeMemory()) / mb);
// 
//        //Print free memory
//       logger.info(mobilenumber+"|Free Memory:"
//            + runtime.freeMemory() / mb);
//         
//        //Print total available memory
//       logger.info(mobilenumber+"|Total available Memory:" + runtime.totalMemory() / mb);
// 
//        //Print Maximum available memory
//       logger.info(mobilenumber+"|Max available Memory:" + runtime.maxMemory() / mb);

	}
	
	
	
}
