class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int adults = numAdults;
        int children = numChildren + 1;

        int time = 0;

        while(children > 0) {

            int childCandies = Math.min(children, 8);
            int adultCandies = Math.min(adults, 4);


            int remaining = 12 - childCandies - adultCandies;

            childCandies += Math.min(children - childCandies, remaining);

            children -= childCandies;
            adults -= adultCandies;

            if(children > 0) {
                time += 5;
            }
        }

        return time;
    }
}