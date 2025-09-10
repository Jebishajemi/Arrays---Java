package Array_practice;
import java.util.Scanner;
public class int_to_arr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  Scanner sc=new Scanner(System.in);
  int n=sc.nextInt();
  int count=0;
  int temp=n;
   while(temp>0) {
	   count++;
	   temp=temp/10;
   }
   int arr[]=new int[count];
   for(int i=count-1;i>=0;i--) {
	   arr[i]=n%10;
	   n=n/10;
   }
  System.out.print("{");
  for(int i=0;i<count;i++) {
	  System.out.print(arr[i]);
	  if(i<count-1) {
		  System.out.print(",");
	  }
  }
  System.out.print("}");
	}
}
