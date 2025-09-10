package h;
import java.util.Arrays;
import java.util.Scanner;
public class ARR10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[]a=new int[n];
		//segregate 0's & 1's
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++) {
			for(int j=1;j<n;j++) {
			if(a[j]<a[j-1]) {
				int temp=a[j];
				a[j]=a[j-1];
				a[j-1]=temp;
			}
		}
       
	}
	 System.out.println(Arrays.toString(a));
}
}
