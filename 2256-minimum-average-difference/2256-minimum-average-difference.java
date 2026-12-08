class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long sum[]=new long[n];
        long st=0;
        for(int i=0;i<n;i++){
            st+=nums[i];
            sum[i]=st;
        }

        long avg=Integer.MAX_VALUE;
        int idx=-1;

        for(int i=0;i<n;i++){
            long avgDiff=Math.abs((sum[i])/(i+1)-(i==n-1?0:(st-sum[i])/(n-i-1)));
            if(avgDiff<avg){
                avg=avgDiff;
                idx=i;
            }
        }
        

        return idx;
    }
}