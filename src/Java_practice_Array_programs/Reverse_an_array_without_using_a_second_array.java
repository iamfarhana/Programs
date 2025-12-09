package Java_practice_Array_programs;
import java.util.Scanner;
public class Reverse_an_array_without_using_a_second_array {
	public static void main(String[] args) {
Scanner scan= new Scanner(System.in);
System.out.println("Enter the size of the array: ");
int size= scan.nextInt();

int[] arr= new int [size];
System.out.println("Enter " + size + " numbers: ");
for(int i=0;i<size;i++) {
arr[i]=scan.nextInt();

	}
int start=0;
int end= size-1;
 while(start<end) {
	 int temp=arr[start];
 arr[start]=arr[end];
 arr[end]=temp;
 
 start++;
 end--;
 }
System.out.println("The reversed array is :" );
for (int i=0;i<size;i++) {
	System.out.println(arr[i]+ " ");

  }
}	
}
