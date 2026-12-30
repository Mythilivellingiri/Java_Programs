package inheritance;

class Animal{
	void eat() {
		System.out.println("Dog is eatting");
	}
}

class Dog extends Animal{
	void bark() {
		System.out.println("The dog is barking");
	}
}

class cat extends Animal{
	void meow() {
		System.out.println("cat can meows");
	}
}


public class Hierarical_Inheritance {

	public static void main(String[] args) {
		Dog d1=new Dog();
		d1.bark();
		d1.eat();
		cat c1=new cat();
		c1.meow();
		c1.eat();
		

	}

}
