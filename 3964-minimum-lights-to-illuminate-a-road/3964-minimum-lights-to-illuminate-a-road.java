class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int df[]=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]!=0){
                int a=Math.max(0,i-lights[i]);
                int b=Math.min(n-1,i+lights[i]);
                df[a]++;
                df[b+1]--;
            }
        }
        int acb=0,adb=0,i=0;
        while(i<n){
            acb+=df[i];
            if(acb==0){
                adb++;
                if(i+1<n){
                    acb+=df[i+1];
                }
                if(i+2<n){
                    acb+=df[i+2];
                }
                i+=3;
            }else{
                i++;
            }
        }
        return adb;
    }
}