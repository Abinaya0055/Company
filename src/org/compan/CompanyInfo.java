package org.compan;
//method overload
public class CompanyInfo {
	private void companyName() {
		System.out.println("Company Name is ABC Company");

	}
	
	private void companyName(int id) {
		System.out.println("Company id is "+id);

	}
	
	private void companyName(String location) {
		System.out.println("Company location is  "+location);

	}
	
	
	public static void main(String[] args) {
		CompanyInfo c = new CompanyInfo();
		c.companyName();
		c.companyName(234);
		c.companyName("europe");
	}
}
