package Polymorphism;

class Calculator{
	int add(int a,int b) {
		return a+b;
	}
	
	int add(int a,int b,int c) {
		return a+b+c;
	}
	
	double add(double a,double b) {
		return a+b;
	}
}
//method overloading

public class Compile_time_polymorphism {

	public static void main(String[] args) {
		Calculator c=new Calculator();
		System.out.println(c.add(2,3));
		System.out.println(c.add(2,3,10));
		System.out.println(c.add(2.0,3.0));

	}

}
