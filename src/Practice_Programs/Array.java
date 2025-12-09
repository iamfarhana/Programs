package Practice_Programs;
import java.util.Scanner;
public class Array {
	public static void main(String[] args) {
Scanner scan  =new Scanner(System.in);
System.out.println("Enter the number of elements in the array:");
int n= scan.nextInt();
int []arr=new int[n];
System.out.println("Enter "+n+" numbers:");
for(int i =0;i<n;i++) {
arr[i]=scan.nextInt();
}
System.out.println("Array elements are:");
for (int i=0;i<n;i++) {
	System.out.println(arr[i]+" ");
	scan.close();
}
	}

}
