package hi.java;

public class break_continue {

	public static void main(String[] args) {
		for(int i=1;i<=5;i++) {
			if(i==3) {
				continue;
			}
			else if(i==4) {
				break;
			}
			else {
				System.out.println(i);
			}
		}

	}

}
