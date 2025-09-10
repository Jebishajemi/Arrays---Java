package Array_practice;

import java.util.Scanner;

public class second_max {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int max=0;
        int smax=0;
        for (int i = 0; i < arr.length; i++) {
             if(arr[i]>max) {
            	 max=arr[i];
            }  
             }
        for (int i = 0; i < arr.length; i++) {
         	if(arr[i]>smax&&arr[i]!=max) {
         		smax=arr[i];
         	}
        }
      System.out.println(smax);
    
}
}