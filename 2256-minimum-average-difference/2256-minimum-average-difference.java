class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sm=0;
        for(int i:nums){
            sm+=i;
        }
        long lft=0;
        long temp=Long.MAX_VALUE;
        int mn=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            lft+=nums[i];
            long lvg=lft/(i+1);
            long rvg=0;
            if(i<n-1){
                rvg=(sm-lft)/(n-i-1);
            }
            long diff=Math.abs(lvg-rvg);
            if(temp>diff){
                mn=i;
                temp=diff;
            }
        }
        return mn;
    }
}