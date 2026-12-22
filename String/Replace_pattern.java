package String;

public class Replace_pattern {

	public static void main(String[] args) {
		String s="Hello+123*@56";
		String result=s.replaceAll("[^a-zA-Z0-9]"," ");
		System.out.println(result);

	}

}
