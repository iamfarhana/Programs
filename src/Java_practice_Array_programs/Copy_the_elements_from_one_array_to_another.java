package Java_practice_Array_programs;
public class Copy_the_elements_from_one_array_to_another {
	public static void main(String[] args) {
int[] arr1= {10,20,30,40,50,60,70,80};
int[] arr2= new int[arr1.length];
for(int i=0;i<arr1.length;i++) {
arr2[i]=arr1[i];		
	}
System.out.println("The copied elements ");
for (int num: arr2) {
	System.out.println(" "+ num);
}

	}

}
