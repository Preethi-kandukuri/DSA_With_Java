package lbrce.cts.com;

import java.util.Scanner;

public class Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Size");
		int n=sc.nextInt();
		int sum=0;
		System.out.println("Enter the elements:");
		for(int i=0;i<n;i++) {
          int temp=sc.nextInt();
          sum+=temp;
		}
	System.out.println("sum of elements:"+sum);
	   
	}

}
