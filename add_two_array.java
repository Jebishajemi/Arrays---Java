package Array_practice;
import java.util.Scanner;
public class add_two_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n1=sc.nextInt();
		int arr1[]=new int[n1];
		for(int i=0;i<n1;i++) {
			arr1[i]=sc.nextInt();
		}
		int n2=sc.nextInt();
		int arr2[]=new int[n2];
		for(int i=0;i<n2;i++) {
			arr2[i]=sc.nextInt();
		}
		//copy elements to arr1 to result
		int result[]=new int[n1+n2];
		for(int i=0;i<n1;i++) {
			result[i]=arr1[i];
		}
		//copy elements to arr2 to result
		for(int i=0;i<n2;i++) {
			result[i+n1]=arr2[i];
		}
		//print result
	//	for(int i=0;i<result.length;i++) {
	//		System.out.print(result[i]+" ");
		for(int i=result.length-1;i>=0;i--) {
			System.out.print(result[i]+" ");
		}
		
	}

}
