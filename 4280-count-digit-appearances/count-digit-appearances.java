class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        StringBuilder sb = new StringBuilder();

        for(int num : nums) sb.append(num);

        char target = (char)('0'+digit);

        int cnt=0;
        for(int i =0; i<sb.length(); i++){
            if(sb.charAt(i) == target) cnt++;
        }

        return cnt;
        
    }
}