
class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int[] ans1=new int[n];
        
        int[] ans3=new int[n*2];
        for(int i=0;i<n;i++){
            ans1[i]=nums[i];

        }
        
        for(int i=0;i<n;i++){
           ans3[i]=ans1[i];
           ans3[i+n]=ans1[i];
        }
        return ans3;
    }
}