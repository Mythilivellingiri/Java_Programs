package number;

public class print_digit_with_space {

	public static void main(String[] args) {
		int num=56789;
		int rev=0;
		int digit=0;
		while(num>0) {
			digit=num%10;
			rev=rev*10+digit;
			num=num/10;
		}
		int d=0;
		while(rev>0) {
			d=rev%10;
			System.out.print(d+" ");
			rev=rev/10;
		}
		

	}

}
