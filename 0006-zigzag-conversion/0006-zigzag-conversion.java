class Solution {
    public String convert(String s, int numRows) {
        if(numRows==1 || numRows>s.length()){
            return s;
        }
        int id=0;
        char ar[]=new char[s.length()];
        int g=2*(numRows-1);
        for(int i=0;i<numRows;i++){
            for(int j=i;j<s.length();j+=g){
                ar[id++]=s.charAt(j);
                if(i>0 && i<numRows-1 && j+g-(2*i)<s.length()){
                    ar[id++]=s.charAt(j+g-(2*i));
                }
            }
        }
        return new String(ar);
    }
}