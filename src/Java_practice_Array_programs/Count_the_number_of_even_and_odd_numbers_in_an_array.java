package Java_practice_Array_programs;
import java.util.Scanner;
public class Count_the_number_of_even_and_odd_numbers_in_an_array {
	public static void main(String[] args) {
Scanner scan= new Scanner(System.in);
System.out.println("Enter the size of the array: ");
int size =scan.nextInt();
int[] arr= new int[size];
System.out.println("Enter " + size + "numbers:");
for(int i=0;i<size;i++) {
	arr[i]=scan.nextInt();
}
int evencount=0;
int oddcount=0;
for (int i=0;i<size;i++) {
	if(arr[i]%2==0) {
	evencount++;
	}else
		oddcount++;
}

System.out.println("Number of even numbers in an array are:" +  evencount );
System.out.println("Number of odd numbers in an array are:" + oddcount );

	}

}
