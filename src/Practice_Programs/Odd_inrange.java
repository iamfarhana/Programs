package Practice_Programs;
import java.util.Scanner;
public class Odd_inrange {
	public static void main(String[] args) {
Scanner scan =new Scanner(System.in);
System.out.println("Enter a Starting no:");
int start=scan.nextInt();
System.out.println("Enter the Ending no:");
int end=scan.nextInt();
System.out.println("Odd numbers b/w " + start + " and " + end + " are:");
for(int i=start;i<=end;i++) {
	if(i%2!=0) {
		System.out.println(i+" ");
		}  
		scan.close();	
	}
}

	}

