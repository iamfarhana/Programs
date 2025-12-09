package Java_practice_Array_programs;

import java.util.Scanner;

public class To_Find_the_largest_element_inthe_array_of_integers {
	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter the size of the array ");
int size = scan.nextInt();
int[] arr=new int[size];

System.out.println("Enter " + size + " elements: ");
for(int i=0;i<size;i++) {
	 arr[i] =scan.nextInt();
}
int largest=0;
for(int i=1;i<size;i++) {
	if(arr[i]>largest) {
		largest=arr[i];
	}
}
System.out.println("The largest element in an array is:"+ largest);
scan.close();

	}
}
