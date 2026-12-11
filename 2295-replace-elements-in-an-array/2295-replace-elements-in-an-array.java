class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> m1=new HashMap<>();
        Map<Integer,Integer> m2=new HashMap<>();
        for(int o[]:operations){
            int a=o[0];
            int b=o[1];
            if(m2.containsKey(a)){
                int v=m2.remove(a);
                m1.put(v,b);
                m2.put(b,v);
            }else{
                m1.put(a,b);
                m2.put(b,a);
            }
        }
        for(int i=0;i<nums.length;i++){
            if(m1.containsKey(nums[i])){
                nums[i]=m1.get(nums[i]);
            }
        }
        return nums;
    }
}