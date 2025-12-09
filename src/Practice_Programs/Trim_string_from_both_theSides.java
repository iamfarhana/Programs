package Practice_Programs;
import java.util.Scanner;
public class Trim_string_from_both_theSides {
	public static void main(String[] args) {
 Scanner scan =new Scanner(System.in);
 System.out.println("Enter a String: ");
 String s=scan.nextLine();
 String s1=s.trim();
 System.out.println("The String after removing spaces is : " + s1);
 scan.close();
	}

}
