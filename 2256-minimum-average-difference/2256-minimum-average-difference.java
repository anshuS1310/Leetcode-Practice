class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long pr[]=new long[n];
        pr[0]=nums[0];
        for(int i=1;i<n;i++){
            pr[i]+=pr[i-1]+nums[i];
        }
        int ans=0;
        Long chk=Long.MAX_VALUE;
        for(int i=0;i<n-1;i++){
            if(chk>Math.abs((pr[i]/(i+1)) - (pr[n-1]-pr[i])/(n-1-i))){
                ans=i;
                chk=Math.abs((pr[i]/(i+1)) - (pr[n-1]-pr[i])/(n-1-i));
            }
        }
        if(chk>Math.abs(pr[n-1]/n)){
            return n-1;
        }
        else return ans;
    }
}