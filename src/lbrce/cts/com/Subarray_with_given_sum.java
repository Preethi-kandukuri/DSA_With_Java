package lbrce.cts.com;
import java.lang.*;
import java.util.Scanner;

public class Subarray_with_given_sum {
public static void main(String args[]) {
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int a[]=new int[n];
	for(int i=0;i<n;i++) {
		a[i]=sc.nextInt();
	}
	int target=sc.nextInt();
	int p1=a[0];
	int p2=a[0];
	int sum=0;
	while(p2<n) {
		sum+=a[p2];
		while(sum>target && p1<p2) {
			sum=sum-a[p1];
			
		   p1++;
	     }
		 if(target==sum) {
			   System.out.println(p1+" "+p2);
			   break;
		 }
		p2++;
		
	}
	
	}
}
