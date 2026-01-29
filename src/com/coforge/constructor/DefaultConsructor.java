package com.coforge.constructor;

class Car {
	
	//constructor 
	public Car() {
		System.out.println("This is default constructor of class Car");
	}
	
	//method
	public void method() {
		System.out.println("Car class method");
	}
}

public class DefaultConsructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Car obj = new Car();
		obj.method();
		

	}

}
