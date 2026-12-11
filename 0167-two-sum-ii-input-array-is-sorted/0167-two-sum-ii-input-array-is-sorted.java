class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n=numbers.length;
        int right=0;
        int left=n-1;
        
        while(left>right){
            int sum=numbers[right]+numbers[left];
        if(sum==target){
            return new int[]{right+1,left+1};
        }
        if(sum<target){
            right++;
        }
        else{
            left--;
        }
        }
        return new int[]{-1,-1};
    }
}