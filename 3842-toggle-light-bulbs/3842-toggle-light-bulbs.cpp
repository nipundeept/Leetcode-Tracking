class Solution {
public:
    vector<int> toggleLightBulbs(vector<int>& bulbs) {
        //since we sort the array, two pointers will be easier to track the frequrncy of each elements
        vector<int> result;
        sort(bulbs.begin(), bulbs.end());
        int n = bulbs.size(), i = 0; 
        while (i < n) {
            int j = i;
            while (j < n && bulbs[i] == bulbs[j]) {
                j++;
            }
            if ((j - i) % 2 != 0)
                result.push_back(bulbs[i]);
            i = j;
        }

        return result;
    }
};