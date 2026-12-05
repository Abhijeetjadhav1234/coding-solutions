class Solution {
    public int strStr(String haystack, String needle) {
        int h=haystack.length();
        int n=needle.length();
        if(h<n){
            return -1;
        }

        for(int i=0;i<h;i++){
            int j=0;
            int e=i+1;
            while(j<n){
                if(j==n-1){
            return e-1;
           }
                char ch=haystack.charAt(i);
            char ch2=needle.charAt(j);
           if(ch!=ch2){
            i=e;
            break;
           }
           
           j++;
           i++;
            }
       
        }
        return -1;
    }
}