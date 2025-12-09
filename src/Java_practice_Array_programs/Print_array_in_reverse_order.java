package Java_practice_Array_programs;
public class Print_array_in_reverse_order {
	public static void main(String[] args) {
int[] arr= {10,20,30,40,50,60,70};
int start=0;
int end=arr.length-1;
while(start<end) {
	int temp=arr[start];
 arr[start]=arr[end];
 arr[end]=temp;
  start++;
  end--;
}
System.out.println("The reversed array is ");
	for(int num: arr) {
		System.out.println(num+"");
	}
  }
}