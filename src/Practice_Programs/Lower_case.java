package Practice_Programs;
import java.util.Scanner;
public class Lower_case {
	public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
System.out.println("Enter a String : ");
 String s=scan.nextLine();
 System.out.println("String in Lowercase : " + s.toLowerCase());
 scan.close();
	}
}
