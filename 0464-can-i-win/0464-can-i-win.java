class Solution {
    Boolean[] dp;

    public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        if (desiredTotal <= 0) {
            return true;
        }

        int totalSum = maxChoosableInteger * (maxChoosableInteger + 1) / 2;

        if (totalSum < desiredTotal) {
            return false;
        }

        if (maxChoosableInteger >= desiredTotal) {
            return true;
        }

        dp = new Boolean[1 << maxChoosableInteger];

        return solve(0, desiredTotal, maxChoosableInteger);
    }

    private boolean solve(int mask, int remaining, int max) {
        if (dp[mask] != null) {
            return dp[mask];
        }

        for (int num = 1; num <= max; num++) {
            int bit = 1 << (num - 1);

            if ((mask & bit) == 0) {
                if (num >= remaining) {
                    return dp[mask] = true;
                }

                if (!solve(mask | bit, remaining - num, max)) {
                    return dp[mask] = true;
                }
            }
        }

        return dp[mask] = false;
    }
}