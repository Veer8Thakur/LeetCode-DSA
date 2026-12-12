class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int maxProd = 1, minProd = 1;
        int res = 0;
        if(n == 1) return nums[0];

        for(int num: nums){
            // if(num == 0) continue;
           
            if(num <= 0){
                int t = maxProd;
                maxProd = minProd;
                minProd = t;
            }
                maxProd = Math.max(num, num * maxProd);
                minProd = Math.min(num, num * minProd);  
            
            res = Math.max(res, Math.max(maxProd, minProd));
        }
        return res;
    }
}