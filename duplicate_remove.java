package Array_practice;
import java.util.HashSet;
import java.util.Scanner;
public class duplicate_remove {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		HashSet S=new HashSet<>();
		for(int i=0;i<n;i++) {
			if(!S.contains(arr[i])) {
				S.add(arr[i]);
			}
		}
	System.out.println(S);	}
}
	


