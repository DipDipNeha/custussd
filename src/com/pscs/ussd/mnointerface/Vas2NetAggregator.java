package com.pscs.ussd.mnointerface;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.pscs.moneyx.clickatel.processor.Processes;

/**
 * Servlet implementation class vas2net
 */
@WebServlet("/vas2net")
public class Vas2NetAggregator extends RootInterface  {
	private static final long serialVersionUID = 1L;
       
	org.apache.log4j.Logger logger = org.apache.log4j.Logger
			.getLogger(Vas2NetAggregator.class);
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Vas2NetAggregator() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		PrintWriter out = null;
		try {
			System.out.println("Request Test ["+request.getQueryString()+"]");
			Map<String, String[]> requestMap = request.getParameterMap();
			String responseXML = new Processes().callVas2Net(requestMap,promptsmap,configBundle);
			
			out = response.getWriter();
			out.write(responseXML);
			out.flush();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally
		{
			if(out !=null)
			{
				out.close();
			}
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = null;
		try {
			System.out.println("Request Test ["+request.getQueryString()+"]");
			Map<String, String[]> requestMap = request.getParameterMap();
			Iterator< String> names =requestMap.keySet().iterator();
			
			while (names.hasNext()) {
				String name = (String) names.next();
				logger.debug(("Key["+name+"] Value["+(String)requestMap.get(name)[0]+"]"));
				
			}
			String responseXML = new Processes().callVas2Net(requestMap,promptsmap,configBundle);
			logger.debug("responce responseXML ["+responseXML+"]");
			out = response.getWriter();
			out.write(responseXML);
			out.flush();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally
		{
			if(out !=null)
			{
				out.close();
			}
		}
	}

}
