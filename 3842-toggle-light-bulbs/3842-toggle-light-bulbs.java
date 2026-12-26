class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int []a=new int[100];
        for(int i:bulbs){
            a[i-1]++;
        }
        List<Integer> res=new ArrayList<>();
        for(int i=0;i<100;i++){
            if(a[i]%2!=0){
                res.add(i+1);
            }
        }
        return res;
    }
}