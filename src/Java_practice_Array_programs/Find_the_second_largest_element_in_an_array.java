package Java_practice_Array_programs;
import java.util.Arrays;
import java.util.Scanner;
public class Find_the_second_largest_element_in_an_array {
	public static void main(String[] args) {
int[] arr= {10,30,40,50,60,20};
Arrays.sort(arr);
int size= arr.length;
for(int i=0;i<size;i++) {
	if(arr[i]==arr[size-2]) {
		System.out.println(arr[i]);
	}
}
}
}
