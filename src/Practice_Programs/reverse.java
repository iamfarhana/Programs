package Practice_Programs;
import java.util.Scanner;
public class reverse {
	public static void main(String[] args) {
 Scanner scan  =new Scanner(System.in);		
 System.out.println("Enter a word of Strings:");
 String s=scan.nextLine();
String reverse="";
for (int i=s.length()-1;i>=0;i--) {
	reverse=reverse+s.charAt(i);
}
 System.out.println("The reversed string is : " +reverse);
 scan.close();
	}

}
