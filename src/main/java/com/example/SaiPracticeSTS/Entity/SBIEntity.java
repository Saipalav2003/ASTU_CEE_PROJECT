package com.example.SaiPracticeSTS.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sbi")
public class SBIEntity {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@Column(name = "InrNo")
	private String InrNo;
	
	@Column(name = "AppNo")
	private Long AppNo;
	
	@Column(name = "CustomerID")
	private String CustomerID;
	
	@Column(name = "c_ammount")
	private String c_ammount;
	
	@Column(name = "payment_Subdate")
	private String payment_Subdate;
	
	@Column(name = "paystatus")
	private String paystatus;
	
	@Column(name = "flg")
	private String flg;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getInrNo() {
		return InrNo;
	}

	public void setInrNo(String inrNo) {
		InrNo = inrNo;
	}

	public Long getAppNo() {
		return AppNo;
	}

	public void setAppNo(Long appNo) {
		AppNo = appNo;
	}

	public String getCustomerID() {
		return CustomerID;
	}

	public void setCustomerID(String customerID) {
		CustomerID = customerID;
	}

	public String getC_ammount() {
		return c_ammount;
	}

	public void setC_ammount(String c_ammount) {
		this.c_ammount = c_ammount;
	}

	public String getPayment_Subdate() {
		return payment_Subdate;
	}

	public void setPayment_Subdate(String payment_Subdate) {
		this.payment_Subdate = payment_Subdate;
	}

	public String getPaystatus() {
		return paystatus;
	}

	public void setPaystatus(String paystatus) {
		this.paystatus = paystatus;
	}

	public String getFlg() {
		return flg;
	}

	public void setFlg(String flg) {
		this.flg = flg;
	}
	
	
}
