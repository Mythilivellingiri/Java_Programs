package hi.java;
import java.util.*;

public class swap {

	public static void main(String[] args) {
		int a,b,temp;
		Scanner sc = new Scanner(System.in);
		a=sc.nextInt();
		b=sc.nextInt();
		temp=a;
		a=b;
		b=temp;
		System.out.println("a :" + a + " b :"+ b);
		sc.close();
	}

}
