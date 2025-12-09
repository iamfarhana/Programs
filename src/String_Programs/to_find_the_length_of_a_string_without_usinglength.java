package String_Programs;
public class to_find_the_length_of_a_string_without_usinglength {
	public static void main(String[] args) {
String s="Coding is easy!";
int count=0;
for(char c:s.toCharArray()) {
	count++;
}
System.out.println(count);
	}

}
