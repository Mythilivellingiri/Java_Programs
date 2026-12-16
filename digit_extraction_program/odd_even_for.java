package digit_extraction_program;

import java.util.*;

public class odd_even_for {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		System.out.println("EVEN NUMBER");
		for(int i=1;i<=num;i++) {
			if(i%2==0) {
				System.out.println(i);
			}	
		}
		System.out.println("ODD NUMBER");
		for(int i=1;i<num;i++) {
			if(i%2!=0) {
				System.out.println(i);
			}	
		}
		sc.close();
	}
}