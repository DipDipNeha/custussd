package com.pscs.moneyx.clickatel.bean;

public class ResponseBean {
private String type;
private String msg;
private Premium premium = null;
private String endofsession = null;
private String userdata = null;
private String msisdn = null;



public String getEndofsession() {
	return endofsession;
}
public void setEndofsession(String endofsession) {
	this.endofsession = endofsession;
}
public String getUserdata() {
	return userdata;
}
public void setUserdata(String userdata) {
	this.userdata = userdata;
}
public String getMsisdn() {
	return msisdn;
}
public void setMsisdn(String msisdn) {
	this.msisdn = msisdn;
}
public String getType() {
	return type;
}
public void setType(String type) {
	this.type = type;
}
public String getMsg() {
	return msg;
}
public void setMsg(String msg) {
	this.msg = msg;
}
public Premium getPremium() {
	return premium;
}
public void setPremium(Premium premium) {
	this.premium = premium;
}


}
