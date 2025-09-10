package Array_practice;
import java.util.Scanner;
public class leadersOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       int arr[]=new int[n];
       for(int i=0;i<n;i++) {
	      arr[i]=sc.nextInt();
    }  
       for(int i=0;i<n;i++) {
    	   boolean val=true;
    	   for(int j=i+1;j<n;j++) {
    		   if(arr[i]<arr[j]) {
    			   val=false;
    			   break;
    		   }
    	   }
    	   if(val==true) {
    		   System.out.print(arr[i]+" ");
    	   }
       }
      
  
      
     
  
	}

}
