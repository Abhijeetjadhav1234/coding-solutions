class Solution {
    public boolean isPalindrome(String s) {
        int i=0;
        int l=s.length()-1;
        while(i<l){
            char ch1=s.charAt(i);
            char ch2=s.charAt(l);
            if(!Character.isLetterOrDigit(ch1)){
                i++;
            }
            else if(!Character.isLetterOrDigit(ch2)){
                l--;
            }
            else {if(Character.toLowerCase(ch1)!=Character.toLowerCase(ch2)){
                return false;
            }
            l--;
            i++;}
        }
        return true;
    }
}