class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int m[]=new int[1000005];
        for(int i=0;i<nums.length;i++){
            m[nums[i]]=i+1;
        }
        for(int i=0;i<operations.length;i++){
            int o=m[operations[i][0]];
            nums[o-1]=operations[i][1];
            m[nums[o-1]]=o;
        }
        return nums;
    }
}