package com.coforge.constructor;

public class WebsiteAssignment {
	
	String webName;
	int webAge;
	
	//constructor
	WebsiteAssignment(String webName, int webAge) {
		this.webName = webName;
		this.webAge = webAge;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebsiteAssignment obj1 = new WebsiteAssignment("Larry Page and Sergey Brin", 28);
		WebsiteAssignment obj2 = new WebsiteAssignment("https://www.google.com/", 28);
		
		//accessing the data through reference
		System.out.println(obj1.webName+ " " +obj1.webAge);
		System.out.println(obj2.webName+ " " +obj2.webAge);
	}

}
