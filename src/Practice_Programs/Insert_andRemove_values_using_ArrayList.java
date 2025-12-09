package Practice_Programs;
import java.util.ArrayList;
public class Insert_andRemove_values_using_ArrayList {
	public static void main(String[] args) {
ArrayList<Integer> list= new ArrayList<>();
for(int i=1;i<=100;i++) {
	list.add(i);
}
System.out.println("ArrayList after inserting 100 values ");
System.out.println();
System.out.println(list);
System.out.println();
for (int i=1;i<=50;i++) {
	list.remove(0);
}
System.out.println("ArrayList after removing 50 values");
System.out.println();
System.out.println(list);

	}

}