package arrays;

import java.util.Arrays;

public class RunningSum1480 {
    public static int[] runningSum(int[] nums) {
        int prefix[] = new int[nums.length];
        prefix[0]=nums[0];
        int curr=0;
        for(int i=1;i<nums.length;i++){
            prefix[i]=nums[i]+prefix[i-1];
        }

        System.out.print(Arrays.toString(prefix));
        return prefix;
    }
}
