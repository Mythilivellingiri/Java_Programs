package Polymorphism;
class Animal{
	void sound() {
		System.out.println("Animal makes sound");
	}
}

class Dog extends Animal{
	@Override
	void sound() {
		System.out.println("Dog barks");
	}
}

class Cat extends Animal{
	@Override
	void sound() {
		System.out.println("Cat meows");
	}
}

public class Run_time_polymorphism {

	public static void main(String[] args) {
		Dog d=new Dog();
		d.sound();
		Cat c=new Cat();
		
		

	}

}
