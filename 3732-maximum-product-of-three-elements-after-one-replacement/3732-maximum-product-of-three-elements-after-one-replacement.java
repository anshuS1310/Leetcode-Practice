class Solution {
    public long maxProduct(int[] nums) {
        int mx1=Integer.MIN_VALUE,mx2=Integer.MIN_VALUE;
        int mn1=Integer.MAX_VALUE,mn2=Integer.MAX_VALUE;
        for(int i:nums){
            if(i>mx1){
                mx2=mx1;
                mx1=i;
            }else if(i>mx2){
                mx2=i;
            }
            if(i<mn1){
                mn2=mn1;
                mn1=i;
            }else if(i<mn2){
                mn2=i;
            }
        }
        long p1=(long) mx1*mx2*100000L;
        long p2=(long) mn1*mn2*100000L;
        long p3=(long) mn1*mx1*-100000L;
        return Math.max(p1,(Math.max(p2,p3)));
    }
}