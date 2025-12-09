package Practice_Programs;
import java.util.Scanner;
public class Reverse_words_ofString {
	public static void main(String[] args) {
 Scanner scan =new Scanner(System.in);
 System.out.println("Enter a String : ");
 String s= scan.nextLine();
 String[] word= s.trim().split("\\s+");
 System.out.println("Reversed words in the String: ");
  for (int i=word.length-1;i>=0;i--) {
	  System.out.print(word[i]+" ");
  }
  scan.close();
	}
}
