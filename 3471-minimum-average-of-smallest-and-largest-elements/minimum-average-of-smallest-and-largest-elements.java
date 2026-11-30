class Solution {
    public double minimumAverage(int[] nums) {
        Arrays.sort(nums);
        int i = 0; //smallest no
        int j = nums.length-1; //largest no

        double average = (double)(nums[i] + nums[j])/2;

        while(i < j){
            double avg = (nums[i] + nums[j])/2.0;
            average = Math.min(avg, average);
            i++;
            j--;
        }

        return average;
    }
}