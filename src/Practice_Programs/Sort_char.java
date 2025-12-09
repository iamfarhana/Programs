package Practice_Programs;
import java.util.Arrays;
import java.util.Scanner;
public class Sort_char {
	public static void main(String[] args) {
 Scanner scan =new Scanner(System.in);
 System.out.println("Enter a word ");
 String s= scan.nextLine();
 char [] c=s.toCharArray();
	Arrays.sort(c);
	String sort=new String(c);
System.out.println("Sorted characters : " + sort);
scan.close();
	}

}
