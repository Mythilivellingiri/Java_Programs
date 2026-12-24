package String;
import java.util.*;

public class Wild_card_string {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String p=sc.nextLine();
		String regex=p.replace("?", ".").replace("*", ".*");
		if(s.matches(regex)) {
			System.out.println("Match");
		}
		else {
			System.out.println("No Match");
		}
		

	}

}