class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int ans=0;
        int mx=0;
        for(int num: nums){
           if(map.get(num)>(nums.length/2)){
            return num;
           }
        }
        return ans;

    }
}