class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int left = n-2;
        while(left >= 0 && nums[left] >= nums[left+1]){
            left--;
        }
        if(left >= 0){
            int right = n-1;
            while(nums[right] <= nums[left]) right--;
            swap(nums, left, right);
        }
        reverse(nums, left + 1, n-1);
    }
    public void swap(int nums[], int left, int right){
        int t = nums[left];
        nums[left] = nums[right];
        nums[right] = t;
    }
    public void reverse(int nums[], int left, int right){
        while(left < right){
            swap(nums, left, right);
            left++;
            right--;
        }
    }
}