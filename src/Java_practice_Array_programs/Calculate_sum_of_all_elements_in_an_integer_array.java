package Java_practice_Array_programs;
import java.util.Scanner;
public class Calculate_sum_of_all_elements_in_an_integer_array {
	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter the size of array: ");
int size= scan.nextInt();
int[] arr= new int[size];
System.out.println("Enter " + size + " elements: ");
for(int i=0;i<size;i++) {
	arr[i]=scan.nextInt();

}
int sum=0;
for(int i=0;i<size;i++) {
	sum=sum+arr[i];
}
System.out.println("The sum of all elements in a array is : " + sum);
	}

}
