package lbrce.cts.com;
import java.util.*;

public class ArrayDuplicateEleHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++)
			 a[i]=sc.nextInt();
	    HashMap<Integer,Integer> hmap=new HashMap<>();
	    for(int i: a)
	    	hmap.put(i,hmap.getOrDefault(i,0)+1);
	    for(Map.Entry<Integer,Integer> entry: hmap.entrySet())
	    {
	    	if(entry.getValue()>1)
	    		System.out.println(entry.getKey());
	    }

	}

}
