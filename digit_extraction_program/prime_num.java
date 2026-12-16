package digit_extraction_program;
import java.util.*;

public class prime_num {

	public static void main(String[] args) {
		int num;
		int count=0;
		Scanner sc=new Scanner(System.in);
		num=sc.nextInt();
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
				count=count+1;
			}
		}
		if((num==2)) {
			System.out.println("It is prime");
		}
		else if(count==2) {
			System.out.println("It is prime");
			
		}
		else {
			System.out.println("It is not prime");
		}
		
	}
}



