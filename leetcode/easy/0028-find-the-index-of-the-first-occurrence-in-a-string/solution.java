class Solution {
    public int strStr(String haystack, String needle) {
        int ans=0;
        int i=0;
        while(i<haystack.length()){
            ans=i;
            int j=0;
            int s=i;
            while(j<needle.length() && s<haystack.length()){
                char ch1=haystack.charAt(s);
                char ch2=needle.charAt(j);
                if(ch1!=ch2){
                    break;
                }
                j++;
                s++;

            }
            if(j==needle.length()){
                return ans;
            }
            i++;
        }
        return -1;
    }
}