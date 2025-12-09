package Practice_Programs;
import java.util.Scanner;
public class swap_numbers {
	public static void main(String[] args) {
Scanner scan=new Scanner(System.in);
System.out.println("Enter the first number:");
int a =scan.nextInt();
System.out.println("Enter the second number:");
int b=scan.nextInt();
System.out.println("Before Swapping: a = " + a + " ,b = " + b);
 a=a+b;
 b=a-b;
 a=a-b;
   System.out.println("After Swapping: a = " + a + " ,b = " + b);
   scan.close();
   }

}
