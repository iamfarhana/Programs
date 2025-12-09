package Java_practice_Array_programs;

import java.util.Scanner;
public class Remove_all_spaces_from_a_string {
	public static void main(String[] args) {
Scanner scan= new Scanner(System.in);
System.out.println("Enter the String: ");
String words = scan.nextLine();
String result=words.replaceAll(" ", "");
System.out.println("The removed spaces string is:" + result);
	}

}
