class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int i=0, j=n-1, k=n-1;
        int[] result =  new int[n];
        while(i<=j) {
            if(nums[i]*nums[i]>nums[j]*nums[j]) {
                result[k] = nums[i]*nums[i];
                i++;
                k--;
            } else if(nums[i]*nums[i]<nums[j]*nums[j]) {
                result[k] = nums[j]*nums[j];
                j--;
                k--;
            } else {
                result[k] = nums[j]*nums[j];
                j--;
                k--;
            }
        }
        return result;
    }
}