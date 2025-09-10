package h;
import java.util.Scanner;
public class ARR7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[]a=new int[n];
		//middle element
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
	
		}
		System.out.println(a[n/2]);

	}

}
