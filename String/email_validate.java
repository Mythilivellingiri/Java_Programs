package String;
import java.util.*;

public class email_validate {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String email=sc.nextLine();
		if(email.matches("[a-z0-9]+@[a-z]+\\.[a-z]{2,}")) {
			System.out.println("Valid Email");
		}else {
			System.out.println("Invalid Email");
		}

	}

}
