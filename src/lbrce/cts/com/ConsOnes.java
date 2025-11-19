package lbrce.cts.com;



import java.util.Scanner;

public class ConsOnes {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements:");
        int n = sc.nextInt();
        
        int[] a = new int[n];
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int max=0;
        int count=0;
        for(int i=0;i<n;i++) {
        	if(a[i]==1) {
        		count++;
        		if(max<count)
        			max=count;
        	}
        	else {
        		count=0;
        	}
        }
        System.out.println(max);
    }
}