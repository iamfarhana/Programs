package Practice_Programs;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class Current_date_andTime {
	public static void main(String[] args) {
		LocalDateTime current=LocalDateTime.now(); //// Get system current date and time
	DateTimeFormatter format=DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss"); // Format the date and time
String formattedDateTime=current.format(format);
System.out.println("Current Date and Time is " + formattedDateTime);
	}

}
