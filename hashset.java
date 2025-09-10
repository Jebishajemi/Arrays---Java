package array;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Collections;

public class hashset {
	public static void main(String[] args) {
		HashSet<Integer> list1 = new HashSet <>();
        list1.add(1);
        list1.add(2);
        list1.add(3);

        HashSet<Integer> list2 = new HashSet<>();
        list2.add(2);
        list2.add(7);
        list2.add(6);
         //merge
        list1.addAll(list2);
        //sort
      //  Collections.sort(list1);
        System.out.println("Merged List: " + list1);

	}
}
