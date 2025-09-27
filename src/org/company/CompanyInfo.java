package org.company;

import org.client.Client;

public class CompanyInfo extends Client {
	private void companyName() {
		
     System.out.println("company name is ABC");
	}


public static void main(String[] args) {
	CompanyInfo c = new CompanyInfo();
	c.companyName();
	c.clientName();
	
}
}
