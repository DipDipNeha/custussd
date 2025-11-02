package com.pscs.moneyx.clickatel.bean;

public class ReserveFundRequest {
private String clientTxnRef;
private String raasTxnRef;
private int productId;
private int productType;
private long purchaseAmount;
private String sourceIdentifier;
private String targetIdentifier;
private int channelId;
private String channelName;
private String channelSessionId;
private String authCode;
private String timestamp;
private int amount;

public int getAmount() {
	return amount;
}
public void setAmount(int amount) {
	this.amount = amount;
}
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
public int getProductId() {
	return productId;
}
public void setProductId(int productId) {
	this.productId = productId;
}
public int getProductType() {
	return productType;
}
public void setProductType(int productType) {
	this.productType = productType;
}
public long getPurchaseAmount() {
	return purchaseAmount;
}
public void setPurchaseAmount(long purchaseAmount) {
	this.purchaseAmount = purchaseAmount;
}
public String getSourceIdentifier() {
	return sourceIdentifier;
}
public void setSourceIdentifier(String sourceIdentifier) {
	this.sourceIdentifier = sourceIdentifier;
}
public String getTargetIdentifier() {
	return targetIdentifier;
}
public void setTargetIdentifier(String targetIdentifier) {
	this.targetIdentifier = targetIdentifier;
}
/*public String getChannelId() {
	return channelId;
}
public void setChannelId(String channelId) {
	this.channelId = channelId;
}*/
public String getChannelName() {
	return channelName;
}
public int getChannelId() {
	return channelId;
}
public void setChannelId(int channelId) {
	this.channelId = channelId;
}
public void setChannelName(String channelName) {
	this.channelName = channelName;
}
public String getChannelSessionId() {
	return channelSessionId;
}
public void setChannelSessionId(String channelSessionId) {
	this.channelSessionId = channelSessionId;
}
public String getAuthCode() {
	return authCode;
}
public void setAuthCode(String authCode) {
	this.authCode = authCode;
}
public String getTimestamp() {
	return timestamp;
}
public void setTimestamp(String timestamp) {
	this.timestamp = timestamp;
}






}
