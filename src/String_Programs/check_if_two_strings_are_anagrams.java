package String_Programs;

import java.util.Arrays;

public class check_if_two_strings_are_anagrams {
	public static void main(String[] args) {
		String S1="heart";
		String S2="earth";
	S1= S1.replaceAll("\\s","").toLowerCase();
	S2= S2.replaceAll("\\s","").toLowerCase();
if(S1.length()!= S2.length()) {
	System.out.println("The String aren't anagrams!!");
	return;
}
char[] ch1=S1.toCharArray();
char[] ch2=S2.toCharArray();

Arrays.sort(ch1);
Arrays.sort(ch2);
if(Arrays.equals(ch1, ch2)) {
	System.out.println("The Strings are anagram...");
}else
	System.out.println("The Strings aren't anagram!");
	}

}
