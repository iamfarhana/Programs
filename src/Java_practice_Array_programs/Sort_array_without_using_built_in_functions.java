package Java_practice_Array_programs;

import java.util.Scanner;

public class Sort_array_without_using_built_in_functions {

	public static void main(String[] args) {
Scanner scan= new Scanner(System.in);
System.out.println("Enter the size of the array: ");
int size= scan.nextInt();
 int []arr= new int[size];
 
 System.out.println("Enter " + size + " elements : ");
 for(int i =0;i<size;i++) {
	 arr[i]=scan.nextInt();
	 
 }
 for(int i=0;i<arr.length;i++) {
	 for (int j=i+1;j<arr.length;j++) {
		 if(arr[i]>arr[j]) {
			 int temp= arr[i];
			 arr[i]=arr[j];
			 arr[j]=temp;
			 
		 }

		 }
	 }
 for(int num : arr) {
	 System.out.println(num + " ");
 }
	}

}
