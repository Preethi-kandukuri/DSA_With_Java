package lbrce.cts.com;

import java.util.Scanner;

public class Missing_number_in_an_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			// TODO Auto-generated method stub
			Scanner sc=new Scanner(System.in);
			int sum=0;
			int n=sc.nextInt();
			int a[]=new int[n];
			
			for(int i=0;i<n;i++) {
				sum+=sc.nextInt();
			}
			int given=n*(n+1)/2;
			System.out.println(given-sum);
			
	}

}

