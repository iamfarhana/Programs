package Practice_Programs;
import java.util.Scanner;
public class int_ascii {
	public static void main(String[] args) {
     Scanner scan =new Scanner(System.in);
   System.out.println("Enter an ASCII value: ");
    int ascii=scan.nextInt();
    char ch=(char)ascii;
   System.out.println("Character corresponding to ASCII value " + ascii +" is :" + ch);
   scan.close();
	}

}
