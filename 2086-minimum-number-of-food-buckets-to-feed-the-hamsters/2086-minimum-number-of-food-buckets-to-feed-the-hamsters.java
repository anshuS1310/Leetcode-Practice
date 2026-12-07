class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        if(hamsters.equals("H") || hamsters.startsWith("HH") || hamsters.endsWith("HH") || hamsters.contains("HHH")){
            return -1;
        }
        List<Integer> a=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(hamsters.charAt(i)=='H'){
                a.add(i);
            }
        }
        boolean f[]=new boolean[a.size()];
        int ans=0;
        for(int i=0;i<a.size()-1;i++){
            if(!f[i] && a.get(i+1)-a.get(i)==2){
                ans++;
                f[i]=true;
                f[i+1]=true;
            }
        }
        for(int i=0;i<a.size();i++){
            if(!f[i]){
                ans++;
            }
        }
        return ans;   
    }
}