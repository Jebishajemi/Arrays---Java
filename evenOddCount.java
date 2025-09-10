package Array_practice;
import java.util.Scanner;
public class evenOddCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int even=1;
		int odd=1;
		for(int i=1;i<n;i++) {
			if(arr[i]%2==0) {
				even++;
				//System.out.println(arr[i]);
			}
			else {
				odd++;
				//System.out.println(arr[i]);
			}
		}
		
		System.out.println("even:"+even);
		System.out.println("odd:"+odd);

	}

}
