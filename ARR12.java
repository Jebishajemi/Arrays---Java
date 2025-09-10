package h;
import java.util.*;
public class ARR12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[]arr=new int[n+1];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int pos=sc.nextInt();
		int value=sc.nextInt();
		for(int i=n;i>=pos-1;i--) {
			arr[i]=arr[i-1];
		}
        arr[pos-1]=value;
        System.out.println(Arrays.toString(arr));
	}
      
}
