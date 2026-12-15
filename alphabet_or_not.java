package hi.java;
import java.util.*;

public class alphabet_or_not {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		char ch=sc.next().charAt(0);
		if((ch>='A'&&ch<='Z')||(ch>='a'&&ch<='z')){
			System.out.println(ch + " is Alphabet");
		}
		else {
			System.out.println(ch + " is not Alphabet");	
		}
		sc.close();

	}
