class Solution {
    public int mySqrt(int x) {
        if (x < 0) {
            throw new IllegalArgumentException("Negative input");
        }
        if (x < 2) {
            return x;
        }

        long low = 1;
        long high = x / 2;
        long ans = 0;

        while (low <= high) {
            long mid = low + (high - low) / 2;
            long square = mid * mid;

            if (square == x) {
                return (int) mid;
            } else if (square < x) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return (int) ans;
    }
}