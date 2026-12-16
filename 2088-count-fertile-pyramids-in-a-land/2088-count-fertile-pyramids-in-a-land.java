class Solution {
    public int countPyramids(int[][] grid) {
        return ans(grid,0,1)+ans(grid,grid.length-1,-1);
    }
    private int ans(int [][]g,int r,int d){
        int cl=g[0].length;
        int []pr=new int[cl+2];
        int []cur=new int[cl+2];
        int t=0;
        for(int i=r;i>=0 && i<g.length;i+=d){
            for(int c=1;c<=cl;c++){
                if(g[i][c-1]==0){
                    cur[c]=0;
                    continue;
                }
                int h=Math.min(pr[c],Math.min(pr[c-1],pr[c+1]));
                cur[c]=h+1;
                t+=h;
            }
            int []s=pr;
            pr=cur;
            cur=s;
        }
        return t;
    }

}