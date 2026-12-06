class Solution {
    public int maxWidthRamp(int[] nums) {
        List<Integer> s=new ArrayList<>();

        int res=0;
        for(int i=0;i<nums.length;i++){
            if(s.size()==0 || nums[s.get(s.size()-1)] > nums[i]){
                s.add(i);
            }else{
                int l=0,r=s.size()-1,m=0;
                while(l<r){
                    m=(l+r)/2;
                    if(nums[s.get(m)]>nums[i]){
                        l=m+1;
                    }else{
                        r=m;
                    }
                }
                res=Math.max(res,i-s.get(l));
            }
        }
        return res;
    }
}