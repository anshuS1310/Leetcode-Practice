class Solution {
    public int[][] findFarmland(int[][] land) {
        int r=land.length;
        int c=land[0].length;
        int m=land.length;
        int n=land[0].length;
        List<int[]> res=new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1){
                    res.add(dfs(land,i,j));
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
    private int[] dfs(int [][]l,int r,int c){
        int rm=r;
        int cm=c;
        int m=l.length;
        int n=l[0].length;
        for(int i=r;i<m;i++){
            if(l[i][c]==0){
                break;
            }
            rm=i;
        }
        for(int i=c;i<n;i++){
            if(l[r][i]==0){
                break;
            }
            cm=i;
        }
        for(int i=r;i<=rm;i++){
            for(int j=c;j<=cm;j++){
                l[i][j]=0;
            }
        }
        return new int[]{r,c,rm,cm};

    }
}