package Java_practice_Array_programs;
public class Calculate_average_of_array_elements {
	public static void main(String[] args) {
int[] arr= {10,20,30,40,50,60,70};
int sum=0;
 double average=0;
 for (int i=0; i<arr.length;i++) {
	 sum= sum+ arr[i];
	 average= sum/arr.length;
 }
 System.out.println("The average of the elements is : " + average);
	}

}
