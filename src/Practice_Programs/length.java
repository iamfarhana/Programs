package Practice_Programs;
import java.util.Scanner;
public class length {
	public static void main(String[] args) {
           Scanner  scan =new Scanner(System.in);
    System.out.println("Enter a Word of String:");
        String s=scan.nextLine();
      int length =s.length();
    System.out.println("Length of a given String is : " + length);
        scan.close();
	}

}
