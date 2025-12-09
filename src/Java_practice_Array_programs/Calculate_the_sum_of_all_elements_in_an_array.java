package Java_practice_Array_programs;
public class Calculate_the_sum_of_all_elements_in_an_array {
	public static void main(String[] args) {
int[] arr= {10,20,30,40,50,60};
int sum=0;
for (int i=0;i<arr.length;i++) {
	sum= sum+arr[i];
}
System.out.println("The sum of all the elements: " + sum);
	}

}
