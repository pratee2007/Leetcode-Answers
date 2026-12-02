class Solution {
    public int minElement(int[] nums) {
        int min = sum(nums[0]);
        for(int i=0; i<nums.length; i++){
            int m= sum(nums[i]);
            min = Math.min(m,min);
        }

        return min;

    }

    public int sum(int n){
        int s=0;
        while(n != 0){
            int last = n % 10;
            s += last;
            n /= 10; 
        }
        return s;
    }


}