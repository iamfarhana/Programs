package Practice_Programs;
import java.util.Scanner;
public class Convert_String_intoArray_using_i_delimeter {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a String:");
        String s = scan.nextLine();
        String[] parts = s.split("(?i)i");  // (?i) means ignore case
        System.out.println("Array elements after splitting by 'I':");
        for (String part : parts) {
            System.out.println(part);
        }
        scan.close();
    }
}