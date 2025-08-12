package com.entity;

import lombok.Data;

@Data
public class Account extends Transaction{
	private String accountID;
	private String accountHolderName;
	private double balance;
	private String accountType;
	private int age;
	private long mobNo;
	private long aadharNo;
	private int pin;
}
