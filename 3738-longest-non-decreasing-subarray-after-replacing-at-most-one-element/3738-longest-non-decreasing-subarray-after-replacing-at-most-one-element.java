class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        if(n<=1){
            return n;
        }
        int prs=-1;
        int crs=0;
        int mxl=1;
        for(int cre=0;cre<n;cre++){
            if(cre+1<n && nums[cre]<=nums[cre+1]){
                continue;
            }
            int crsz=cre-crs+1;
            mxl=Math.max(mxl,crsz);
            if(prs!=-1){
                int pre=crs-1;
                int prsz=pre-prs+1;
                int cd;
                if(prsz==1 || crsz==1){
                    cd=prsz+crsz;
                }else{
                    int a=nums[pre-1];
                    int b=nums[pre];
                    int c=nums[crs+1];
                    int d=nums[crs];
                    if(b<=c || a<=d){
                        cd=prsz+crsz;
                    }else{
                        cd=Math.max(prsz,crsz)+1;
                    }                    
                }
                mxl=Math.max(cd,mxl);
            }
            prs=crs;
            crs=cre+1;
        }
        return mxl;
    }
}