package Array_practice;

import java.util.Scanner;

public class find_index {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();
	        
	        int arr[] = new int[n];
	        for(int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }
	        int target=sc.nextInt();
	        for(int i = 0; i < n; i++) {
	        	if(target==arr[i])
	           System.out.print(i+" ");
	           
	        }
	
    }
	}


