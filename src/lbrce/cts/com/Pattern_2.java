package lbrce.cts.com;

import java.util.Scanner;

public class Pattern_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<=(n/2)+1;i++) {
			for(int j=1;j<=n;j++) {     
				if(i==j || (j==n-i+1))
					System.out.print(j);
				else
					System.out.print(" ");		
			}
			System.out.println();
		}
	}

}
/*
 

1   5
2  4 
 3  

 */