class Solution {
    public int numberOfBeams(String[] bank) {
        int ans=0;
        int prv=0;

        for(int i=0; i<bank.length; i++){

            int cnt=0;

            for(int j=0; j<bank[i].length(); j++){
                if(bank[i].charAt(j) == '1') cnt++;
            }

            if(cnt == 0) continue;

            ans = ans+ prv*cnt;
            prv = cnt;
        }

        return ans;
    }
}