package Array_practice;
import java.util.Scanner;
public class add {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt(); 
	        int arr[] = new int[n];
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        int sum = 0;

	        for (int i = 0; i < n; i++) {
	            sum = sum * 10 + arr[i];
	        }
            int res = sum + 1;
	        System.out.println(res);
	}

}//i/p=123 o/p=123+1=124
