class Solution{

    public int knapsack01(int[] wt, int[] val, int n, int W) {

        int[] prev = new int[W + 1];

        for (int i = wt[0]; i <= W; i++) {
            prev[i] = val[0];
        }

        for (int ind = 1; ind < n; ind++) {
            for (int cap = W; cap >= 0; cap--) {

                int notTaken = prev[cap];
                int taken = Integer.MIN_VALUE;

                if (wt[ind] <= cap) {
                    taken = val[ind] + prev[cap - wt[ind]];
                }

                prev[cap] = Math.max(notTaken, taken);
            }
        }

        return prev[W];
    }
}