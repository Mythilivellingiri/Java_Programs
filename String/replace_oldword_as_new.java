package String;
import java.util.*;

public class replace_oldword_as_new  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String oldWord = sc.nextLine();
        String newWord = sc.nextLine();

        String result = s.replace(oldWord, newWord);

        System.out.println(result);
    }
}
