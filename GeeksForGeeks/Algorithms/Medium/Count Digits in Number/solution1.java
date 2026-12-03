class Solution {
    public int countDigits(int n) {

        int count = 1; 
        while(n/10 != 0){
            count++;
            n /= 10;
        }
        return count;
    }
}