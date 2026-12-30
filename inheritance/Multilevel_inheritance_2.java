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

class puppy extends Dog{
	void weep() {
		System.out.println("Puppy weeps");
	}
}


public class Multilevel_inheritance_2 {

	public static void main(String[] args) {
		puppy p=new puppy();
		p.weep();
		p.bark();
		p.eat();

	}

}
