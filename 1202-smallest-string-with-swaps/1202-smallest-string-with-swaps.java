class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int p[]=new int[s.length()];
        for(int i=0;i<s.length();i++){
            p[i]=i;
        }
        for(List<Integer> pr : pairs){
            un(p,pr.get(0),pr.get(1));
        }
        Map<Integer,List<Integer>> gp=new HashMap<>();
        for(int i=0;i<p.length;i++){
            int r=fd(p,i);
            gp.computeIfAbsent(r,k->new ArrayList<>()).add(i);
        }
        char res[]=s.toCharArray();
        for(List<Integer> pr:gp.values()){
            List<Character> n=new ArrayList<>();
            for(int i:pr){
                n.add(res[i]);
            }
            Collections.sort(n);
            for(int i=0;i<n.size();i++){
                res[pr.get(i)]=n.get(i);
            }
        }
        return new String(res);
    }
    private int fd(int []p,int x){
        if(p[x]!=x){
            p[x]=fd(p,p[x]);
        }
        return p[x];
    }
    private void un(int []p,int a,int b){
        int ra=fd(p,a);
        int rb=fd(p,b);
        if(ra!=rb){
            p[rb]=ra;
        }
    }
}