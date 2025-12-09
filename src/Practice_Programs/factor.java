 package Practice_Programs;
import java.util.Scanner;
public class factor {
	public static void main(String[] args) {
		Scanner scan =new Scanner(System.in);
  System.out.println("Enter a number:");
  int number=scan.nextInt();
  System.out.println("Factors of " + number + " are:");
  for(int i=1;i<=number;i++) {
	  if(number% i==0) {           //if reminder is 0, then i is a factor
		  System.out.println(i+" ");
	  }
  }
  scan.close();
	}

}
