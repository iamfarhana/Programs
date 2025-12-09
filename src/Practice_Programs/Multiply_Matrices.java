package Practice_Programs;
import java.util.Scanner;
public class Multiply_Matrices {
	public static void main(String[] args) {
 Scanner scan =new Scanner(System.in);
 int [][] m1= new int [2][2];
 int [][] m2= new int [2][2];
 int [][] m= new int [2][2];
 System.out.println("Enter the elements for first 2*2 matrices : ");
for (int i=0;i<2;i++) {
	for (int j=0;j<2;j++) {
		m1[i][j]=scan.nextInt();
	}
}
System.out.println("Enter the elements for second 2*2 matrices : ");
for (int i=0;i<2;i++) {
	for (int j=0;j<2;j++) {
		m2[i][j]=scan.nextInt();
	}
}
for (int i=0;i<2;i++) {
	for (int j=0;j<2;j++) {
		m[i][j]=m1[i][j]*m2[i][j];
	}
}
System.out.println("The Multiplication of the 2*2 Matrices : ");
for (int i=0;i<2;i++) {
	for (int j=0;j<2;j++) {
	System.out.print(m[i][j] + " ");
}
	System.out.println();

}
scan.close();
	}
	}


