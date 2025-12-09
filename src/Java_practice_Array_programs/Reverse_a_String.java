package Java_practice_Array_programs;

import java.util.Scanner;

public class Reverse_a_String {
	public static void main(String[] args) {
Scanner scan= new Scanner(System.in);
System.out.println("Enter the String of words :");
String words= scan.nextLine();
StringBuilder s= new StringBuilder(words);
String reversed = s.reverse().toString();
System.out.println("The reversed string is: " + reversed );
	}

}
