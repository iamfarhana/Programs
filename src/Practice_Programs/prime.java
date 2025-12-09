package Practice_Programs;
import java.util.Scanner;
public class prime {
	public static void main(String[] args) {
Scanner scan =new Scanner(System.in);
System.out.print("Enter starting number: ");
int start = scan.nextInt();

System.out.print("Enter ending number: ");
int end = scan.nextInt();

System.out.println("Prime numbers between " + start + " and " + end + " are:");

for (int i = start; i <= end; i++) {
    if (isPrime(i)) {
        System.out.print(i + " ");
    }
}
scan.close();
}
public static boolean isPrime(int num) {
    if (num <= 1)
        return false;  
    for (int i = 2; i <= num / 2; i++) {
        if (num % i == 0)
            return false;  
    }
    return true; 
}
}
