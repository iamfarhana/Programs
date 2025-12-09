package Practice_Programs;
import java.util.Scanner;
public class find_number_ofwords_inString {
	public static void main(String[] args) {
 Scanner scan =new Scanner(System.in);
 System.out.println("Enter a String:");
 String s=scan.nextLine();
   String[] words =s.trim().split("\\s+");
  System.out.println("Number of words in the String: " + words.length);
  scan.close();
	}

}