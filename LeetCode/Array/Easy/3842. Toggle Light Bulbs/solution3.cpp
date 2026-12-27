//Approach (straight forward use map to keep track of ON and OFF)
//T.C : O(n)
//S.C : O(1)
class Solution {
public:
    vector<int> toggleLightBulbs(vector<int>& bulbs) {
        vector<bool> arr(101, false);

        for(int &bulb : bulbs) {
            arr[bulb] = !arr[bulb];
        }

        vector<int> result;
        for(int i = 1; i <= 100; i++) {
            if(arr[i])
                result.push_back(i);
        }

        return result;
    }
};