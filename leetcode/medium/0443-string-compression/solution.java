class Solution {
    public int compress(char[] chars) {
        int i=0;
        int n=chars.length;
        int idx=0;
        while(i<n){
            int j=i;
            char ch=chars[i];
            while(j<n && chars[j]==ch){
              j++;
            }
            chars[idx++]=ch;
            int count=j-i;
            if(count>1){
              String s= String.valueOf(count);
              for(char c:s.toCharArray()){
                chars[idx++]=c;
              }
            }
            i=j;   
        }
        return idx;

    }
}