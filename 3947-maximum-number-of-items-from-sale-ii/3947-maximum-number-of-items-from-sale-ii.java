class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int mxf=0;
        int mnp=Integer.MAX_VALUE;
        for(int i[]:items){
            mxf=Math.max(mxf,i[0]);
            mnp=Math.min(mnp,i[1]);
        }
        int [] fact=new int[mxf+1];
        for(int i[]:items){
            fact[i[0]]++;
        }
        int [] multi = new int[mxf+1];
        Arrays.sort(items,(a,b)-> Integer.compare(a[1],b[1]));
        long rem=budget;
        long ans=0;
        for(int i[]:items){
            int ft=i[0],pr=i[1];
            if (pr >= 2L * mnp || rem < pr) break;
            if(multi[ft]==0){
                for(int j=ft;j<=mxf;j+=ft){
                    multi[ft]+=fact[j];
                }
            }
            int fl=multi[ft]-1;
            if(fl>0){
                long t=Math.min(fl,rem/pr);
                rem-=t*pr;
                ans+=2*t;
            }
        }
        ans+=rem/mnp;
        return (int) ans;
    }
}