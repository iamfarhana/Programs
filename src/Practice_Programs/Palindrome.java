package Practice_Programs;
import java.util.Scanner;
public class Palindrome {
	public static void main(String[] args) {
      Scanner scan =new Scanner(System.in);
     System.out.println("Enter a word of String :");
    String s= scan.nextLine();
   s=s.toLowerCase();
   int left=0;
   int right =s.length()-1;
   boolean isPalindrome=true;
   while(left<right) {
	   if(s.charAt(left)!=s.charAt(right))
	   {
		   isPalindrome=false;
		   break;
	   }
	   left++;
	   right--;
   }
   if(isPalindrome)
	   System.out.println("The String is Palindrome!");
   else 
	   System.out.println("The String is not a Palindrome!!");
   scan.close();
	}

}
