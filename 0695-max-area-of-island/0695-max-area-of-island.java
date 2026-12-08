class Solution {
    private int mr,mc,c;
    public int maxAreaOfIsland(int[][] grid) {
        c=0;
        mr=grid.length;
        mc=grid[0].length;
        for(int i=0;i<mr;i++){
            int a=0;
            for(int j=0;j<mc;j++){
                if(grid[i][j]==1){
                    c=Math.max(c,dfs(grid,i,j,a));
                }
            }
        }
        return c;        
    }
    private int dfs(int [][] grid,int i,int j,int a){
        a+=grid[i][j];
        grid[i][j]=0;
        if(i<mr-1 && grid[i+1][j]==1){
            a=dfs(grid,i+1,j,a);
        }
        if(j<mc-1 && grid[i][j+1]==1){
            a=dfs(grid,i,j+1,a);
        }
        if(i>0 && grid[i-1][j]==1){
            a=dfs(grid,i-1,j,a);
        }
        if(j>0 && grid[i][j-1]==1){
            a=dfs(grid,i,j-1,a);
        }
        return a;
    }
}