package Array_practice;
import java.util.Scanner;
public class element_count {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int count=0;
		for(int i=0;i<n;i++) {
			if(arr[i]%2==0) {
			count++;
		}
		}
System.out.println(count);
	}

}
