package hi.java;
import java.util.*;
public class swap_without_temp {

	public static void main(String[] args) {
		int a,b;
		Scanner sc=new Scanner(System.in);
		a=sc.nextInt();
		b=sc.nextInt();
		a=a^b;
		b=a^b;
		a=a^b;
		System.out.println("a : "+a+" b : "+b);
		sc.close();

	}

}
