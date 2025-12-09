package Practice_Programs;
import java.util.Scanner;
public class equals {
	public static void main(String[] args) {
	Scanner scan =new Scanner(System.in);
System.out.println("Enter the First String:");
 String s=scan.nextLine();
System.out.println("Enter Second String:");
String s1=scan.nextLine();
if(s.equalsIgnoreCase(s1)) {
System.out.println("The Strings are equal!");
} else {
	System.out.println("The Strings aren't equal!!");
}
	}
}
