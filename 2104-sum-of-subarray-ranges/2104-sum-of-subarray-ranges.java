class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long smx=0,smn=0;
        for(int i=0;i<n;i++){
            int l=i-1;
            while(l>=0 && nums[l]<=nums[i] ){
                l--;
            }
            int r=i+1;
            while(r<n && nums[r]<nums[i]){
                r++;
            }
            long c=(long)(i-l) * (r-i);
            smx+=nums[i]*c;
        }
        for(int i=0;i<n;i++){
            int l=i-1;
            while(l>=0 && nums[l]>=nums[i] ){
                l--;
            }
            int r=i+1;
            while(r<n && nums[r]>nums[i]){
                r++;
            }
            long c=(long)(i-l) * (r-i);
            smn+=nums[i]*c;
        }
        return smx-smn;
    }
}