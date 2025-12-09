package Practice_Programs;
import java.util.Scanner;
public class replace_word {
	public static void main(String[] args) {
            Scanner scan =new Scanner(System.in);
System.out.println("Enter a word of Strings : ");
String s=scan.nextLine();
System.out.println("Enter a word to replace : ");
 String s1=scan.nextLine();
 System.out.println("Enter a new word to be replaced with : ");
 String s2=scan.nextLine();
 String s3=s.replace(s1, s2);
System.out.println("The Updated String : " + s3);
scan.close();
	}
}
