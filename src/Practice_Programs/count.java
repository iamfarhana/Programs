package Practice_Programs;
import java.util.Scanner;
public class count {
	public static void main(String[] args) {
Scanner	scan =new Scanner(System.in);
System.out.println("Enter a String: ");
String s= scan.nextLine();
int count=0;
for(int i=0;i<s.length();i++) {
	char ch=s.charAt(i);
	if(Character.isLetter(ch)) {
		count++;
	}
}
System.out.println("Number of alphabetic charaters:" + count);
scan.close();
	}

}
