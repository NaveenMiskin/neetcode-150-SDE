class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        int ans = left;
        for(long i = (long)left + 1; i <= right; i++) {
            ans &= (int)i;
            if(ans == 0) {
                break;
            }
        }
        return ans;
    }
}