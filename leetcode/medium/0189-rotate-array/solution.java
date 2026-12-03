class Solution {
    public void rotate(int[] nums, int k) {
       int[] ans=new int[nums.length];
       int n=nums.length;
       for(int i=0;i<n;i++){
        ans[(i+k)%n]=nums[i];
       }
       for(int i=0;i<n;i++){
        nums[i]=ans[i];
       }
    }
}