class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        if(n == 0) return ;
        if(m == 0) {
             for(int x = 0; x < n; x++) {
        nums1[x] = nums2[x];
    } return ;
        }
        int[] arr = new int[m+n];
        int i = 0, j = 0;
        for(int x = 0; x<m+n; x++){
            if(i < m && j < n && nums1[i] <= nums2[j]){
                arr[x] = nums1[i];
                i++;
            }
            else if(i < m && j < n && nums1[i] > nums2[j]){
                arr[x] = nums2[j];
                j++;
            }
            else if(i >= m && j < n){
                arr[x] = nums2[j++];
            }
            else if(j >= n && i < m){
                arr[x] = nums1[i++];
            }
        }
        for(int x = 0; x<m+n; x++){
            nums1[x] = arr[x];
        }
    }
}