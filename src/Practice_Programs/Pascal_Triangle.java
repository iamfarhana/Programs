package Practice_Programs;
import java.util.Scanner;
public class Pascal_Triangle {
	public static void main(String[] args) {
 Scanner scan =new Scanner(System.in);
 System.out.println("Enter the number of rows for Pascal Triangle :");
 int row=scan.nextInt();
 for(int i=0;i<row;i++) {
	 for(int j=row;j>i;j--) {
		 System.out.print(" ");
	 }
	 int n=1;
	 for(int k=0;k<=i;k++) {
	System.out.print(n + " ");
	n=n*(i-k)/(k+1);
	 }
	System.out.println();
 }
 scan.close();
	}

}