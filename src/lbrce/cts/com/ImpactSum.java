package lbrce.cts.com;

import java.util.Scanner;

public class ImpactSum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements:");
        int n = sc.nextInt();
        
        int[] a = new int[n];
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        
        System.out.println("Enter the value for C:");
        int c = sc.nextInt();

        int[] res = impactSum(a, c);
        
        System.out.println("Resulting array:");
        for (int i = 0; i < res.length; i++) {
            System.out.println(res[i]);
        }
        
        sc.close();
    }

    public static int[] impactSum(int[] a, int c) {
        int[] b = new int[a.length];
        int sum = 0;

        // Calculate the total sum of all elements in the array
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }

        // Apply the Impact Sum logic
        for (int i = 0; i < a.length; i++) {
            int impactSum = sum - a[i];
            
            if (impactSum > c) {
                b[i] = c;
            } else {
                b[i] = impactSum;
            }
        }
        
        return b;
    }
}