 package String_Programs;
public class Remove_duplicate_characters_from_a_String {
	public static void main(String[] args) {
		String s="mummy";
		String result="";
		for (int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(result.indexOf(ch)==-1) {
				result= result+ch;
		}
}
System.out.println("Orginal String : " + s) ;
System.out.println("After removing duplicate String : " + result) ;

	}

}
