package Java_practice_Array_programs;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Remove_duplicate_elements_from_an_array {
	public static void main(String[] args) {
Scanner scan= new Scanner(System.in);
System.out.println("Enter the size of the array: ");
int size=scan.nextInt();

int[] arr= new int[size];
System.out.println("Enter " + size +" elements");
for(int i=0;i<arr.length;i++) {
	arr[i]=scan.nextInt();
	
	}
Set<Integer> set = new HashSet<>();
for (int num : arr) {
    set.add(num);
}
System.out.println("Duplicate elements are:" + set );

}
}