package Practice_Programs;
import java.util.Scanner;
public class Convert_stringto_Array {
	public static void main(String[] args) {
 Scanner scan =new Scanner(System.in);
 System.out.println("Enter a String:");
 String s= scan.nextLine();
 char[] ch= s.toCharArray();
 System.out.println("Characters in the Array are:");
 for(char c:ch) {
	 System.out.println(c +" ");
 }
 scan.close();
	}

}
