class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer>map1=new HashMap<>();
        for(int i:nums1){
           map1.put(i, map1.getOrDefault(i,0)+1);
        }
        int j=0;
        int n=Math.min(nums1.length,nums2.length);
        int[] ans=new int[n];
        for(int i:nums2){
            if(map1.containsKey(i)){
               ans[j++]=i;
               
                map1.remove(i);
               
    

            }

        }
        return Arrays.copyOf(ans,j);
    }
}