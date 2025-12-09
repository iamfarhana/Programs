package Java_practice_Array_programs;

import java.util.Arrays;

public class Check_if_two_arrays_are_equal_or_not {
	public static void main(String[] args) {
int[] arr1= {10,30,20,40};
int[] arr2= {70,90,10,50};
boolean result=Arrays.equals(arr1, arr2);

if(result) {
		System.out.println("The array is equal !");
	}else 
		System.out.println("The array isn't equal");
}
	}


