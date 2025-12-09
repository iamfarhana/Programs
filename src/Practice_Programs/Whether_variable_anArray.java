package Practice_Programs;
import java.util.Scanner;
public class Whether_variable_anArray {
	public static void main(String[] args) {
		Scanner scan =new Scanner(System.in);
		System.out.println("Enter multiple number of elements seperated by space:");
String input= scan.nextLine();
String [] values = input.split(" "); //Splitting an Array
if(values.getClass().isArray()) {
	System.out.println("Yes, The entered values are stored in an Array.");
}else {
	System.out.println("Not an Array!");
}
System.out.print("Array elements");
for(String val: values) {
	System.out.println(val+" ");
}
	}

}


