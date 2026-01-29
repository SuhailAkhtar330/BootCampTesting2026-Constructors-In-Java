package com.coforge.constructor;

class Vehicle {
	
	//constructor 1
	public Vehicle(int a, int b) {
		int c = a+b;
		System.out.println("Sum of constructor 1 is: "+c);
	}
	
	//constructor 2
	public Vehicle(double a, double b) {
		double c = a+b;
		System.out.println("Sum of constructor 2 is: "+c);
	}
	
	public void print() {
		System.out.println("Constructor overloading successfully");
	}
}

public class ParametrizedConstructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Vehicle first = new Vehicle(2,3);
		
		Vehicle second = new Vehicle(8.9, 5.8);
		
		first.print();
		

	}

}
