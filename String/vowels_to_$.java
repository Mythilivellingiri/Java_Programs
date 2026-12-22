package String;

public class vowels_to_$ {

	public static void main(String[] args) {
		String str="madam";
		String rep="";
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') {
				rep=rep+"$";
			}else {
				rep=rep+ch;
			}
			
		}
		System.out.println(rep);
		
		//using regular expression
		String s="Hello";
		String result=s.replaceAll("[^aeiouAEIOU]","\\$");
		System.out.println(result);
	}

}
