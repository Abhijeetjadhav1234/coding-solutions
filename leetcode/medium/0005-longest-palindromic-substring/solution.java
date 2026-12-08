class Solution {
    public boolean palindromw(String s,int i,int j){
        while(i<j){
            if(s.charAt(i)!=s.charAt(j))
            return false;
            i++;
            j--;
        }
        return true;
    }
    public String longestPalindrome(String s) {
        int maxx=0;
        int mi=0;
        int mj=0;
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                 if(palindromw(s,i,j)){
                    if(maxx<j-i+1){
                        mi=i;
                        mj=j+1;
                        maxx=j-i+1;
                    }
                 }
            }
        }
        return s.substring(mi,mj);
    }
}