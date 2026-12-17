package array;
import java.util.*;

public class user_input {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int arr[]=new int[num];
		System.out.println("Enter value :");
		for(int i=0;i<num;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<num;i++) {
			System.out.print(arr[i]+" ");
		}
		

	}

}
