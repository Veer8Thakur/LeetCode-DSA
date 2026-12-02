class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        int cnt = 1, curNum = nums[0];
        for(int i = 1; i<n; i++){
            if(nums[i] == curNum) {
                cnt++;
                curNum = nums[i];
            }
            else{
                if(cnt > 0) cnt--;
                else {
                    cnt = 0;
                    curNum = nums[i];
                }
            }
        }
        return curNum;
    }
}