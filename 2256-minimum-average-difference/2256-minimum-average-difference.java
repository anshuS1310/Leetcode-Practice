class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sm=0;
        for(int i:nums){
            sm+=i;
        }
        int n=nums.length;
        long lft=0,temp=Long.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){
            lft+=nums[i];
            long lvg=lft/(i+1);
            long rvg=0;
            if(i<n-1){
                rvg=(sm-lft)/(n-i-1);
            }
            long df=Math.abs(lvg-rvg);
            if(temp>df){
                ans=i;
                temp=df;
            }
        }
        return ans;
    }
}