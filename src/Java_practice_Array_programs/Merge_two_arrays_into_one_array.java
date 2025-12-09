package Java_practice_Array_programs;
public class Merge_two_arrays_into_one_array {
	public static void main(String[] args) {
int[] arr1= {10,20,30,40,50};
int[] arr2= {60,70,80,90,100};
int[] merged = new int[arr1.length+arr2.length];
System.arraycopy(arr1, 0, merged,0, arr1.length);
System.arraycopy(arr2, 0, merged, arr1.length, arr2.length);
for(int num: merged) {
	System.out.println(num+" ");
}
}
}