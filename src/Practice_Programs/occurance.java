package Practice_Programs;
import java.util.Scanner;
public class occurance {
	public static void main(String[] args) {
Scanner scan =new Scanner(System.in);
System.out.println("Enter a String: ");
String s=scan.nextLine();
System.out.println("Enter a character to find: ");
char ch=scan.next().charAt(0);
int count=0;
for(int i=0;i<s.length();i++) {
	if(s.charAt(i)==ch) {
		count++;
	}
}
 System.out.println("Character "+ ch +" occurs " +count+" times in the string! ");
 scan.close();
	}

}
