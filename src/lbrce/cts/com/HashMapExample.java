package lbrce.cts.com;
import java.util.*;




class Solution {
    public int[] twoSum(int[] nums, int target) {
        int a[]=new int[2];
        HashMap<Integer,Integer> map=new HashMap<>();
        int x,n=nums.length;
        for(int i=0;i<n;i++){
            x=target-nums[i];
            if(map.containsKey(x)){
                a[0]=map.get((x));
                a[1]=i;
            }
            map.put(nums[i],i);
        }
        return a;
    }
}