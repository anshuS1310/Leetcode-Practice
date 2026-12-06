class Solution {
    public int maxWidthRamp(int[] nums) {
        int [] s=new int[nums.length];
        int t=-1;
        for(int i=0;i<nums.length;i++){
            if(t<0 || nums[i]<nums[s[t]]){
                s[++t]=i;
            }
        }
        int res=0;
        for(int i=nums.length-1;i>=0;i--){
            while(t>=0 && nums[s[t]]<=nums[i]){
                res=Math.max(res,i-s[t]);
                t--;
            }
        }
        return res;
    }
}