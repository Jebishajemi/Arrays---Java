package Array_practice;

import java.util.Scanner;

public class delete {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
       
        int pos = sc.nextInt();
        int newArr[]=new int[n-1];
        for(int i=0;i<pos;i++) {
        	newArr[i]=arr[i];
        }
        
        for(int i=pos;i<n-1;i++) {
        	newArr[i]=arr[i+1];
        }
        for(int i=0;i<n-1;i++) {
        	System.out.print(newArr[i]+" ");
        }
System.out.println();
	}

}
