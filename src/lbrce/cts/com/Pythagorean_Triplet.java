package lbrce.cts.com;

import java.util.Scanner;

public class Pythagorean_Triplet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		int f=0;
		for(int i=0;i<n;i++)
		{
			for(int j=i+1;j<n;j++) {
				for(int k=j+1;k<n;k++) {
				if(a[i]*a[i]+a[j]*a[j]==a[k]*a[k] ||
						a[i]*a[i]+a[k]*a[k]==a[j]*a[j] ||
						a[k]*a[k]+a[j]*a[j]==a[i]*a[i])
				{
					f=1;
					break;
				}
				}
			}
		}
		if(f==1)
			System.out.println("True");
		else
			System.out.println("False");
			
	}

}
