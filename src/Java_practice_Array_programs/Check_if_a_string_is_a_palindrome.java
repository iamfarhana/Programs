package Java_practice_Array_programs;

import java.util.Scanner;

public class Check_if_a_string_is_a_palindrome {
	public static void main(String[] args) {
Scanner scan= new Scanner(System.in);
System.out.println("Enter the String: ");
String words= scan.nextLine();
String reversed="";
 for (int i=words.length()-1;i>=0;i--) {
	 reversed=reversed+words.charAt(i);
	 
 }
 if(words.equals(reversed)) {
	 System.out.println(words+ "  pallindrome...");
 }else
	 System.out.println(words + "  isn't palindrome!!");
	}

}
