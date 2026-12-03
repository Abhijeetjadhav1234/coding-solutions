class Solution {
    public int thirdMax(int[] nums) {
        ArrayList<Integer>ans=new ArrayList<>();
        for(int i:nums){
            ans.add(i);
        }
        Collections.sort(ans,Collections.reverseOrder());
        int n=ans.size();
        int cnt=1;
        if(n<3){
            return ans.get(0);
        }
        
        int prev=ans.get(0);
        for(int i=1;i<n;i++){
          if(ans.get(i)!=prev){
            prev=ans.get(i);
            cnt++;
          }
          if(cnt==3){
            return prev;
          }
        }
        return ans.get(0);
    }
}