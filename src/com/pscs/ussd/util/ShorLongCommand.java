package com.pscs.ussd.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ShorLongCommand {
	public static void main(String[] args) {
		BufferedReader br = null;
		try {
		br = new BufferedReader(new FileReader("C:\\Users\\nookesh\\Desktop\\12344321\\mtn_10092017.csv"));
		String line="";
		int totalCount=0;
		int longCodeBalCount=0;
		int longfundtransCount=0;
		int longCodebal=0;
		int shortCodebal=0;
		int shortcardless=0;
		int shortdespin=0;
		int shortfundtrans=0;
		int shortfundtransother=0;
		int shortmpay=0;
		int shortgetacc=0;
		int longmpay=0;
		int longfundother=0;
		int longpaybill=0;
		int justcallLong=0;
		int longcustservice=0;
		int longmini=0;
		int longchangepin=0;
		int longopenacc=0;
		int longudateprim=0;
		int returncall=0;
		int casual=0;
		int longcustcardless=0;
					while ((line=br.readLine())!=null) {
						totalCount++;
						//System.out.println(line);
						String [] lines=line.split(",");
						if(lines.length>1)
						{
							String str = lines[1].trim();
							if(str.startsWith("null"))
							{
								returncall++;
							}
							else if(str.equals("*826#"))
							{
								justcallLong++;
							}
							else if( str.equals("*826#[CUSTOMERBYAIRTIME-ROUTE_TO_CLICKTELL]"))
							{
								longCodeBalCount++;
							}
							else if(str.indexOf("CUST_FUND_TRANSFER")>0)
							{
								longfundtransCount++;
							}
							else if(str.indexOf("BALANCE_ENQUIRY")>0)
							{
								longCodebal++;
							}
							else if(str.indexOf("OTHER_BANKS")>0)
							{
								longfundother++;
							}
							else if(str.indexOf("PAYBILL_CATAGIROYS")>0 || str.indexOf("BILLER")>0 )
							{
								longpaybill++;
							}
							else if(str.indexOf("MPAY-GETACC")>0)
							{
								longmpay++;
							}
							else if(str.indexOf("CUST_CARD_LESS")>0)
							{
								longcustcardless++;
							}
							else if(str.indexOf("CUSTOMER_OTHER_SERVICES")>0)
							{
								longcustservice++;
							}
							else if(str.indexOf("MINI_STMT_GETACC")>0)
							{
								longmini++;
							}
							else if(str.indexOf("CHANGE_PIN")>0)
							{
								longchangepin++;
							}
							else if(str.indexOf("UPDATE_PRIM_ACC")>0)
							{
								longudateprim++;
							}
							else if(str.indexOf("OPEN_EXT_ACCOUNT")>0)
							{
								longopenacc++;
							}
							else if(str.indexOf("STCODE-BALENQRY")>0)
							{
								shortCodebal++;
							}
							
							else if(str.indexOf("STCODE-CARDLESS")>0)
							{
								shortcardless++;
							}
							else if(str.indexOf("STCODE-DESIREPIN")>0)
							{
								shortdespin++;
							}
							else if(str.indexOf("STCODE-FUNDTRANS")>0)
							{
								shortfundtrans++;
							}
							else if(str.indexOf("STCODE-FUNDTRANS-NIPENQUIRY")>0)
							{
								shortfundtransother++;
							}
							else if(str.indexOf("STCODE-MPAY-SAME")>0)
							{
								shortmpay++;
							}
							else
							{
								System.out.println(str);
								//System.out.println(str.length());
								
							}
							
							}
						else
						{
							casual++;
						}
						}
					System.out.println("Long Code  just Call :"+justcallLong);
					System.out.println("Long Code buy AirTime :"+longCodeBalCount);
					System.out.println("Long Code  Fund Transfer :"+longfundtransCount);
					System.out.println("Long Code  Balance :"+longCodebal);
					System.out.println("Long Code  mpay :"+longmpay);
					System.out.println("Long Code  fundtransother :"+longfundother);
					System.out.println("Long Code  paybill :"+longpaybill);
					
					System.out.println("Long Code  custservice :"+longcustservice);
					System.out.println("Long Code  ministatement :"+longmini);
					System.out.println("Long Code  changpin :"+longchangepin);
					System.out.println("Long Code  openacc :"+longopenacc);
					System.out.println("Long Code  updateprime :"+longudateprim);
					System.out.println("Long Code  returncall :"+returncall);
					System.out.println("Long Code  returncall :"+casual);
					System.out.println("Long Code  longcustcardless :"+longcustcardless);
					
					
					System.out.println("Short Code buy Balance :"+shortCodebal);
					System.out.println("Short Code buy Cardless :"+shortcardless);
					System.out.println("Short Code buy pinchange :"+shortdespin);
					System.out.println("Short Code buy fundtransfer :"+shortfundtrans);
					System.out.println("Short Code buy fundtransferother :"+shortfundtransother);
					System.out.println("Short Code buy mpay :"+shortmpay);
					System.out.println("Short Code buy getaccount :"+shortgetacc);
					//*826*5#
					System.out.println("\nTotal Count :"+totalCount+"\n");
					int shorttotal =shortCodebal+shortcardless+shortdespin+shortfundtrans+shortfundtransother+shortmpay+justcallLong
							+longcustservice+longmini+longchangepin+longopenacc+longudateprim+returncall+longcustcardless+shortgetacc;
					int longtotal=longCodeBalCount+longfundtransCount+longCodebal+longmpay+longfundother+longpaybill;
					int intotal =shorttotal+longtotal+casual;
					System.out.println("Total Incount:"+(intotal));
					System.out.println("remaining:"+(totalCount-intotal));
					
					br.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
		finally {
			try {
				br.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
}
