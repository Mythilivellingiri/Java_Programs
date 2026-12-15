package hi.java;
import java.util.*;
import java.util.Scanner;
public class odd_or_even {

	public static void main(String[] args) {
		int num;
		Scanner sc=new Scanner(System.in);
		num=sc.nextInt();
		String result=(num%2==0)?"Even":"Odd";
		System.out.println(num+" is "+result);
		sc.close();
		

	}

}
