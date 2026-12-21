package number;

public class lucas_number {

	public static void main(String[] args) {
		int a=2;
		int b=1;
		int c=0;
		for(int i=0;i<10;i++) {
			System.out.print(a+" ");
			c=a+b;
			a=b;
			b=c;
			
		}

	}

}
