class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        int i=0,j=0;
        List<int[]> arr=new ArrayList<>();
        while(i<nums1.length && j<nums2.length){
            if(nums1[i][0]<nums2[j][0]){
                arr.add(nums1[i]);
                i++;
            }else if(nums1[i][0]>nums2[j][0]){
                arr.add(nums2[j]);
                j++;
            }else{
                int [] n=new int[2];
                n[0]=nums1[i][0];
                n[1]=nums1[i][1]+nums2[j][1];
                arr.add(n);
                i++;
                j++;
            }
        }
        while (i < nums1.length) {
            arr.add(nums1[i++]);
        }
        while (j < nums2.length) {
            arr.add(nums2[j++]);
        }
        return arr.toArray(new int[arr.size()][]);
    }
}