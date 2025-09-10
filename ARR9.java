package h;
import java.util.Scanner;
public class ARR9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[]a=new int[n];
		int sum=0;
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
			sum=sum+a[i];
		}
		for(int i=0;i<n;i++)
		{
		a[i]=sum-a[i];//15-1,15-2..
		System.out.print(a[i]+" ");
		}
		

	}

}
