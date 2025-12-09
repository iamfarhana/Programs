package Practice_Programs;
import java.util.Scanner;
public class ASCII_value {
	public static void main(String[] args) {
	Scanner scan =new Scanner(System.in);
System.out.println("Enter a Character: ");
 char ch= scan.next().charAt(0);
 int asciivalue=(int)ch;
 System.out.println("ASCII value of " + ch + " is: "+ asciivalue);
 scan.close();
 
	}

}
