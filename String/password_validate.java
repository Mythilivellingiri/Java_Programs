package String;
import java.util.*;

public class password_validate {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String pass=sc.nextLine();
		//"(
		if(pass.matches("[a-zA-Z0-9@#%_!]{8,}")) {
			System.out.println("Password contains letters,numbers,special character");
		}else {
			System.out.println("Password not contains letters,numbers,special character");
		}

	}

}
