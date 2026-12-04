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
        Map<Integer,List<Integer>> mp=new HashMap<>();
        for(int i=0;i<parent.length;i++){
            int r=fd(i);
            mp.computeIfAbsent(r,k->new ArrayList<>()).add(i);
        }
        int hd=0;
        for(List<Integer> ind:mp.values()){
            Map<Integer,Integer> mp2=new HashMap<>();
            for(int i:ind){
                mp2.put(source[i],mp2.getOrDefault(source[i],0)+1);
            }
            for(int i:ind){
                int t=target[i];
                int s=mp2.getOrDefault(t,0);
                if(s>0){
                    mp2.put(t,s-1);
                }else{
                    hd++;
                }
            }
        }
        return hd; 
    }
}