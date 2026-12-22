package String;

public class String_immutable {

	public static void main(String[] args) {
		//it can concat the new string but does not modify the new string
		String s="Hello";
		s=s.concat("World");
		System.out.println(s);
	}

}
