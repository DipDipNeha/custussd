package com.pscs.ussd.simulator;

import java.util.Hashtable;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.ussd.db.cache_functions;
import com.pscs.ussd.router.Init;
import com.pscs.ussd.util.CoreConstants;

import hms.sdp.ussd.MchoiceUssdException;
import hms.sdp.ussd.MchoiceUssdMessage;
import hms.sdp.ussd.MchoiceUssdTerminateMessage;
import hms.sdp.ussd.client.MchoiceUssdReceiver;
import hms.sdp.ussd.client.MchoiceUssdSender;

/**
 * Servlet implementation class USSD
 */
public class UssdReceiver extends MchoiceUssdReceiver implements CoreConstants{
	private static final long serialVersionUID = 1L;
	static ResourceBundle resourceBundle=null;
	Hashtable<String, String> promptsmap = null;
	 ResourceBundle configBundle = null;
	Logger logger = Logger.getLogger(UssdReceiver.class);
	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public UssdReceiver() {
		super();
		// TODO Auto-generated constructor stub
	}
	/**
	 *
	 */
	private MchoiceUssdSender ussdSender;

	/**
	 * we need to override the generic servlet init() method to create some
	 * important objects
	 *
	 */
	@Override
	public void init() throws ServletException {

		super.init();
		try {
			resourceBundle = ResourceBundle.getBundle("configs/simulator");
			promptsmap = cache_functions.getPrompts();// String TEMPLATENAME, String TEMPLATE_MSG
			configBundle = ResourceBundle.getBundle("resource/config");
			String clientUrl = resourceBundle.getString("simulator.send.url");
			String appId = "appid";
			String pass = "password";
			ussdSender = new MchoiceUssdSender(clientUrl, appId, pass);
		}
		catch
		(MchoiceUssdException e) {
			e.printStackTrace();
		}
	}

	/**
	 * override onMessage of the parent class, we are passed MchoiceUssdMessage
	 * which contains some useful data about the session and client
	 */
	@Override
	public void
	onMessage(MchoiceUssdMessage arg0) {
		// address of requesting client(the gsm handset)
		String address = arg0.getAddress();
		// a unique identifier for the current USSD session
		String convId = arg0.getConversationId();
		// a unique identifier for the incoming message
		String corrId = arg0.getCorrelationId();
		// the incoming USSD message string
		String message = arg0.getMessage();
		//String mobileNo= arg0.
		String respMessage =message;
		Init initializeobj = null;
		JSONObject requestparams = null;
		String response = null;
		try {	
			
			String mob = resourceBundle.getString("simulator.test.mobileno");
			requestparams = new JSONObject();
			requestparams.put(CoreConstants.REQUEST_KEY_MSISDN, mob);
			requestparams.put(CoreConstants.REQUEST_KEY_SESSIONID, convId);
					requestparams.put(CoreConstants.REQUEST_KEY_SHORTCODE, message);
			requestparams.put(CoreConstants.REQUEST_KEY_MNOID, "OPID2");
			requestparams.put(CoreConstants.REQUEST_KEY_INPUT, message);
			requestparams.put(CoreConstants.REQUEST_KEY_TYPE, "1");
			System.out.println("Request -"+requestparams.toString());
				initializeobj = new Init(requestparams, promptsmap,configBundle,TEST_SIMULATOR);
				response = initializeobj.getResponse();
			
		// now send a message back to the phone client to show we have received
		// a request
				boolean sessionTerminate = false;
			   System.out.println(response.split("\\|")[2]+" - "+CoreConstants.END.equals(response.split("\\|")[2]));
			   if(CoreConstants.END.equals(response.split("\\|")[2]))
			   {
			    sessionTerminate= true ;
			   }
			   ussdSender.sendMessage(response, address,convId,sessionTerminate);
			//ussdSender.sendMessage(response, address,convId,false);
		}
		catch
		(MchoiceUssdException | JSONException e) {
			e.printStackTrace();
		}
	}

	/**
	 * call back method called when the session is terminated
	 */
	@Override
	public void onSessionTerminate(MchoiceUssdTerminateMessage arg0) {

	}

}
