package digit_extraction_program;
import java.util.*;

public class factorial {

	public static void main(String[] args) {
		int num;
		int digit=1;
		Scanner sc=new Scanner(System.in);
		num=sc.nextInt();
		for(int i=1;i<=num;i++) {
			digit=digit*i;
		}
		System.out.println(digit);
		

	}

}
