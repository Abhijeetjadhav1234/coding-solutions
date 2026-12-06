class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(1==s.length())
        return 1;

        int ans=0;
        int l=0;
            Set<Character>set=new HashSet<>();
            for(int i=0;i<s.length();i++){
                char ch=s.charAt(i);
                while(set.contains(ch)){
                    set.remove(s.charAt(l));
                    l++;
                }
                set.add(ch);
                ans=Math.max(ans,set.size());
                
            } 
        
        return ans;
    }
}