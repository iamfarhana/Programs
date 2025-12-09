package Java_practice_Array_programs;
public class Count_even_and_odd_numbers_in_an_array {
	public static void main(String[] args) {
int[] arr= {1,3,5,6,4,2,8};
int even=0;
int odd=0;
for (int i=0;i<arr.length;i++) {
	if(arr[i]%2==0) {
		even++;
	}else
		odd++;
}
System.out.println("The even numbers are " +even );
System.out.println("The odd numbers are " + odd );

	}

}
