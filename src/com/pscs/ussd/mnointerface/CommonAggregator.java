package com.pscs.ussd.mnointerface;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.URLDecoder;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.pscs.moneyx.clickatel.processor.Processes;

/**
 * Servlet implementation class Clickatel
 */
@WebServlet("/commonagre")
public class CommonAggregator extends RootInterface  {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CommonAggregator() {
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
			Map<String, String[]> requestMap = request.getParameterMap();
			if(requestMap.containsKey("userdata"))
			{
				String responseXML = new Processes().callVas2Net(requestMap,promptsmap,configBundle);
				out = response.getWriter();
				out.write(responseXML);
				out.flush();
			}
			else
			{
				String responseXML = new Processes().call(requestMap,promptsmap,configBundle);
				out = response.getWriter();
				out.write(responseXML);
				out.flush();
			}
			
			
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
		BufferedReader reader = null;
		PrintWriter out = null;
		try {
			reader = new BufferedReader(new InputStreamReader(request.getInputStream()));
			
			String requestString = URLDecoder.decode(reader.readLine(),"UTF-8");
			if(requestString.indexOf("userdata=")>0)
			{
				String responseXML = Processes.call(requestString,promptsmap,configBundle);
				out = response.getWriter();
				out.write(responseXML);
				out.flush();
			}
			else
			{
				
			}
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally
		{
			if(reader !=null)
			{
				reader.close();
			}
			if(out !=null)
			{
				out.close();
			}
		}
		
		
	}

}
