package com.pscs.moneyx.clickatel.bean;

public class DSADetails {
	
	//EMPNO,USERID,BRANCH_DETAILS,DAILY_AMT,DAILY_TXN,PER_AMT
	private String empNo;
	private String userId;
	private String branchDetails;
	private long dailyAmoutlimit;
	private int dailyTransactionLimit;
	private long perTransactionAmountLimit;
	private String rmCode;
	
	public String getRmCode() {
		return rmCode;
	}
	public void setRmCode(String rmCode) {
		this.rmCode = rmCode;
	}
	public String getEmpNo() {
		return empNo;
	}
	public void setEmpNo(String empNo) {
		this.empNo = empNo;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getBranchDetails() {
		return branchDetails;
	}
	public void setBranchDetails(String branchDetails) {
		this.branchDetails = branchDetails;
	}
	public long getDailyAmoutlimit() {
		return dailyAmoutlimit;
	}
	public void setDailyAmoutlimit(long dailyAmoutlimit) {
		this.dailyAmoutlimit = dailyAmoutlimit;
	}
	public int getDailyTransactionLimit() {
		return dailyTransactionLimit;
	}
	public void setDailyTransactionLimit(int dailyTransactionLimit) {
		this.dailyTransactionLimit = dailyTransactionLimit;
	}
	public long getPerTransactionAmountLimit() {
		return perTransactionAmountLimit;
	}
	public void setPerTransactionAmountLimit(long perTransactionAmountLimit) {
		this.perTransactionAmountLimit = perTransactionAmountLimit;
	}
	
	

}
