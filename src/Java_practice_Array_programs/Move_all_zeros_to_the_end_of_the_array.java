package Java_practice_Array_programs;
public class Move_all_zeros_to_the_end_of_the_array {
	public static void main(String[] args) {
int[] arr= {0,9,0,7,8,2,1};
int j=0;
for(int i=0;i<arr.length;i++) {
	if(arr[i]!=0) {
		 arr[j]=arr[i];
		j++;
	}
}
	while(j<arr.length) {
		arr[j]=0;
		j++;
	}
for(int n :arr) {
	System.out.println(""+n);
}
}
}

