class Solution {
    public int maxWidthRamp(int[] nums) {
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<nums.length;i++){
            if(s.empty() || nums[i]<nums[s.peek()]){
                s.add(i);
            }
        }
        int res=0;
        for(int i=nums.length-1;i>=0;i--){
            while(!s.empty() && nums[i]>=nums[s.peek()]){
                res=Math.max(res,i-s.pop());
            }
        }
        return res;
    }
}