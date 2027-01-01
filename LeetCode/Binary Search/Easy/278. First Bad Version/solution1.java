//Approach (Binary Search on Answer)
//T.C : O(log(n))
//S.C : O(1)
// The API isBadVersion is defined for you.
// bool isBadVersion(int version);
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l = 1, h = n;
        int result = -1;

        while (l <= h) {
            int mid = l + (h - l) / 2; // avoids overflow for large inputs

            if (isBadVersion(mid)) {
                result = mid;
                h = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return result;
    }
}