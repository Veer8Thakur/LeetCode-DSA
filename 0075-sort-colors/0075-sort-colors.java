class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        int left = 0, right = n-1;
        int mid = 0;
        while(mid <= right){

            if(nums[mid] == 1) mid++;
            else if(nums[mid] == 0){
                swap(nums, left, mid);
                left++;
                mid++;
            } 
            else{
                swap(nums, mid, right);
                right--;
            }

        }
    }
    public void swap(int[] nums, int a, int b){
        int t = nums[a];
        nums[a] = nums[b];
        nums[b] = t;
    }
}