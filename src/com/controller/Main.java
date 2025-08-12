package com.controller;

import com.service.BankServices;

public class Main {
	private static BankServices services = new BankServices();
	
	public static void main(String[] args) {
		services.startApplication();
	}
}
