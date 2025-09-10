package h;
import java.util.Scanner;
public class ARR11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int pos=sc.nextInt();
		int[]arr=new int[n];
		//delete
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=pos-1;i<n-1;i++) {
			arr[i]=arr[i+1];
		}
		for(int i=0;i<n-1;i++) {
			System.out.println(arr[i]+" ");
		}

	}

}
