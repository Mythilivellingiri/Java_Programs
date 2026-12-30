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
		System.out.println("Cat can meow");
	}
}

class puppy extends Dog{
	void weep() {
		System.out.println("Puppy weeps");
	}
}


public class Hybird_Inheritance {

	public static void main(String[] args) {
		puppy p=new puppy();
		p.weep();
		p.bark();
		p.eat();
		
		cat c=new cat();
		c.meow();
		c.eat();

	}

}
