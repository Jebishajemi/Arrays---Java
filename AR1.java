package h;
import java.util.Scanner;
public class AR1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int[]score=new int[5];

		score[0]=sc.nextInt();
		score[1]=sc.nextInt();
		score[2]=sc.nextInt();
		score[3]=sc.nextInt();
		score[4]=sc.nextInt();
		System.out.println(score[0]+score[1]+score[2]+score[3]+score[4]);
	}
}