package Java_practice_Array_programs;

import java.util.Scanner;

public class Check_if_an_array_is_sorted_ascending_order_or_not {
	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter the size of the array : ");
int size= scan.nextInt();
  int [] arr= new int[size];
	System.out.println("Enter " + size + " elements: ");
	for (int i=0;i<arr.length;i++) {
		arr[i]=scan.nextInt();
	}
	boolean issorted= true;
	for(int i=0;i<arr.length-1;i++) {
		if(arr[i]>arr[i+1]) {
			issorted=false;
			break;
			
		}
	
	}

	if(issorted) {
		System.out.println("The array is sorted !");
	}else
		System.out.println("The array isn't sorrted....");
}
  }