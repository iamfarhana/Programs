package Java_practice_Array_programs;
import java.util.Arrays;
public class Sort_the_array_in_ascending_order {
	public static void main(String[] args) {
int [] arr= {2,4,6,5,3,1,7,8,10,9};
Arrays.sort(arr);
System.out.println("The sorted elements are: ");
	for(int num : arr) {
		System.out.println(num + " ");
	}
	}

}
