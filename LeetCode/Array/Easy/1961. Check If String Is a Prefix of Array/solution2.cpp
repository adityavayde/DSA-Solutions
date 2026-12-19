//Approach-1 (Brute Force)
//T.C : O(m+n), where n = s.length() and m = total length of all words.
//S.C : O(m+n)
class Solution {
public:
    bool isPrefixString(string s, vector<string>& words) {
        string check;
        
        for(string &word : words) {
            check += word;
            
            if(check == s) 
              return true;
        }
        
        return false;
    }
};