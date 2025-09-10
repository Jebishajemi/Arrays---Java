package Array_practice;
//import java.util.Scanner;
public class rev2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Scanner sc=new Scanner(System.in);
		int n=10;
		int arr[]= {1,2,3,4,5,6,7,8,9,10};
		
		
		int sum=0;
		for(int i=0;i<n;i++) {
			//even number sum
			if(arr[i]%2==0) {
				sum+=arr[i];
				//System.out.print(arr[i]+" ");
			}
			
		}
		
		System.out.print(sum);
	}

}
