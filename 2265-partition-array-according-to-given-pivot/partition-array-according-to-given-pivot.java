class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int n = nums.length;
        int left = 0;
        int right = n-1;

        int[] ans = new int[n];

        for(int i=0; i<n; i++){
            if(nums[i] < pivot){  // for left-part
                ans[left] = nums[i];
                left++;
            }

            if(nums[n-1-i] > pivot){  //for right-part
                ans[right] = nums[n-1-i];
                right--;
            }
        }

        while(left <= right){
            ans[left] = pivot;
            left++;
        }

        return ans;
    }
}