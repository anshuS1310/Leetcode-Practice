class Solution {
    private int[] parent;
    private int fd(int x){
        if(parent[x]!=x){
            parent[x]=fd(parent[x]);
        }
        return parent[x];
    }
    private void un(int x,int y){
        int r=fd(x);
        int l=fd(y);
        if(r!=l){
            parent[r]=l;
        }
    }
    public int minimumHammingDistance(int[] source, int[] target, int[][] allowedSwaps) {
        parent = new int [source.length];
        for(int i=0;i<source.length;i++){
            parent[i]=i;
        }
        for(int i[]:allowedSwaps){
            un(i[0],i[1]);
        }
        HashMap<Integer,Integer>[] mp=new HashMap [source.length];
        for(int i=0;i<parent.length;i++){
            int r=fd(i);
            if(mp[r]==null){
                mp[r]=new HashMap<>();
            }
            mp[r].put(source[i],mp[r].getOrDefault(source[i],0)+1);
        }
        int hd=0;
        for(int i=0;i<source.length;i++){
            int r=fd(i);
            HashMap<Integer,Integer> mp2=mp[r];
            int t=mp2.getOrDefault(target[i],0);
            if(t==0){
                hd++;
            }else{
                if(t==1){
                    mp2.remove(target[i]);
                }else{
                    mp2.put(target[i],t-1);
                }   
            }
        }
        return hd; 
    }
}