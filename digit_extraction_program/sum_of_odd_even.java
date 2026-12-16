package digit_extraction_program;
import java.util.*;

public class sum_of_odd_even {

	public static void main(String[] args) {
		int even=0;
		int odd=0;
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		System.out.println("EVEN NUMBER");
		for(int i=1;i<=num;i++) {
			if(i%2==0) {
				System.out.println(i);
				even=even+i;
				
			}	
		}
		System.out.println("SUM OF EVEN NUMBERS : "+even);
		
		System.out.println("ODD NUMBER");
		for(int i=1;i<num;i++) {
			if(i%2!=0) {
				System.out.println(i);
				odd=odd+i;
			}	
		}
		System.out.println("SUM OF ODD NUMBERS : "+odd);
		sc.close();
	}
}