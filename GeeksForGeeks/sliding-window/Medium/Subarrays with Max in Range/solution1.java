class Solution {

    private long countSubarrays(int[] arr, int x) {

        long count = 0;
        long answer = 0;

        for (int num : arr) {
            if (num <= x) {
                count++;
            } else {
                count = 0;
            }

            answer += count;
        }

        return answer;
    }

    public int countSubarrays(int[] arr, int l, int r) {

        return (int) (countSubarrays(arr, r)
                    - countSubarrays(arr, l - 1));
    }
}