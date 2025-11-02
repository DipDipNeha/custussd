
package com.pscs.ussd.router;

import java.util.Hashtable;
import java.util.ResourceBundle;

import org.codehaus.jettison.json.JSONObject;

import com.pscs.ussd.customer.serviceprocessors.CustomerWalletRegistrion;
import com.pscs.ussd.customer.serviceprocessors.WalletcustBalance;
import com.pscs.ussd.serviceprocessors.AccessService;
import com.pscs.ussd.serviceprocessors.MainMenu;

public class ServiceRouter {

	Hashtable<String, String> result = null;

	public Hashtable<String, String> getResponse() {
		return this.result;
	}

	public ServiceRouter(JSONObject requestparams,
			Hashtable<String, String> promptsmap, String sessionstring,
			String nextpage, String nextservice, ResourceBundle configBundle,
			boolean hassession, String aggregator) {
		Object sprocessor = null;

		try {
			if (hassession == false) { // access. Place shortcuts here if applicable
				sprocessor = new AccessService();
				result = ((AccessService) sprocessor).processService(
						requestparams, promptsmap, sessionstring, nextpage,
						nextservice, aggregator);
				System.out.println("Access-"+result);

			} else {
				switch (nextpage) {
				case "WALLET_REGISTRATION":    
				    sprocessor = new CustomerWalletRegistrion();
				    switch (nextservice)
				    {

				    case "REGISTER_ROUTER_MD":
						result = ((CustomerWalletRegistrion) sprocessor).routerBasedOnRegisterType(requestparams, promptsmap,
							sessionstring, configBundle);
						break;
					    case "WALLET_CUST_GENDER":
						result = ((CustomerWalletRegistrion) sprocessor).enterGender(requestparams, promptsmap,
							sessionstring, configBundle);
						break;
						
					    case "WALLET_CUST_GENDER_REQ":
							result = ((CustomerWalletRegistrion) sprocessor).getGendorRequest(requestparams, promptsmap, sessionstring,
								configBundle);
						break;
					    case "CONFIRM_REG_DETAILS":
							result = ((CustomerWalletRegistrion) sprocessor).confirmDetails(requestparams, promptsmap, sessionstring,
								configBundle);
						break;
							
						
					    case "ENTER_DESIRED_PIN":
						result = ((CustomerWalletRegistrion) sprocessor).enterDesiredPin(requestparams, promptsmap,
							sessionstring, configBundle);
						break;
					    case "WALLET_CONFIRM_DESIRED_PIN":
						result = ((CustomerWalletRegistrion) sprocessor).enterConfirmDesiredPin(requestparams, promptsmap,
							sessionstring, configBundle);
						break;


					    case "WALLET_SELF_REG_PROCESSING":
						result = ((CustomerWalletRegistrion) sprocessor).walletSelfRegistrationProcess(requestparams,
							promptsmap, sessionstring, configBundle);
						break;
						
						
					    case "CREATE_PIN":
							result = ((CustomerWalletRegistrion) sprocessor).selectSubType(requestparams,
								promptsmap, sessionstring, configBundle);
							break;

					    case "GET_BVN_DETAILS":
						result = ((CustomerWalletRegistrion) sprocessor).getbvnDetaisl(requestparams, promptsmap,
							sessionstring, configBundle);
						break;

					    case "GENDER_FOR_BVN":
						result = ((CustomerWalletRegistrion) sprocessor).enterGenderforBvn(requestparams, promptsmap,
							sessionstring, configBundle);
						break;
						//
						
					    case "GET_SECURITY_WORD_BVN":
							result = ((CustomerWalletRegistrion) sprocessor).getGendorRequestforBVN(requestparams, promptsmap,
								sessionstring, configBundle);
							break;
							
					    case "SET_DESIRE_PIN":
							result = ((CustomerWalletRegistrion) sprocessor).enterDesiredthroughbvnPin(requestparams, promptsmap,
								sessionstring, configBundle);
							break;
							
					    case "WALLET_CONFIRM_DESIRED_PIN_BVN":
							result = ((CustomerWalletRegistrion) sprocessor).enterConfirmDesiredPinthoughbvn(requestparams,
								promptsmap, sessionstring, configBundle);
							break;	

					    case "WALLET_REGISTRATION_WITH_BVN":
							result = ((CustomerWalletRegistrion) sprocessor).walletRegistationWithBVN(requestparams, promptsmap,
								sessionstring, configBundle);
							break;


				    default:
				    }
				    break;
				    
				case "WALLET_BALANCE":
				    sprocessor = new WalletcustBalance();
				    switch (nextservice)
				    {

				    case "GET_BALANCE":
					result = ((WalletcustBalance) sprocessor).getbalance(requestparams, promptsmap,
						sessionstring, configBundle);
					break;

				    default:
				    }
				    break;		
						
						

				case "MAINMENU":
					sprocessor = new MainMenu();

					switch (nextservice) {
					case "procmenulist":
						result = ((MainMenu) sprocessor).processMenuList(
								requestparams, promptsmap, sessionstring,
								configBundle);

						break;

					case "determineinput":
						result = ((MainMenu) sprocessor).processMain(
								requestparams, promptsmap, sessionstring,
								nextpage, nextservice, configBundle);

						break;
					case "DSA_REG":
						result = ((MainMenu) sprocessor).processMain(
								requestparams, promptsmap, sessionstring,
								nextpage, nextservice, configBundle);

						break;
					case "logout_or_home":
						result = ((MainMenu) sprocessor).processMainLogoutHome(
								requestparams, promptsmap, sessionstring,
								nextpage, nextservice);

						break;

					default:
					}
					break;

				default:
				}

			}

		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			sprocessor = null;
		}
	}

}
