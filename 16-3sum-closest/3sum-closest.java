class Solution {
    public int threeSumClosest(int[] nums, int target) {
     int n=nums.length;
     Arrays.sort(nums);
     int result=nums[0]+nums[1]+nums[2];

     for(int i=0; i<n; i++){
        int j=i+1, k=n-1;
        if(i>0 && nums[i]==nums[i-1]) continue;
        while(j<k){
            int sum =nums[i]+nums[j]+nums[k];
                     
            if (Math.abs(target - sum) < Math.abs(target - result))
               result=sum;

            if(sum==target) return target;
            else if(sum<target) j++;
            else k--;
        }
    }
    return result;   
    }
}