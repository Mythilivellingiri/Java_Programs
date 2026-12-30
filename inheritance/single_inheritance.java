package inheritance;

class Animal{//super class
	void eat() {
		System.out.println("Animal is eating");
	}	
}

class Dog extends Animal{//sub class
	void bark() {
		System.out.println("Dog is barking");
	}	
}


public class single_inheritance {

	public static void main(String[] args) {
		Dog d=new Dog();
		d.eat();
		d.bark();

	}

}
