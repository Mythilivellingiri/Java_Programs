package number;

public class harshad_number {

	public static void main(String[] args) {
		int num=21;
		int sum=0;
		while(num>0) {
			int digit=num%10;
			sum=sum+digit;
			num=num/10;
		}
		if(num%sum==0) {
			System.out.println("The number is harshad number");
		}else {
			System.out.println("The number is not harshad number");
		}

	}

}
