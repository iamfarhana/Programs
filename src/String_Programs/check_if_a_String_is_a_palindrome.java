package String_Programs;
public class check_if_a_String_is_a_palindrome {
	public static void main(String[] args) {
String S="Mom";
String rev="";
for(int i=S.length()-1;i>=0;i--) {
	rev= rev+S.charAt(i);
}
if(S.equalsIgnoreCase(rev)) {
	System.out.println("The String is palindrome!");
}else
	System.out.println("The String isn't palindrome...");
	}

}
