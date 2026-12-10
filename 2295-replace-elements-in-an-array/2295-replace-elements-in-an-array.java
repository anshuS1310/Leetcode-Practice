class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> mp1=new HashMap<>();
        Map<Integer,Integer> mp2=new HashMap<>();
        for(int i[]:operations){
            int a=i[0];
            int b=i[1];
            if(mp2.containsKey(a)){
                int ov=mp2.remove(a);
                mp1.put(ov,b);
                mp2.put(b,ov);
            }else{
                mp1.put(a,b);
                mp2.put(b,a);
            }
        }
        for(int i=0;i<nums.length;i++){
            if(mp1.containsKey(nums[i])){
                nums[i]=mp1.get(nums[i]);
            }
        }
        return nums;
    }
}