package String_Programs;
public class Count_the_number_of_vowels_and_consonants_in_a_string {
	public static void main(String[] args) {
String S="Coding";
int vowels=0;
int consonants=0;
for (int i=0;i<S.length();i++) {
	char ch=Character.toLowerCase(S.charAt(i));
	if(ch=='a' || ch =='e'|| ch =='i'|| ch =='o'|| ch == 'u') {
vowels++;
}else if (ch>='a' && ch<='z') {
		consonants++;
}
	
}
System.out.println("vowels" + vowels);
System.out.println("Consonants "+ consonants);
	}

}
