package Java_practice_Array_programs;

import java.util.Scanner;

public class Count_the_number_of_words_in_a_sentence {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter the sentence : ");
String s= scan.nextLine();
int count=1;
for (int i=0;i<s.length();i++) {
if (s.charAt(i)==' ') {
	count++;

}
}
System.out.println("Number of words in the sentence : " + count );
	}

}
