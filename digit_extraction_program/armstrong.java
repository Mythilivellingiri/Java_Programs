package digit_extraction_program;

import java.util.*;

public class armstrong {

	public static void main(String[] args) {
		int num;
		Scanner sc =new Scanner(System.in);
		num=sc.nextInt();
		int temp=num;
		int arm=0;
		while(num>0) {
			int d=num%10;
			arm=(d*d*d)+arm;
			num=num/10;
		}
		if(arm==temp) {
			System.out.println(temp+ " is an Armstrong number");
		}
		else {
			System.out.println(temp+ " is NOT an Armstrong number");
		}
		sc.close();
		

	}

}
