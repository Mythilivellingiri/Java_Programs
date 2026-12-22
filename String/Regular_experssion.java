package String;
import java.util.regex.*;
public class Regular_experssion {

	public static void main(String[] args) {
		String s="Hello123";
		//+ means one or more time digits or characters
		//*means 0 or more
		//pattern used to search
		Pattern p=Pattern.compile("[a-z]+");
		//matcher helps to check whether entrie string match(compare)
		Matcher m=p.matcher(s);
		//find is used as a method
		if(m.find()) {
			System.out.println("Number found: "+m.group());
			
		}
		
	}

}
