package digit_extraction_program;

import java.util.*;

public class multipulation {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		System.out.println("Multipulation table");
		for(int i=1;i<=10;i++) {
			System.out.println(i+" x "+num+" = "+i*num);
		}
		sc.close();
	}
}