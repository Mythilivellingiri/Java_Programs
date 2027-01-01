package Polymorphism;
class Animal{
	void sound() {
		System.out.println("Animal makes sound");
	}
}

class Dog extends Animal{
	void sound() {
		System.out.println("Dog barks");
	}
}

class Cat extends Animal{
	void sound() {
		System.out.println("Cat meows");
	}
}

public class Example_polymorphism {

	public static void main(String[] args) {
		Animal a;//one reference object for all classes
		a=new Dog();//points the dog object
		a.sound();
		a=new Cat();
		a.sound();

	}

}
