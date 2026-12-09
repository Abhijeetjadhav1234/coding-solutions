class Solution {
    public int[] sortedSquares(int[] nums) {
      for(int i=0;i<nums.length;i++){
        nums[i]=nums[i]*nums[i];
      }
      
      int n=nums.length;
      int l=0;
      int r=n-1;
      int ind=n-1;
      int[] ans=new int[n];
      while(ind>=0){
        if(nums[l]<nums[r]){
            ans[ind--]=nums[r];
            r--;
        }
        else{
            ans[ind--]=nums[l];
            l++;
        }

      }

      
      return ans;

    }
}