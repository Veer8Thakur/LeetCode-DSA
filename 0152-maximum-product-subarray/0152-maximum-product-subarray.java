// class Solution {
//     public int maxProduct(int[] nums) {
//         int max = nums[0], min = nums[0], res = nums[0];
//         for(int i = 1; i<nums.length; i++){
//             if(nums[i] < 0){
//                 int temp = max;
//                 max = min;
//                 min = temp;
//             }
//             max = Math.max(nums[i], nums[i] * max);
//             min = Math.min(nums[i], nums[i] * min);
//             res = Math.max(max, res);
//         }
//         return res;
//     }
// }

class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int ans = nums[0];

        // traverse from left to right
        int product = 1;
        for(int i = 0; i<n; i++){
            product *= nums[i];
            ans = Math.max(product, ans);
            if(product == 0) product = 1;
        }

        // traverse from right to left
        product = 1;
        for(int i=n-1; i>=0; i--){
            product *= nums[i];
            ans = Math.max(product, ans);
            if(product==0) product = 1;
        }
        return ans;
    }
}