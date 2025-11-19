package lbrce.cts.com;
import java.util.*;


public class TwoSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the SIze:");
		int n=sc.nextInt();
		System.out.println("Enter the Elements");
		int a[]=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		System.out.println("Enter the test no.of Cases");
		int t=sc.nextInt();
		while(t-->0) {
			System.out.println("Enter the Target");
		int target=sc.nextInt();
		int x=0;
		int an[]=new int[2];
		HashMap<Integer,Integer> map=new HashMap<>();
		for(int i=0;i<n;i++) {
			x=target-a[i];
			if(map.containsKey(x)){
				an[0]=map.get(x);
				an[1]=i;
			}
			map.put(a[i], i);
		}
		System.out.println(an[0]+" "+an[1]);
		
		}
	}

}
