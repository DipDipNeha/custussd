package com.pscs.ussd.serviceprocessors;

import java.util.Hashtable;
import java.util.ResourceBundle;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONObject;

import com.pscs.ussd.db.mob_ussd_activities;
import com.pscs.ussd.util.CoreConstants;
import com.pscs.ussd.util.GenericUtils;
import com.pscs.ussd.util.Utilities;

public class MainMenu
{
	Logger logger = Logger.getLogger(MainMenu.class);

	@SuppressWarnings("unchecked")
	public Hashtable<String, String> processMain(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			String nextpage, String nextservice,
			ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		String valuecount = null;
		String menutype = null;
		String menucode = null;
		String processor = null;
		String method = null;
		String menulistdisplayname = null;
		mob_ussd_activities dao = null;
		StringBuffer mapping = null;
		StringBuffer onemenutodisplay = null;
		JSONObject jsonobject = null;

		try
		{
			toreturn = new Hashtable<>();

			String input = requestparams.getString(CoreConstants.REQUEST_KEY_INPUT);
			String[] explodedsessionstring = sessionstring.split("\\|");
			// explodedsessionstring[0] msisdn
			// explodedsessionstring[1] sessionid
			// explodedsessionstring[2] response
			// explodedsessionstring[3] servicepack_mappings
			// explodedsessionstring[4] password + "~" + name + "~" +
			// merchantid + "~" + loginid+"~"+accountnumber+"~"+username
			// explodedsessionstring[5] mainmenucache
			//explodedsessionstring[6] menulist mapping

			String[] tempsession = explodedsessionstring[3].split("\\^");
			boolean inputok = false;
			for (int i = 0; i < tempsession.length; i++)
			{
				String[] temp2 = tempsession[i].split("#");
				valuecount = temp2[0];
				menutype = temp2[1];
				menucode = temp2[2];
				processor = temp2[3];
				method = temp2[4];
				menulistdisplayname = temp2[5];
				if (valuecount.equals(input))
				{
					inputok = true;
					break;
				}

			}

			if (inputok)
			{ // Get our SERVICES / MENULISTS
				if (menutype.equals("SERVICE"))
				{// SERVICES
					toreturn = (Hashtable<String, String>) GenericUtils
							.execute(new Object[]
							{ requestparams, promptsmap, sessionstring,
									bundle }, processor, method);

				} else
				{// MENULISTS
					JSONObject spresult = null;

					dao = new mob_ussd_activities();
					spresult = dao.getServicePacksChildren(menucode);
					if (spresult.getString(CoreConstants.RESPONSE_KEY_STATUS).equals("1"))
					{
						JSONArray jsonarray = spresult
								.getJSONArray("spdetails");
						mapping = new StringBuffer(500);
						onemenutodisplay = new StringBuffer(500);

						for (int i = 0; i < jsonarray.length(); i++)
						{
							jsonobject = jsonarray.getJSONObject(i);

							// what the users will see
							onemenutodisplay.append(jsonobject
									.optString("MENU_ORDER"));
							onemenutodisplay.append(".");
							onemenutodisplay.append(" ");
							onemenutodisplay.append(jsonobject
									.optString("DISPLAY_NAME"));
							onemenutodisplay.append("\n");

							// what is mapped in the back-end
							// in form of
							// MENU_ORDER#MENU_TYPE#USSD_PROCESSOR#MENU_CODE^MENU_ORDER#MENU_TYPE#USSD_PROCESSOR#MENU_CODE^MENU_ORDER#MENU_TYPE#USSD_PROCESSOR
							mapping.append(jsonobject.optString("MENU_ORDER"));
							mapping.append("#");
							mapping.append(jsonobject.optString("MENU_TYPE"));
							mapping.append("#");
							mapping.append(jsonobject.optString("MENU_CODE"));
							mapping.append("#");
							mapping.append(jsonobject
									.optString("USSD_PROCESSOR"));
							mapping.append("#");
							mapping.append(jsonobject
									.optString("PROCESSOR_METHOD"));
							mapping.append("^");

						}

						response = menulistdisplayname + "\n"
								+ onemenutodisplay.toString() + CoreConstants.BACK;
						sessionstring = StringUtils.join(new String[]
						{ explodedsessionstring[0], explodedsessionstring[1],
								response, explodedsessionstring[3],
								explodedsessionstring[4],
								explodedsessionstring[5], mapping.toString() },
								"|");
if(Utilities.checkLength(response))
{
	toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
	toreturn.put(CoreConstants.RESPONSE_KEY_MESSAGE, response);
	toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.CONTINUE);
	toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "MAINMENU");
	toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "procmenulist");
	
	logger.info("right--------->"+response);
}
else
{
	response ="Screen Length Exceeded";
	toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
	toreturn.put(CoreConstants.RESPONSE_KEY_MESSAGE, response);
	toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.CONTINUE);
	toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "MAINMENU");
	toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "procmenulist");
	logger.info("wrong--------->"+response);
}
						
					} else
					{
						logger.info("No children setup for main menu:"
								+ menucode);
						toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
						toreturn.put(CoreConstants.RESPONSE_KEY_MESSAGE,CoreConstants.ERROR_MESSAGE_END);
						toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.END);
						toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "MAINMENU");
						toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "determineinput");
					}

				}
			} else if (input.equals("9"))
			{ // we're logging out!!!!
				response = promptsmap.get("LOGOUT_MESSAGE");
				sessionstring = StringUtils.join(new String[]
				{ explodedsessionstring[0], explodedsessionstring[1], response,
						explodedsessionstring[3], explodedsessionstring[4],
						explodedsessionstring[5] }, "|");

				toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
				toreturn.put(CoreConstants.RESPONSE_KEY_MESSAGE, response);
				toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.END);
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "END");
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "-");
			} else
			{ // Invalid input!
				response = explodedsessionstring[5]; // get main menu cache
				sessionstring = StringUtils.join(new String[]
				{ explodedsessionstring[0], explodedsessionstring[1], response,
						explodedsessionstring[3], explodedsessionstring[4],
						explodedsessionstring[5] }, "|");

				toreturn.put(CoreConstants.RESPONSE_KEY_MESSAGE, response);
				toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
				toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.CONTINUE);
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "MAINMENU");
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "determineinput");
			}

		} catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(
					CoreConstants.RESPONSE_KEY_MESSAGE,
					CoreConstants.ERROR_MESSAGE_GO_HOME);
			toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.CONTINUE);
			toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} finally
		{
			valuecount = null;
			menutype = null;
			processor = null;
			method = null;
		}

		return toreturn;
	}

	

	
	public Hashtable<String, String> processMainLogoutHome(

	JSONObject requestparams, Hashtable<String, String> promptsmap,
			String sessionstring, String nextpage, String nextservice)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		try
		{
			toreturn = new Hashtable<>();

			String input = requestparams.getString(CoreConstants.REQUEST_KEY_INPUT);
			String[] explodedsessionstring = sessionstring.split("\\|");
			// explodedsessionstring[0] msisdn
			// explodedsessionstring[1] sessionid
			// explodedsessionstring[2] response
			// explodedsessionstring[3] productid
			// explodedsessionstring[4] accountstodisplay
			// explodedsessionstring[5] accountsinputmatch
			// explodedsessionstring[6] pin
			// explodedsessionstring[7] mainmenucache

			switch (input)
			{
			case "0": // return to main menu

				response = explodedsessionstring[5];
				toreturn.put(CoreConstants.RESPONSE_KEY_MESSAGE, response);
				sessionstring = StringUtils.join(new String[]
				{ explodedsessionstring[0], explodedsessionstring[1],
						explodedsessionstring[2], explodedsessionstring[3],
						explodedsessionstring[4], explodedsessionstring[5] },
						"|");
				toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
				toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.CONTINUE);
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "MAINMENU");
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "determineinput");
				break;
			case "9": // logout

				response = promptsmap.get("LOGOUT_MESSAGE");
				toreturn.put(CoreConstants.RESPONSE_KEY_MESSAGE, response);
				toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
				toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.END);
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "END");
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "-");
				break;
			case "98": // more (if confirmation text was beyond expected
						// limit)

				response = "Invalid pin.\n Please enter valid pin to proceed";
				toreturn.put(CoreConstants.RESPONSE_KEY_MESSAGE, response);
				toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
				toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.CONTINUE);
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "PIN");
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "active");
				break;
			default:
				response = explodedsessionstring[5];
				toreturn.put(CoreConstants.RESPONSE_KEY_MESSAGE, response);
				sessionstring = StringUtils.join(new String[]
				{ explodedsessionstring[0], explodedsessionstring[1],
						explodedsessionstring[2], explodedsessionstring[3],
						explodedsessionstring[4], explodedsessionstring[5] },
						"|");
				toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
				toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.CONTINUE);
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "MAINMENU");
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "determineinput");
			}

		} catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(CoreConstants.RESPONSE_KEY_MESSAGE,
					CoreConstants.ERROR_MESSAGE_END);
			toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.END);
			toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} finally
		{
		}

		return toreturn;
	}

	
	@SuppressWarnings("unchecked")
	public Hashtable<String, String> processMenuList(JSONObject requestparams,

	Hashtable<String, String> promptsmap, String sessionstring, ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;
		String valuecount = null;
		String menutype = null;
		String menucode = null;
		String ussdprocessor = null;
		String ussdfunction = null;
		try
		{
			toreturn = new Hashtable<>();
			String input = requestparams.getString(CoreConstants.REQUEST_KEY_INPUT);
			String[] explodedsessionstring = sessionstring.split("\\|");
			// explodedsessionstring[0] msisdn
						// explodedsessionstring[1] sessionid
						// explodedsessionstring[2] response
						// explodedsessionstring[3] servicepack_mappings
						// explodedsessionstring[4] password + "~" + name + "~" +
						// merchantid + "~" + loginid+"~"+accountnumber+"~"+username
						// explodedsessionstring[5] mainmenucache
						//explodedsessionstring[6] menulist mapping
			String[] tempsession = explodedsessionstring[6].split("\\^");
			boolean inputok = false;
			for (int i = 0; i < tempsession.length; i++)
			{
				String[] temp2 = tempsession[i].split("#");
				valuecount = temp2[0];
				menutype = temp2[1];
				menucode = temp2[2];
				ussdprocessor = temp2[3];
				ussdfunction = temp2[4];

				if (valuecount.equals(input))
				{
					inputok = true;
					break;
				}

			}

			if (inputok)
			{

				toreturn = (Hashtable<String, String>) GenericUtils.execute(
						new Object[]
						{ requestparams, promptsmap, sessionstring,
								bundle }, ussdprocessor, ussdfunction);

			} else if (input.equals("00"))
			{// back
				response = explodedsessionstring[7];
				sessionstring = StringUtils.join(new String[]
				{ explodedsessionstring[0], explodedsessionstring[1], response,
						explodedsessionstring[3], explodedsessionstring[4],
						explodedsessionstring[5]},
						"|");

				toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
				toreturn.put(CoreConstants.RESPONSE_KEY_MESSAGE, response);
				toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.CONTINUE);
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "MAINMENU");
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "determineinput");
			} else
			{
				response = promptsmap.get("INVALID_OPERATION") + "\n"
						+ explodedsessionstring[2];
				sessionstring = StringUtils.join(new String[]
				{ explodedsessionstring[0], explodedsessionstring[1],
						explodedsessionstring[2], explodedsessionstring[3],
						explodedsessionstring[4], explodedsessionstring[5],
						explodedsessionstring[6] }, "|");

				toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
				toreturn.put(CoreConstants.RESPONSE_KEY_MESSAGE, response);
				toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.CONTINUE);
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "MAINMENU");
				toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "procmenulist");
			}

		} catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(
					CoreConstants.RESPONSE_KEY_MESSAGE,
					CoreConstants.ERROR_MESSAGE_GO_HOME);
			toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.CONTINUE);
			toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} finally
		{
			valuecount = null;
			menutype = null;
			menucode = null;
			ussdprocessor = null;
			ussdfunction = null;
		}

		return toreturn;
	}

	public Hashtable<String, String> processServiceUnavailable(
			JSONObject requestparams, Hashtable<String, String> promptsmap,
			String sessionstring,  ResourceBundle bundle)
	{
		String response = null;
		Hashtable<String, String> toreturn = null;

		try
		{
			toreturn = new Hashtable<>();

			String[] explodedsessionstring = sessionstring.split("\\|");
			response = "Sorry, service is currently unavailable \n00.Back\n000.Logout";
			sessionstring = StringUtils.join(new String[]
			{ explodedsessionstring[0], explodedsessionstring[1], response,
					explodedsessionstring[3], explodedsessionstring[4],
					explodedsessionstring[5], explodedsessionstring[6],
					explodedsessionstring[7], explodedsessionstring[8],
					explodedsessionstring[9] }, "|");

			toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
			toreturn.put(CoreConstants.RESPONSE_KEY_MESSAGE, response);
			toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
			toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.CONTINUE);
			toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
		} catch (Exception e)
		{
			e.printStackTrace();
			toreturn.put(
					CoreConstants.RESPONSE_KEY_MESSAGE,
					CoreConstants.ERROR_MESSAGE_GO_HOME);
			toreturn.put(CoreConstants.RESPONSE_KEY_STATUS, CoreConstants.CONTINUE);
			toreturn.put(CoreConstants.RESPONSE_KEY_NEXTPAGE, "MAINMENU");
			toreturn.put(CoreConstants.RESPONSE_KEY_NEXTSERVICE, "logout_or_home");
			toreturn.put(CoreConstants.RESPONSE_KEY_SESSIONSTRING, sessionstring);
		} finally
		{
		}

		return toreturn;
	}
}
