class Solution {
    public int minimumBuckets(String hamsters) {
        char a[]=hamsters.toCharArray();
        int ans=0;
        for(int i=0;i<a.length;i++){
            if(a[i]=='H'){
                if(i>0 && a[i-1]=='B'){
                    continue;
                }
                if(i<a.length-1 && a[i+1]=='.'){
                    a[i+1]='B';
                    ans++;
                }else if(i>0 && a[i-1]=='.'){
                    a[i-1]='B';
                    ans++;
                }else{
                    return -1;
                }
            }
        }
        return ans;   
    }
}