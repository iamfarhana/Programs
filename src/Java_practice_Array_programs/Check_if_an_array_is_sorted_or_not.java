package Java_practice_Array_programs;
import java.util.Arrays;
public class Check_if_an_array_is_sorted_or_not {
	public static void main(String[] args) {
int[] arr= {20,10,40,30,50,60};
boolean sorted=true;
for(int i=0;i<arr.length;i++) {
	if(arr[i]>arr[i+1]) {
		sorted=false;
		break;
	}
}
	if(sorted) {
	System.out.println("The array is sorted !");	
	}else {
		System.out.println("The array is not sorted...");
	}
}
}


