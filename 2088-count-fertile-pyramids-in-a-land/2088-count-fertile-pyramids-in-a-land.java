class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid,0,1) + count(grid,grid.length-1,-1); 
    }
    private int count(int [][] g, int i,int j){
        int n=g[0].length;
        int pr[]=new int[n+2];
        int cr[]=new int[n+2];
        int t=0;
        for(int a=i;a>=0 && a<g.length;a+=j){
            for(int r=1;r<=n;r++){
                if(g[a][r-1]==0){
                    cr[r]=0;
                    continue;
                }
                int h=Math.min(pr[r],Math.min(pr[r-1],pr[r+1]));
                cr[r]=h+1;
                t+=h;
            }
            int []s=pr;
            pr=cr;
            cr=s;
        }
        return t;
    }
}
