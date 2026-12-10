class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int m[]=new int[1000005];
        for(int i=0;i<nums.length;i++){
            m[nums[i]]=i+1;
        }
        for(int i=0;i<operations.length;i++){
            int a=m[operations[i][0]];
            nums[a-1]=operations[i][1];
            m[nums[a-1]]=a;
        }
        return nums;
    }
}