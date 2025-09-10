package Array_practice;

import java.util.Scanner;

public class Amstrong_num {
	public static boolean isAmstrong(int num) {
		int orginal=num;
		int res=0;
		int n=String.valueOf(num).length();
		while(num!=0) {
			int digit=num%10;
			res+=Math.pow(digit,n);
			n/=10;
		}
		return orginal==num;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		if(isAmstrong(num)) {
			System.out.println("amstrong");
		}
		else {
			System.out.println("not");
		}
	}

}
