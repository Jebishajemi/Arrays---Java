package h;
import java.util.Scanner;
public class demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		int d=sc.nextInt();
		if(a<b) {
			int temp=a;
			a=b;
			b=temp;
		}
		if(b<c) {
			int temp=b;
			b=c;
			c=temp;
			
		}
		if(c<d) {
			int temp=c;
			c=d;
			d=temp;
		}
		if(d<a) {
			int temp=d;
			d=a;
			a=temp;
			
		}
		System.out.println(a+">"+ b+">"+c+">"+d);
        
	}

}
