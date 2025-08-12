package com.entity;

import lombok.Data;

@Data
public class Transaction {
	private int transactionID;
	private String date;
	private double amount;
	private String transactionType;
	
}
