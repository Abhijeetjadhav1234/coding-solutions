class Solution {
    public String reverseWords(String s) {
        StringBuilder ans=new StringBuilder();
        int i=s.length()-1;
        int j=i;
        while(i>=0){
                        if(ans.length()>0){
                ans.append(" ");
            }
            while(i>=0 && s.charAt(i)!=' '){
                i--;
            }
            ans.append(s.substring(i+1,j+1));

            while(i>=0 && s.charAt(i)==' '){
                i--;
            }
            
            j=i;
        }
        return ans.toString();
    }
}