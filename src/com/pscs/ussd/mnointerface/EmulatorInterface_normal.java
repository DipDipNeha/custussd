package com.pscs.ussd.mnointerface;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.StringTokenizer;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.codehaus.jettison.json.JSONObject;

import com.pscs.ussd.router.Init;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.GetuserID;

/**
 * Translator class for Ceva USSD Emulator and menu initializer
 * 
 * @author kevin
 *
 */
@SuppressWarnings("serial")
public class EmulatorInterface_normal extends RootInterface implements CoreConstants {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		doPost(req, resp);

	}

	/*public void init(ServletConfig config)
    {
        //msg = "Hello from Java servlets!";
		
    }*/
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		BufferedOutputStream out = null;
		Init initializeobj = null;
		JSONObject requestparams = null;
		String response = null;
		try {	
			
			String mob = "2348036010740";
			//String mob = "2349070855568";
			requestparams = new JSONObject();
			//requestparams.put(CoreConstants.REQUEST_KEY_MSISDN, req.getParameter(CoreConstants.REQUEST_KEY_MSISDN));
			requestparams.put(CoreConstants.REQUEST_KEY_MSISDN, mob);
			requestparams.put(CoreConstants.REQUEST_KEY_SESSIONID, req.getParameter(CoreConstants.REQUEST_KEY_SESSIONID));
					requestparams.put(CoreConstants.REQUEST_KEY_SHORTCODE, req.getParameter(CoreConstants.REQUEST_KEY_SHORTCODE));
			requestparams.put(CoreConstants.REQUEST_KEY_MNOID, "OPID1");
			requestparams.put(CoreConstants.REQUEST_KEY_INPUT, getInput(req.getParameter(CoreConstants.REQUEST_KEY_INPUT)).trim());
			requestparams.put(CoreConstants.REQUEST_KEY_TYPE, "1");
			/*System.out.println("%%%%%%%: "+CoreConstants.REQUEST_KEY_USER_ID.length());
			requestparams.put(CoreConstants.REQUEST_KEY_USER_ID, GetuserID.getUserID(req.getParameter(CoreConstants.REQUEST_KEY_MSISDN)));*/
				initializeobj = new Init(requestparams, promptsmap,configBundle,TEST_SIMULATOR);


			response = initializeobj.getResponse();

			/** split response as message|sessionid|sessionstate|mobilenumber **/

			out = new BufferedOutputStream(resp.getOutputStream());
			resp.setContentType("text/html");
			out.write(response.getBytes());
			//out.write("Under prograss".getBytes());
			getMemoryConsumption(req.getParameter(CoreConstants.REQUEST_KEY_MSISDN));

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			out.close();
			requestparams = null;
			initializeobj = null;
		}

	}

	/**
	 * This function separates shortcode from input. Both comes as one
	 * concatenated value
	 * 
	 * @param input
	 * @return
	 */
	private String getInput(String input) {
		String toreturn = "";
		try {
			input = input.replaceAll("%(?![0-9a-fA-F]{2})", "%25");
			input = input.replaceAll("\\+", "%2B");
	         
			toreturn = URLDecoder.decode(input, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		/** get input **/
		toreturn = toreturn.replace("#", "");
		StringTokenizer st = new StringTokenizer(toreturn, "*", true);
		while (st.hasMoreElements()) {
			toreturn = st.nextToken();
		}
		return toreturn;
	}
}
