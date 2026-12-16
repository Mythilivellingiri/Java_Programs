package digit_extraction_program;

import java.util.Scanner;

public class fibonacci {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the term : ");
		int num=sc.nextInt();
		int a=0;
		int b=1;
		int c;
		System.out.println("Fibonacci series ");
		for(int i=0;i<=num;i++) {
			System.out.println(a);
			c=a+b;
			a=b;
			b=c;
			
			
		}

	}

}
