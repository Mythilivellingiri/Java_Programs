package String;

public class Search_char {

	public static void main(String[] args) {
		String s="Hello";
		char find='e';
		boolean found=false;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==find) {
				found=true;
				break;
			}
		}
		if(found) {
			System.out.println("Found");
		}else {
			System.out.println("Not found");
		}

	}

}
