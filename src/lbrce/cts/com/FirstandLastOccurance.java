package lbrce.cts.com;

import java.util.Scanner;

public class FirstandLastOccurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the sixe:");
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++) 
			a[i]=sc.nextInt();
		System.out.println("enter the key:");
		int k=sc.nextInt();
		int res[]=firstandLast(a,n,k);
		System.out.println("first:"+res[0]+"   last:"+res[1]);
	}
    public static int[] firstandLast(int a[],int n,int k) {
    	int last=-1;
    	int first=-1;
    	int p1=0;
    	int p2=n-1;
    	while(p1<=p2) {
    		if(first==-1 && a[p1]==k)
    			first=p1;
    		if(last==-1 && a[p2]==k)
    			last=p2;
    		if(first!=-1 && last!=-1)
    			break;
    		p1++;
    		p2--;
    	}
    	return new int[] {first,last};
    }
}
