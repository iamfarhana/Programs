package test.java;

import java.util.Scanner;

public class coding {
	    public static void main(String[] args) {
	    	Scanner scan =new Scanner(System.in);
	    	System.out.println("Enter the word of Strings:");
	    	String s= scan.nextLine();
	    	String original=s.toLowerCase();
	    	String reversed="";
	    	for(int i=original.length()-1;i>=0;i--) {
	    		reversed +=original.charAt(i);
	    	}
	    	if (original.equals(reversed)) {
	    		System.out.println(" "+ s +" is Palindrome!");
	    	}else {
	    		System.out.println(" "+ s + " isn't a Palindrome!!");
	    	}
}
	    }
