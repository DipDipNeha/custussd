package com.pscs.moneyx.clickatel.bean;

public class transactResultBeen {

	private String clientTxnRef;
	private String raasTxnRef;
	private String reserveFundsTxnRef;
	private String responseCode;
	private String timestamp;
	public String getClientTxnRef() {
		return clientTxnRef;
	}
	public void setClientTxnRef(String clientTxnRef) {
		this.clientTxnRef = clientTxnRef;
	}
	public String getRaasTxnRef() {
		return raasTxnRef;
	}
	public void setRaasTxnRef(String raasTxnRef) {
		this.raasTxnRef = raasTxnRef;
	}
	public String getReserveFundsTxnRef() {
		return reserveFundsTxnRef;
	}
	public void setReserveFundsTxnRef(String reserveFundsTxnRef) {
		this.reserveFundsTxnRef = reserveFundsTxnRef;
	}
	public String getResponseCode() {
		return responseCode;
	}
	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}
	public String getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}
	
}
