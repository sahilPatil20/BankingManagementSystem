package com.service;

import com.entity.Account;
import com.util.ScannerUtil;

public class BankServices {
	private static BankDatabaseServices Sbi = new BankDatabaseServices();

	public void startApplication() {
		System.out.println("\n \t Welcome to State Bank of INDIA (SBI)");

		while (true) {
			System.out.println("\t 1. Create Account");
			System.out.println("\t 2. View Account Details");
			System.out.println("\t 3. Deposit Money");
			System.out.println("\t 4. Withdraw Money");
			System.out.println("\t 5. Check Balance");
			System.out.println("\t 6. View Transaction");
			System.out.println("\t 7. Logout");
			System.out.println();
			System.out.print("Enter a choice : ");
			int choice = ScannerUtil.scanner.nextInt();

			if (choice == 1) {
				Account acc = new Account();
				Sbi.createAccount(acc);
			} else if (choice == 2) {
				Sbi.displayAccountDetials();
			} else if (choice == 3) {
				Sbi.depositMoney();
			} else if (choice == 4) {
				Sbi.withDraw();
			} else if (choice == 5) {
				Sbi.checkBalance();
			} else if (choice == 6) {
				Sbi.viewTransaction();
			} else if (choice == 7) {
				System.out.println("Thank you for Banking with US!!!!");
				System.out.println("Logging Out");
				ScannerUtil.scanner.close();
				break;
			} else {
				System.out.println("Please enter a VALID choice");
			}
			System.out.println();
		}
		System.out.println("Logged Out!!!");
	}
}
