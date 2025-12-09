package Java_practice_Array_programs;
public class Check_if_an_array_contains_a_specific_element {
	public static void main(String[] args) {
int [] arr= {2,4,6,8,10};
int spec_ele=11;
boolean found=false;
for(int i=0;i<arr.length;i++) {
if(arr[i]==spec_ele) {
	found=true;
	break;
}
}
if(found) {
	System.out.println("The Specific element is "  + spec_ele);

}else {
	System.out.println("The specific element not found!");
}

	}

}
