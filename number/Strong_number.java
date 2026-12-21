package number;

public class Strong_number {

	public static void main(String[] args) {
		int num=145;
		int temp=num;
		int digit=0;
		int sum=0;
		while(num>0) {
			digit=num%10;
			num=num/10;
			int fact=1;
			for(int i=1;i<=digit;i++) {
				fact=fact*i;
			}
			sum+=fact;	
		}
		if(temp==sum) {
			System.out.println("the given number is strong number");
		}else {
			System.out.println("the given number is not strong number");
		}
		

	}

}
