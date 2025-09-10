package Array_practice;
//import java.util.Scanner;
public class partition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int sum1 = 0;
		int sum2 = 0;
		int arr1[]= {1,2,3,4,5};
		int arr2[]={6,7,8,9,10};
		for(int i=0;i<arr1.length;i++) {
			sum1+=arr1[i];
			sum2+=arr2[i];
		}
		int res = sum2-sum1;
		System.out.println(res);

	}

}
