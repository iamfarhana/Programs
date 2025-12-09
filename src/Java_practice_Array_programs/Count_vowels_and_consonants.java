package Java_practice_Array_programs;

import java.util.Scanner;

public class Count_vowels_and_consonants {
	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter the String: ");
String s= scan.nextLine();
int vowels=0, constants=0;

for(int i=0;i<s.length();i++) {
	char ch=s.charAt(i);
	if(ch >='a' && ch <='z') {
		if (ch== 'a' || ch=='e' || ch== 'i' || ch=='o' ||ch== 'u') {
			vowels++;
			
		}else {
			constants++;
			
		}
}


}
System.out.println("vowels "+vowels);
System.out.println("constants "+constants);
	}
	

}
