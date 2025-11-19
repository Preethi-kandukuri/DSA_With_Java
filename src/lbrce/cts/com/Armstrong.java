package lbrce.cts.com;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int temp=n;
		int num=n;
		int sum=0;
		int c=0;
		while(n>0) {
			int r=n%10;
			c++;
			n/=10;
		}
		while(num>0) {
			//int r=num%10;
			sum=sum+(int)Math.pow(num%10, c);    
			//sum+=(num%10) * (num%10) * (num%10); Only workout for 3-digit numbers
			num/=10;
		}
		if(sum==temp) {
			System.out.println("Yes");
		}else {
			System.out.println("No");
		}
	}
	

}
