class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        String[] w=s.split("\\s+");
        String r="";
         for(int i=w.length-1;i>=0;i--){
         r=r+w[i];
         if(i>0){
            r=r+" ";
         }
         }  
         return r;
           }
}