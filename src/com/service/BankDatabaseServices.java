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
		System.out.println("✅ Account Created Successfully!");
	}

	void setName(Account acc) {
		ScannerUtil.scanner.nextLine(); // clear buffer
		while (true) {
			System.out.print("Enter your Name (First and Last): ");
			String name = ScannerUtil.scanner.nextLine().trim();
			if (Pattern.matches("^[A-Za-z]+\\s+[A-Za-z]+$", name)) {
				acc.setAccountHolderName(name);
				break;
			}
			System.out.println("❌ Invalid name! Please enter First and Last name using only alphabets.");
		}
	}

	void setAge(Account acc) {
		while (true) {
			System.out.print("Enter your Age : ");
			String age = ScannerUtil.scanner.next();
			if (Pattern.matches("^(1[89]|[2-9][0-9]|100)$", age)) {
				acc.setAge(Integer.parseInt(age));
				break;
			}
			System.out.println("❌ Invalid age! Must be 18 or above.");
		}
	}

	void setMobNo(Account acc) {
		while (true) {
			System.out.print("Enter your Mobile no. : ");
			String mobNo = ScannerUtil.scanner.next();
			if (Pattern.matches("^[0-9]{10}$", mobNo)) {
				acc.setMobNo(Long.parseLong(mobNo));
				break;
			}
			System.out.println("❌ Invalid Input! Please enter exactly 10 digits.");
		}
	}

	void setAdhrNo(Account acc) {
		while (true) {
			System.out.print("Enter your Aadhar Card no. : ");
			String adhrNo = ScannerUtil.scanner.next();
			if (Pattern.matches("^[0-9]{12}$", adhrNo)) {
				acc.setAadharNo(Long.parseLong(adhrNo));
				break;
			}
			System.out.println("❌ Invalid Input! Please enter exactly 12 digits.");
		}
	}

	void setType(Account acc) {
		while (true) {
			System.out.println("Enter your Account Type \n \t Press 1 for Current \n \t Press 2 for Savings");
			int type = ScannerUtil.scanner.nextInt();
			if (type == 1) {
				acc.setAccountType("Current");
				break;
			} else if (type == 2) {
				acc.setAccountType("Savings");
				break;
			}
			System.out.println("❌ Invalid Input! Please enter correct account type...");
		}
	}

	void setBalance(Account acc) {
		while (true) {
			System.out.print("Enter initial deposit (0 if none): ");
			String balance = ScannerUtil.scanner.next();
			if (Pattern.matches("^[0-9]+(\\.[0-9]{1,2})?$", balance)) {
				double amount = Double.parseDouble(balance);
				if (amount <= 100000) {
					acc.setBalance(amount);
					break;
				}
			}
			System.out.println("❌ Invalid Input! Amount should be ≤ ₹1,00,000");
		}
	}

	public Account getAccountID() {
		System.out.print("Enter Account Number : ");
		String accNo = ScannerUtil.scanner.next();
		Account acc = repo.getObject(accNo);
		if (acc == null) {
			System.out.println("❌ Account not found!");
		}
		return acc;
	}

	public void displayAccountDetails() {
		Account acc = getAccountID();
		if (acc == null)
			return;

		System.out.println("\n--- Account Details ---");
		System.out.println("Account Number        : " + acc.getAccountID());
		System.out.println("Account Holder Name   : " + acc.getAccountHolderName());
		System.out.println("Mobile Number         : " + acc.getMobNo());
		System.out.println("Aadhar Number         : " + acc.getAadharNo());
		System.out.println("Account Type          : " + acc.getAccountType());
		System.out.printf("Balance               : ₹%.2f%n", acc.getBalance());
	}

	public void depositMoney() {
		Account acc = getAccountID();
		if (acc == null)
			return;

		System.out.print("Enter Amount to Deposit: ₹");
		double money = ScannerUtil.scanner.nextDouble();
		acc.setBalance(acc.getBalance() + money);
		addTransaction(acc, "Deposit", money);
		System.out.println("✅ Money Deposited Successfully!");
	}

	public void withDraw() {
		Account acc = getAccountID();
		if (acc == null)
			return;

		System.out.print("Enter Amount to Withdraw: ₹");
		double money = ScannerUtil.scanner.nextDouble();
		if (money > acc.getBalance()) {
			System.out.println("❌ Insufficient Balance!");
		} else {
			acc.setBalance(acc.getBalance() - money);
			addTransaction(acc, "Withdraw", money);
			System.out.println("✅ Amount Withdrawn!");
			System.out.printf("Available Balance: ₹%.2f%n", acc.getBalance());
		}
	}

	public void checkBalance() {
		Account acc = getAccountID();
		if (acc == null)
			return;
		System.out.printf("💰 Current Balance: ₹%.2f%n", acc.getBalance());
	}

	public void addTransaction(Account acc, String type, double money) {
		acc.setTransactionID(++transactionID);
		System.out.print("Enter Date format (DD-MM-YYYY) : ");
		acc.setDate(ScannerUtil.scanner.next());
		acc.setAmount(money);
		acc.setTransactionType(type);
	}

	public void viewTransaction() {
		Account acc = getAccountID();
		if (acc == null)
			return;

		System.out.println("\n--- Last Transaction ---");
		System.out.println("ID    Amount    Type       Date");
		System.out.printf("%d   ₹%.2f   %-10s %s%n", acc.getTransactionID(), acc.getAmount(), acc.getTransactionType(),
				acc.getDate());
	}
}
