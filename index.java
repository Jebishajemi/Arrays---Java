package Array_practice;
import java.util.Scanner;
public class index {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
        for(int i=0;i<n;i++) {
        	if(i==arr[i]) {
        		System.out.println(arr[i]);
        	}
        }
	}

}
//in:4 n=1 2  2 3
//op:2  pos:3