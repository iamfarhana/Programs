package Java_practice_Array_programs;
import java.util.Scanner;
public class Check_if_two_arrays_are_equal {
	public static void main(String[] args) {
Scanner scan= new Scanner(System.in);
System.out.println("Enter the size of first array: ");
int size1= scan.nextInt();
int [] arr1=new int[size1];
System.out.println("Enter " + size1 + " elements:");
for(int i =0;i<arr1.length;i++) {
	arr1[i]=scan.nextInt();
	}
System.out.println("Enter the size of second array: ");
int size2= scan.nextInt();
int [] arr2=new int[size1];
System.out.println("Enter " + size2 + " elements:");
for(int j =0;j<arr2.length;j++) {
	arr2[j]=scan.nextInt();
	}
if(arr1[size1]==arr2[size2]) {
	System.out.println("The two arrays are equal!!");
	}else
		System.out.println("The arrays aren't equal!");
	
}
}
