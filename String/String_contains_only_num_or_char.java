package String;

public class String_contains_only_num_or_char {

	public static void main(String[] args) {
		String num="12345";
		if(num.matches("[0-9]+")) {
			System.out.println("It contains only number");
		}else {
			System.out.println("It contains not only number");
		}
		String name="Mythili";
		if(name.matches("[a-zA-Z]+")) {
			System.out.println("It contains only Character");
		}else {
			System.out.println("It contains not only Character");
		}
		

	}

}
