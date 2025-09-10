package array;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		ArrayList<Integer>List1=new ArrayList<>();
		for(int i=0;i<5;i++) {
			List1.add(sc.nextInt());
		    
		}
		System.out.println(List1);
		ArrayList<Integer>List2=new ArrayList<>();
		for(int i=0;i<5;i++) {
			List2.add(sc.nextInt());
		}
		System.out.println(List2);
		List1.addAll(List2);
		Collections.sort(List1);
		System.out.println("Merged List:"+List1);
		
	}

}
