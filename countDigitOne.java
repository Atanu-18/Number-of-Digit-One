//233
class Solution {
    public int countDigitOne(int n) {
        int count = 0;

        for(int i = 1; i <= n; i *= 10){
            long high = n / (i*10);
            long low = n % i;

            long curr = (n/i) % 10;

            if(curr == 0){
                count += high * i;
            } else if(curr == 1){
                count += high * i + (low + 1);
            } else {
                count += (high + 1) * i;
            }
        }

        return count;
    }
}
