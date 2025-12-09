package Java_practice_Array_programs;
import java.util.ArrayList;
public class Join_two_arrayLists {
	public static void main(String[] args) {
ArrayList<String> list1= new ArrayList<>();
list1.add("Sunday");
list1.add("Monday");
list1.add("Tuesday");
ArrayList<String> list2= new ArrayList<>();
list2.add("Wednesday");
list2.add("Thursday");
list2.add("Friday");
list2.add("Saturday");
ArrayList<String> list3= new ArrayList<>();
list3.addAll(list1);
list3.addAll(list2);
System.out.println(list3);
	}

}
