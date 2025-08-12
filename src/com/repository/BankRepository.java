package com.repository;

import com.entity.Account;
import com.util.ScannerUtil;

public class BankRepository {
	private static Account account[];
	private static int index;

	static {
		account = new Account[100];
	}

	public void createAccount(Account acc) {
		account[index++] = acc;
		acc.setAccountID("10020030" + index);
		System.out.println("Account Number  : " + acc.getAccountID());
		System.out.print("Set your Account Pin : \n Enter any 4 digit number : ");
		int pin = ScannerUtil.scanner.nextInt(); 
		acc.setPin(pin);
		System.out.println("Account Created Successfully!!!");
	}

	public Account getObject(String accNo) {
		for (int i = 0; i < account.length; i++) {
			
			if (account[i] != null && account[i].getAccountID().equals(accNo)) {
			
				System.out.println("Enter your Account Type : ");
				System.out.println("\t Press 1 for Current");
				System.out.println("\t Press 2 for Savings");
				int type = ScannerUtil.scanner.nextInt();
				String accType = null;
				
				if (type == 1) {
					accType = "Current";
				} else {
					accType = "Savings";
				}
				
				System.out.print("Enter your PIN : ");
				int pin = ScannerUtil.scanner.nextInt();
				
				if (account[i].getPin() == pin) {
					if (account[i].getAccountType().equals(accType)) {
						return account[i];
					} else {
						System.out.println("Invalid Account Type");
					}
				} else {
					System.out.println("Invalid Pin");
					return null;
				}
				
			}
		}
		System.out.println("Account Not Found!!");
		return null;
	}

}