class Solution {
    public int maxArea(int[] h) {
        int ans=0;
        int i=0,j=h.length-1;
        while(i<j){
            int l=Math.min(h[i],h[j]);
            int b=j-i;
            if(h[i]<h[j]){
                i++;
            }else{
                j--;
            }
            ans=Math.max(l*b,ans);
        }
        return ans;
    }
}