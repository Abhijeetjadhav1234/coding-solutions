class Solution {
    public int missingNumber(int[] nums) {
       int sum1=0;
       int sum2=0;
       int n=nums.length;
       for(int i=1;i<=n;i++){
          sum1+=i;
       } 
       for(int i=0;i<n;i++){
        sum2+=nums[i];
       }

       int ans=sum1-sum2;
       return ans;
    }
}