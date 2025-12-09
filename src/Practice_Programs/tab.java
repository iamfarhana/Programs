package Practice_Programs;
import java.util.Scanner;
public class tab {
	public static void main(String[] args) {
     Scanner  scan =new Scanner(System.in);
   System.out.println("Enter a word of String: ");
   String s=scan.nextLine();
   String str=s.replace(' ','\t');
   System.out.println("The String after replacing spaces with tabs: ");
  System.out.println(str);
  scan.close();
	}

}
