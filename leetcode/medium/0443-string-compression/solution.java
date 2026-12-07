class Solution {
    public int compress(char[] chars) {
        int i=0;
        int n=chars.length;
        StringBuilder sb=new StringBuilder();
        while(i<n){
            int j=i;
            char ch=chars[i];
            while(j<n && chars[j]==ch){
              j++;
            }
            int count=j-i;
            sb.append(ch);
            if(count>1){
              sb.append(count);
            }
            i=j;   
        }
        for(int k=0;k<sb.length();k++){
            chars[k]=sb.charAt(k);
        }
        return sb.length();

    }
}