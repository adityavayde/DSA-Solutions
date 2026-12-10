class Solution {
//  To find number of platforms
public int findPlatform(int[] Arrival, int[] Departure) {
    int n = Arrival.length;

    // Sort both arrival and departure arrays
    Arrays.sort(Arrival);
    Arrays.sort(Departure);

    int ans = 1;
    int count = 1;
    int i = 1, j = 0;

    // Iterate through the arrays
    while (i < n && j < n) {
        if (Arrival[i] <= Departure[j]) {
            // Increment count
            count++;
            i++;
        } else {
            // Decrement count
            count--;
            j++;
        }
        // Find maximum
        ans = Math.max(ans, count);
    }
    return ans;
}
}