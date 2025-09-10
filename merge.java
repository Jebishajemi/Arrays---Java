package array;

import java.util.ArrayList;
import java.util.Collections;

public class merge {
	 public static void main(String[] args) {
	        ArrayList<Integer> list1 = new ArrayList<>();
	        list1.add(1);
	        list1.add(2);
	        list1.add(3);

	        ArrayList<Integer> list2 = new ArrayList<>();
	        list2.add(2);
	        list2.add(7);
	        list2.add(6);
             //merge
	        list1.addAll(list2);
	        //sort
            Collections.sort(list1);
	        System.out.println("Merged List: " + list1);
	    }
	}


