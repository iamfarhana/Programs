package String_Programs;
public class compare_two_strings_without_using_equals {
	public static void main(String[] args) {
String S1="coding";
String S2="decoding";
//if (S1.equalsIgnoreCase(S2)) {
	//System.out.println("String are equal!!");
	//}else 
		//System.out.println("The String aren't equal...");
if(S1.length()!=S2.length()) {
	System.out.println("The Strings aren't equal!!");
	return;
}

for (int i=0;i<S1.length();i++) {
	if(S1.charAt(i)!=S2.charAt(i)) {
		System.out.println("The Strings aren't equal!!");
		return;
	}
}
System.out.println("The Strings are equal.....");

	}
}