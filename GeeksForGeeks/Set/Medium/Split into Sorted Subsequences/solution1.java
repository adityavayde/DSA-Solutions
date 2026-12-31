
import java.util.*;

class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {

        ArrayList<Integer> tails = new ArrayList<>();

        for (int num : arr) {

            int left = 0;
            int right = tails.size();

            // Find first element strictly greater than num
            while (left < right) {

                int mid = left + (right - left) / 2;

                if (tails.get(mid) <= num) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            if (left == tails.size()) {
                tails.add(num);
            } else {
                tails.set(left, num);
            }
        }

        return tails.size();
    }
}
