class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> ans=new ArrayList<>();
        for(int i=0;i<land.length;i++){
            for(int j=0;j<land[0].length;j++){
                if(land[i][j]==1){
                    ans.add(fd(land,i,j));
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
    private int[] fd(int [][] g,int i,int j){
        int r=i;
        int c=j;
        for(int a=i;a<g.length;a++){
            if(g[a][j]==0){
                break;
            }
            r=a;
        }

        for(int b=j;b<g[0].length;b++){
            if(g[i][b]==0){
                break;
            }
            c=b;
        }
        for(int a=i;a<=r;a++){
            for(int b=j;b<=c;b++){
                g[a][b]=0;
            }
        }
        return new int[]{i,j,r,c};
    }
}