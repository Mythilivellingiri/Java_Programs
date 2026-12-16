package digit_extraction_program;
import java.util.*;

public class sum_of_factorial {

	public static void main(String[] args) {
		int num;
		int sum=0;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the count :");
		num=sc.nextInt();
		for(int i=1;i<=num;i++) {
			System.out.println("Enter the value :");
			int n=sc.nextInt();
			int fact=1;
			for(int j=1;j<=n;j++) {
				fact=fact*j;
			}
			sum=sum+fact;
			
		}
		System.out.println(sum);
		

	}

}