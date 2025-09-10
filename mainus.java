package Array_practice;

public class mainus {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=10;
		int arr[]= {1,2,3,4,5,6,7,8,9,10};
		//int dif=0;
		int res=0;
		for(int i=n-1;i<0;i++) {
			res=arr[n-1]-arr[i];
		}
		
		System.out.println(res);


	}

}
