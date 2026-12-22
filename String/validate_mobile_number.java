package String;
import java.util.*;

public class validate_mobile_number {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String p_num=sc.nextLine();
		if(p_num.matches("[0-9]{10}")) {
			System.out.println("Valid number");
		}else {
			System.out.println("Invalid number");
		}

	}

}
