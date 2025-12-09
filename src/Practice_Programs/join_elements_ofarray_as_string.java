package Practice_Programs;
import java.util.Scanner;
public class join_elements_ofarray_as_string {
	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter a no of words : ");
int  size = scan.nextInt();
String[] s= new String[size];
System.out.println("Enter the words: ");
for(int i=0;i<size;i++) {
	s[i]=scan.nextLine();
}	
	String result=String.join(" ", s);
System.out.println("Joined String is: " + result );
scan.close();
  } 
}
