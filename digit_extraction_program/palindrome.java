package digit_extraction_program;
import java.util.*;

public class palindrome {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int temp=num;
		int reverse=0;
		while(num>0) {
			int digit=num%10;
			reverse=reverse*10+digit;
			num=num/10;
		}
		if(reverse==temp) {
			System.out.println(temp+" is Palindrome");
		}
		else {
			System.out.println(temp+" is NOT Palindrome");
		}
		sc.close();

	}

}
