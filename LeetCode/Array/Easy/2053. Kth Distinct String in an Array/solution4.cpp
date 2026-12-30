//Approach (Use Map) --- NOTE : You can use unordered_set as well
//T.C : O(n)
//S.C : O(n)
class Solution {
public:
    string kthDistinct(vector<string>& arr, int k) {
        unordered_map<string, int> mp;

        for (string& str : arr) {
            mp[str]++;
        }

        for (string& str : arr) {

            if (mp[str] == 1) {
                k--;
            }

            if (k == 0) {
                return str;
            }
        }

        return "";
    }
};