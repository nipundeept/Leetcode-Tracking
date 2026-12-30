class Solution {
public:
    string kthDistinct(vector<string>& arr, int k) {
        int n = static_cast<int>(arr.size());

        vector<bool> distinct(n, true);
        unordered_map<string, int> map;

        for (int i = 0; i < n; ++i) {
            if(map.contains(arr[i])) {
                distinct[i] = false;
                distinct[map[arr[i]]] = false;
            }
            else
            map[arr[i]] = i;
        }

        int i = k; string result;
        for (int j = 0; j < n; ++j) {
            if (distinct[j]) {
                result = arr[j];
                i--;
            }
            if (i == 0) {
                break;
            }
        }
        
        if (i != 0) {
            return "";
        }
        return result;
    }
};