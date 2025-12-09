package String_Programs;
public class count_how_many_times_a_character_appears_in_a_string {
	public static void main(String[] args) {
String S="Pretty little baby";
 S=S.replaceAll("\\s","");
int check='t';
int count=0;
for (int i=0;i<S.length();i++) {
if(S.charAt(i)==check) {
	count++;
}
}
System.out.println("The repeated element in the string is " + count);

	}

} 