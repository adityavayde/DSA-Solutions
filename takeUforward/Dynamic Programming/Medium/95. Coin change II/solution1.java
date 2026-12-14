class Solution {
    public int MOD = (int)1e9 + 7;

    public int count(int[] coins, int N, int amount) {

        long[] prev = new long[amount + 1];

        // Initialize base condition
        for (int i = 0; i <= amount; i++) {

            if (i % coins[0] == 0)
                prev[i] = 1;

        }

        for (int ind = 1; ind < N; ind++) {

            long[] cur = new long[amount + 1];
            for (int target = 0; target <= amount; target++) {

                // Number of ways without taking current coin
                int notTaken = (int)prev[target];

                int taken = 0;
                if (coins[ind] <= target)
                    // Number of ways by taking current coin
                    taken = (int)cur[target - coins[ind]];

                // Total number of ways for current target
                cur[target] = (notTaken + taken) % MOD;
            }

            prev = cur;
        }

        return (int)prev[amount];
    }
}