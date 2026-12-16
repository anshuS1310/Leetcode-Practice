class Solution {
    public int longestSubarray(int[] nums)  {
        int n=nums.length;
        if (n<=2){
            return n;
        }
        int []ltr=new int[n];
        int []rtl=new int[n];
        ltr[0]=1;
        int mxr=0;
        for(int i=1;i<n;i++){
            ltr[i]=(nums[i]>=nums[i-1] ? ltr[i-1]+1 : 1 );
            mxr=Math.max(ltr[i],mxr);
        }
        rtl[n-1]=1;
        for(int i=n-2;i>=0;i--){
            rtl[i]=(nums[i]<=nums[i+1] ? rtl[i+1]+1:1);
        }
        if(mxr==n){
            return n;
        }
        int ans=mxr+1;
        List<Integer> arr=new ArrayList<>();
        for(int i=0;i<n-1;i++){
            if(nums[i]>nums[i+1]){
                arr.add(i);
            }
        }
        for(int i:arr){
            if(i==0 || i==n-2 || nums[i-1]<=nums[i+1] || nums[i]<=nums[i+2]){
                ans=Math.max(ans,ltr[i]+rtl[i+1]);
            }
        }
        return ans;

    }
}