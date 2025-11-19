package lbrce.cts.com;

import java.util.Scanner;

public class Mountain {
	public static void main(String args[]) {
		
		Scanner sc=new Scanner(System.in);
		int max=Integer.MIN_VALUE;
		String[] str=sc.nextLine().split(" ");
		int a[]=new int[str.length];
		for(int i=0;i<str.length;i++) {
			a[i]=Integer.parseInt(str[i]);
		}
		for(int i=1;i<str.length-1;i++) {
			
			if(a[i-1]<a[i]&& a[i]>a[i+1]) {
				int l=i;
				int r=i;
			
			while(l>0 &&  a[l-1]<a[l] ) {
				l--;
				
			}while(a[r+1]<a[r] && a[r]<str.length) {
				r++;
			}
			int sum=r-l+1;
			max=Math.max(max, sum);
			
			}
		}
		System.out.println(max);
		
		
	}

}
