package Java_practice_Array_programs;
import java.util.Scanner;
public class Smallest_element_in_an_array {
	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter the size of the array ");
		int size= scan.nextInt();
int[] arr= new int[size];
System.out.println("Enter "+ size + " numbers: ");
for(int i=0;i<size;i++) {
 arr[i]= scan.nextInt();
	}
int smallest=arr[0];
for (int i=1;i<size;i++) {
if(arr[i]<smallest) {
	smallest=arr[i];
	System.out.println("The smallest element is " + smallest);
}
}
}
 }