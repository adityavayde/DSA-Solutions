class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {

        while (x < 100) {

            int requiredTime = (x < 70) ? fastRate : slowRate;

            if(t < requiredTime) {
                break;
            }

            t -= requiredTime;
            x++;
        }

        return x;
    }
}