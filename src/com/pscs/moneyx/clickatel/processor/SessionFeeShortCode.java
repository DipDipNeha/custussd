/**
 * 
 */
package com.pscs.moneyx.clickatel.processor;

import java.util.ArrayList;

/**
 * 
 */
public class SessionFeeShortCode {

	public static final String BASE_CODE="*826*";
	public static final String BASE_CODE_SUB="*826*0001#";
	public static final String HASH="#";
	public static final String ASTERISK="*";
	public static final String TRNS_OTBANK_AC=BASE_CODE+"2"+ASTERISK;
	public static final String BVN_ACNO_ACBAL=BASE_CODE+"4"+HASH;
	public static final String TRNS_UBN_AC=BASE_CODE+"1"+ASTERISK;
	public static final String SHORTCODE_LOAN_SIMBLELLA=BASE_CODE+"41"+HASH;
	public static final String CARDLESS_EXT=BASE_CODE+"7"+ASTERISK;
	public static final String DEBIT_CARD_ACTIVE_DEACTIVE=BASE_CODE+"21"+HASH;
	public static final String ACTIVE_BRANCHES=BASE_CODE+"19"+HASH;
	public static final String M_CASH=BASE_CODE+"22"+ASTERISK;
	public static final String JAMB_SALES=BASE_CODE+"33"+HASH;
	public static final String UPDATE_PRIMARY_ACC=BASE_CODE+"20"+HASH;
	public static final String BILL_PAY_GIGM=BASE_CODE+"12"+HASH;
	public static final String CARD_BLOCK_SELF=BASE_CODE+"6"+HASH;
	public static final String CARD_BLOCK_OTHER=BASE_CODE+"6"+ASTERISK;
	public static final String CORAL_PAY=BASE_CODE+"000"+ASTERISK;
	public static final String DEBIT_CARD_VALIDATION=BASE_CODE+"8"+HASH;
	public static final String USSD_CHANNEL_ACTIVE_DEACTIVE=BASE_CODE+"40"+HASH;
	
	
	public static ArrayList<String> list=new  ArrayList<String>();
	static {
		list.add(TRNS_OTBANK_AC);
		list.add(BVN_ACNO_ACBAL);
		list.add(TRNS_UBN_AC);
		list.add(SHORTCODE_LOAN_SIMBLELLA);
		list.add(CARDLESS_EXT);
		list.add(DEBIT_CARD_ACTIVE_DEACTIVE);
		list.add(M_CASH);
		list.add(JAMB_SALES);
		list.add(UPDATE_PRIMARY_ACC);
		list.add(BILL_PAY_GIGM);
		list.add(CARD_BLOCK_SELF);
		list.add(CARD_BLOCK_OTHER);
		list.add(CORAL_PAY);
		list.add(DEBIT_CARD_VALIDATION);
		list.add(USSD_CHANNEL_ACTIVE_DEACTIVE);
		
	}
	
			
	}
