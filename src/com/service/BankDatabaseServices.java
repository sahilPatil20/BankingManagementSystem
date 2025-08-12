package com.service;

import java.util.regex.Pattern;

import com.entity.Account;
import com.repository.BankRepository;
import com.util.ScannerUtil;

public class BankDatabaseServices {
	private static BankRepository repo = new BankRepository();
	private static int transactionID;
	
	public void createAccount(Account acc) {
			setName(acc);
			setAge(acc);
			setMobNo(acc);
			setAdhrNo(acc);
			setType(acc);
			setBalance(acc);
			repo.createAccount(acc);
	}
	
	void setName(Account acc) {
		ScannerUtil.scanner.nextLine();
		System.out.print("Enter your Name : ");
		String name = ScannerUtil.scanner.nextLine().trim();
		if(Pattern.matches("^[A-Za-z]+\\s+[A-Za-z]+$", name)) { 
			acc.setAccountHolderName(name);
		} else {
			System.out.println("Invalid name! Please enter First and Last name using only alphabets.");
			setName(acc);
			ScannerUtil.scanner.nextLine();
		}
	}
	
	void setAge(Account acc) {
		System.out.print("Enter your Age : ");
		String age = ScannerUtil.scanner.next();
		if(Pattern.matches("^(1[89]|[2-9][0-9]|100)$", age)) {
			acc.setAge(Integer.parseInt(age));
		} else {
			System.out.println("Invalid age! Please enter age more than 18 or enter correct sequence!!!");
			setAge(acc);
		}
	}
	
	void setMobNo(Account acc) {
		System.out.print("Enter your Mobile no. : ");
		String mobNo = ScannerUtil.scanner.next();
		if(Pattern.matches("^[0-9]{10}"  , mobNo)) {
			acc.setMobNo(Long.parseLong(mobNo));
		} else {
			System.out.println("Invalid Input! Please enter your number correctly...");
			setMobNo(acc);
		}
	}
	
	void setAdhrNo(Account acc) {
		System.out.print("Enter your Aadhar Card no. : ");
		String adhrNo = ScannerUtil.scanner.next();
		if(Pattern.matches("^[0-9]{12}"  , adhrNo)) {
			acc.setAadharNo(Long.parseLong(adhrNo));
		} else {
			System.out.println("Invalid Input! Please enter your number correctly... \n format (12345678901)");
			setAdhrNo(acc);
		}
	}
	
	void setType(Account acc) {
		System.out.println("Enter your Account Type \n \t Press 1 for Current \n \t Press 2 for Savings");
		int type = ScannerUtil.scanner.nextInt();
		if(type == 1) {
			acc.setAccountType("Current");
		} else if (type == 2){
			acc.setAccountType("Savings");
		} else {
			System.out.println("Invalid Input! Please enter correct account type...");
			setType(acc);
		}
	}
	
	void setBalance(Account acc) {
		System.out.println("Do you want to Deposit Amount to your Account?");
		System.out.println("If no please enter '0'");
		String balance = ScannerUtil.scanner.next();
		if(Pattern.matches("^[0-9]+(\\.[0-9]{1,2})?$", balance)) {
			acc.setBalance(Double.parseDouble(balance));
		} else {
			System.out.println("Invalid Input! Limit exceed ₹1,00,000");
			setBalance(acc);
		}
	}
	
	public Account getAccountID() {
		System.out.print("Enter Account Number : ");
		String accNo = ScannerUtil.scanner.next();
		Account acc = repo.getObject(accNo);
		return acc;
	}
	
	public void displayAccountDetials() {
		Account acc = getAccountID();
		if(acc == null) {
			return;
		}
		System.out.println("Account Number : " + acc.getAccountID());
		System.out.println("Account Holder Name : " + acc.getAccountHolderName());
		System.out.println("Account Holder Mobile Number : " + acc.getMobNo());
		System.out.println("Account Holder Aadhar Number : " + acc.getAadharNo());
	}
	
	public void depositMoney() {
		Account acc = getAccountID();
		if(acc == null) {
			return;
		}
		System.out.print("Enter Amount : " );
		double money = ScannerUtil.scanner.nextDouble();
		double balance = acc.getBalance();
		acc.setBalance(balance + money);
		addTransaction(acc, "Deposit", money);
		System.out.println("Money Deposited Successfully!!!");
	}
	
	public void withDraw() {
		Account acc = getAccountID();
		if(acc == null) {
			return;
		}
		System.out.print("Enter Amount : " );
		double money = ScannerUtil.scanner.nextDouble();
		if (money > acc.getBalance()) {
			System.out.println("Insufficent Balance!!!");
		} else {
			acc.setBalance(acc.getBalance() - money);
			System.out.println("Amount Withdrawn!!!");
			addTransaction(acc, "WithDraw", money);
			System.out.println("Avaliable Balance : Rs. " + acc.getBalance());
		}
	}
	
	public void checkBalance() {
		Account acc = getAccountID();
		if(acc == null) {
			return;
		}
		System.out.println("Current Balance : Rs. " + acc.getBalance());
	}
	
	public void addTransaction(Account acc, String type, double money) {
		acc.setTransactionID(++transactionID);
		System.out.print("Enter Date format(DD-MM--YYYY) :");
		acc.setDate(ScannerUtil.scanner.next());
		acc.setAmount(money);
		acc.setTransactionType(type);
	}
	
	public void viewTransaction() {
		Account acc = getAccountID();
		if(acc == null) {
			return;
		}
		System.out.println("ID Amount   Type     Date");
		System.out.println(acc.getTransactionID() + " " + acc.getAmount() + " " + acc.getTransactionType() + " " + acc.getDate());
	}
}