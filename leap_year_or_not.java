package hi.java;
import java.util.*;

public class leap_year_or_not {
    public static void main(String[] args) {
    	int year;
        Scanner sc = new Scanner(System.in);
        year = sc.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }

        sc.close();
    }
}
