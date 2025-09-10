package Array_practice;
import java.util.Scanner;
public class min_max {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		//intiialize the first element of the array
		int min=arr[0];
		int max=arr[0];
		//find min value
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}
			if(arr[i]>max) {
				max=arr[i];
			}

	}

System.out.println(min);
System.out.println(max);
}
}