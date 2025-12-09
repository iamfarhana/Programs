package String_Programs;
public class Reverse_a_string {
	public static void main(String[] args) {
String S= "coding";
String reverse=" ";
for(int i=S.length()-1;i>=0;i--) {
	reverse= reverse+S.charAt(i);
}
System.out.println(reverse);
	}

}
