package hi.java;
import java.util.*;
public class odd_or_even2 {

	public static void main(String[] args) {
		int num;
		Scanner sc=new Scanner(System.in);
		num=sc.nextInt();
		if(num%2==0) {
			System.out.println("The given number is even");
		}
		else {
			System.out.println("The given number is odd");
		}
		sc.close();

	}

}
