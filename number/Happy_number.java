package number;

public class Happy_number {

	public static void main(String[] args) {
		int num=19;
		int digit=0;
		while(num>9) {
			int sum=0;
			while(num>0) {
				digit=num%10;
				sum=sum+digit*digit;
				num=num/10;
			}
			num=sum;
		}
		if(num==1) {
			System.out.println("The given number is Happy number");
		}else {
			System.out.println("The given number is NOT Happy number");
		}

	}

}
