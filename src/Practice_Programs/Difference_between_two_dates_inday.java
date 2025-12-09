package Practice_Programs;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;
public class Difference_between_two_dates_inday {
	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter the Date1 (yyy-mm-dd):");
String  date1 = scan.nextLine();
System.out.println("Enter the Date2 (yyy-mm-dd):");
String date2 = scan.nextLine();
 LocalDate d1= LocalDate.parse(date1);//to convert the string into the local date
 LocalDate d2= LocalDate.parse(date2);
 long diffrenceindays=ChronoUnit.DAYS.between(d1, d2);//calculates the number of days between the two dates
 System.out.println("Difference Between two days are:"+ Math.abs(diffrenceindays)+ "days");
	}

}
