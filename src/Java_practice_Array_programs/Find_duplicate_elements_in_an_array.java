package Java_practice_Array_programs;
import java.util.Scanner;
public class Find_duplicate_elements_in_an_array {
	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter the size of array: ");
int size=scan.nextInt();
int [] arr= new int[size];
 System.out.println("Enter" + " elements: ");
 for(int i=0;i<size;i++) {
 arr[i]=scan.nextInt();
 
	}
 for(int i=0;i<size;i++) {
	 for(int j=i+1;j<size;j++) {
		 if(arr[i]==arr[j]) {
			 System.out.println("Duplicates elements in an array are: " + arr[i]);
		 }
	 }
 }

}
 }
