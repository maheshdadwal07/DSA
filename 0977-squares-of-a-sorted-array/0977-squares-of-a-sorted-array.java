class Solution {
    public int[] sortedSquares(int[] nums) {
        int i=0;
        int n=nums.length;
        int j=n-1; 
        int ans[]=new int[n];
        int idx=n-1;
        while(i<=j){
           int lsq=nums[i]*nums[i];
           int rsq=nums[j]*nums[j];
            if(lsq>=rsq){
                ans[idx]=lsq;
                i++;
                idx--;
            }
            else{
                ans[idx]=rsq;
                j--;
                idx--;
            }
        }
        return ans;
    }
}