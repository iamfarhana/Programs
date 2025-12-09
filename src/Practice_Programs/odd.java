package Practice_Programs;

import java.util.Scanner;

public class odd {
	public static void main(String[] args) {
Scanner scan =new Scanner(System.in);
System.out.println("Enter a number:-");
int number =scan.nextInt();
if(number%2!=0) {
	System.out.println(number + " is a odd number");
	
}else {
	System.out.println(number + " is not a odd number");
}
	}

}
