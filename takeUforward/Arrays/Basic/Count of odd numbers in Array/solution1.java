class Solution {

    public int countOdd(int[] arr, int n) {
        int count = 0;
        // Iterate through the array
        for (int i = 0; i < n; i++) {
        //  Check for odd values and increment
            if (arr[i] % 2 != 0) {
                count++;
            }
        }
        return count;
    }
}