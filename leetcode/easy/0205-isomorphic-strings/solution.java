class Solution {
    public boolean isIsomorphic(String s, String t) {
       int n=s.length();
       int j=t.length();
       if(n!=j)
       return false;
       HashMap<Character,Character>map=new HashMap<>();
       HashMap<Character,Character>map2=new HashMap<>();
       for(int i=0;i<n;i++){
        char ch1=s.charAt(i);
        char ch2=t.charAt(i);
        if(map.containsKey(ch1) && map.get(ch1)!=ch2){
            return false;
        }
        if(map2.containsKey(ch2) && map2.get(ch2)!=ch1){
            return false;
        }
        map.put(ch1,ch2);
        map2.put(ch2,ch1);
       }
       return true;

    }
}