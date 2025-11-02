package com.pscs.ussd.util;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import org.apache.log4j.Logger;

public class GenericUtils {
	
	Logger logger = Logger.getLogger(GenericUtils.class);

	public GenericUtils(){
		
	}
	
	public GenericUtils(Logger Logger){
		this.logger = Logger;
	}
	/**
	 * Applies the specified mask to the card number.
	 *
	 * @param cardNumber The card number in plain format
	 * @param mask The number mask pattern. Use # to include a digit from the
	 * card number at that position, use x to skip the digit at that position
	 *
	 * @return The masked card number
	 */
	public static String maskCardNumber(String cardNumber, String mask) {

	    // format the number
	    int index = 0;
	    StringBuilder maskedNumber = new StringBuilder();
	    for (int i = 0; i < mask.length(); i++) {
	        char c = mask.charAt(i);
	        if (c == '#') {
	            maskedNumber.append(cardNumber.charAt(index));
	            index++;
	        } else if (c == 'x') {
	            maskedNumber.append(c);
	            index++;
	        } else {
	            maskedNumber.append(c);
	        }
	    }

	    // return the masked number
	    return maskedNumber.toString();
	}
	/**
	 * Method loadProperties --- loads properies from the given XML File.
	 *
	 * @param fileName
	 *            --- the file path/name of the configs xml.
	 */
	
	/***
	 * Gets differences between two 
	 * dates 
	 * 
	 * 
	 * @param d1
	 * @param d2
	 * @return
	 */
	public static long getDaysBetweenDatesSunday()
	{

		Calendar c = Calendar.getInstance();
		c.set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY);
		c.set(Calendar.HOUR_OF_DAY, 0);
		c.set(Calendar.MINUTE, 0);
		c.set(Calendar.SECOND, 0);
		Date prev = c.getTime();
		Date now = new Date();
		
		return TimeUnit.MILLISECONDS.toDays(now.getTime() - prev.getTime());
	}


	/**
	 * Formats message response templates
	 * 
	 * @param message
	 * @param data
	 * @return
	 */
	public static String prepareMessage(String message, String data) {
		String replaceArray[] = data.split(",");
		for (String str : replaceArray) {
			String msg[] = str.split("-");
			message = message.replace("$" + msg[0] + "$", msg[1]);
			msg = null;
		}
		return message;
	}

	/**
	 * Checks if input is numeric
	 * @param str
	 * @return
	 */
	public static boolean isNumeric(String str) {
		return str.matches("-?\\d+(\\.\\d+)?"); // match a number with optional
												// '-' and decimal.
	}
	
	public static boolean isValidYOB(String str) {
		return str.matches("^\\d{4}$"); // match a number with optional
												// '-' and decimal.
	}
	public static boolean isValidNa3(String str){
		return str.matches("^(481791)\\d{10}$");
	}
	
	/**
	 * Checks if input is numeric
	 * @param str
	 * @return
	 */
	public static boolean isValidWord(String str) {
//		return str.matches(".*[a-zA-Z]+.*"); // match a number with optional
												// '-' and decimal.
		return str.matches("^[a-zA-Z0-9_]*$"); // match a number with optional
	}
	public static Object execute(Object[] params, String className,
			String methodName) {
		Class<?> cls = null;
		Object obj = null;
		Method method = null;
		Class<?>[] inputParamClassType = null;
		Object toreturn = null;
		try {
			inputParamClassType=  new Class[] {
					Class.forName("org.codehaus.jettison.json.JSONObject"),
					Class.forName("java.util.Hashtable"),
					Class.forName("java.lang.String"),
					Class.forName("java.util.ResourceBundle") };

			cls = Class.forName(className);
			obj = cls.newInstance();
			// call the printIt method
			method = cls.getMethod(methodName, inputParamClassType);
			toreturn =  method.invoke(obj, params); 
			
		} catch (Exception e) {
			e.printStackTrace();
			 //new RuntimeException();
		} finally{
			  cls = null;
			  obj = null;
			  method = null;
			  inputParamClassType = null;
		}

		return toreturn;
	}

	
	public static boolean isValidAccount(String string){
		return string.matches("^(01|00)\\d{12}$");
	}
	
	public static boolean isValidMSISDN(String string){
		return string.matches("^(2547)\\d{8}$");
		
	}
	
	public static boolean isValidMSISDNZeroSeven(String string){
		return string.matches("^(07)\\d{8}$");
		
	}
	public static boolean isValidAdmissionNo(String string){
		return string.matches("^[ A-Za-z0-9_@./#&+-]*$");
	}
	
	public String executeCoreWebService(String requestBody, String server)
			throws Exception {

		logger.info("Core Push request started");

		// HTTPS Connection!
		// HttpsURLConnection con = null;
		HttpURLConnection con = null;
		String response = "";
		try {

			URL url = new URL(server);

			TrustManager[] trustAllCerts = new TrustManager[] { new X509TrustManager() {
				public java.security.cert.X509Certificate[] getAcceptedIssuers() {
					return null;
				}

				public void checkClientTrusted(
						java.security.cert.X509Certificate[] certs,
						String authType) {
				}

				public void checkServerTrusted(
						java.security.cert.X509Certificate[] certs,
						String authType) {
				}
			} };

			// Install the all-trusting trust manager
			try {
				SSLContext sc = SSLContext.getInstance("TLS");
				sc.init(null, trustAllCerts, new java.security.SecureRandom());
				HttpsURLConnection.setDefaultSSLSocketFactory(sc
						.getSocketFactory());
			} catch (Exception e) {
			}

			HttpsURLConnection
					.setDefaultHostnameVerifier(new HostnameVerifier() {
						public boolean verify(String hostname,
								SSLSession session) {
							return true;
						}
					});

			logger.info("Opening Connection ...");
			con = (HttpURLConnection) url.openConnection();
			logger.info("Connection opened");

			con.setRequestMethod("POST");
			con.setDoOutput(true);
			con.setDoInput(true);

			// String requestBody = getEchoServiceSOAPEnvelope();
			// con.setRequestProperty("Content-Type",
			// "application/x-www-form-urlencoded");
			con.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
			con.setRequestProperty("Content-Type", "application/soap+xml");
			// con.setRequestProperty("Content-Type", "application/octet");
			// con.setRequestProperty("Accept", "octet/x-application-csam");
			// con.setRequestProperty("Accept",
			// "application/x-www-form-urlencoded;UTF-8");
			con.addRequestProperty("content-length",
					Integer.toString(requestBody.length()));
			// con.addRequestProperty("SOAPAction", SOAP_ACTION_HEADER);

			logger.info("Set values in request headers");

			logger.info("--------------- Request ------------------");
			logger.info(requestBody);
			logger.info("------------------------------------------");

			logger.info("Connecting ...");
			con.connect();
			logger.info("Connected");

			logger.info("Sending request to server ...");
			OutputStreamWriter request = new OutputStreamWriter(
					con.getOutputStream());
			request.append(requestBody);
			request.flush();
			request.close();
			logger.info("Request sent to server");

			logger.info("---------------------");

			logger.info("Reading response ...");
			logger.info("Response Code = " + con.getResponseCode());
			BufferedInputStream bufferedInputStream = new BufferedInputStream(
					con.getInputStream());
			ByteArrayOutputStream bytesOutputStream = new ByteArrayOutputStream(
					bufferedInputStream.available());
			for (int b = 0; (b = bufferedInputStream.read()) != -1;) {
				bytesOutputStream.write(b);
			}
			bufferedInputStream.close();
			logger.info("Response reading completed");
			response = new String(bytesOutputStream.toByteArray());

			logger.info("--------------- Response -----------------");
			logger.info(response);
			logger.info("------------------------------------------");

		} catch (Exception e) {
			logger.info("Error ... ");
			e.printStackTrace();

		} finally {
			if (con != null) {
				logger.info("Disconnecting ...");
				con.disconnect();
				logger.info("Disconnected");
			}

			logger.info("TEST COMPLETED");

		}
		return response;
	}

}
