class Solution {
public:
    int secondHighest(string s) {
        int largest = -1, secLargest = -1;
        for (char ch : s) {
            if (isdigit(static_cast<unsigned char>(ch))) {
                int digit = ch - '0';
                if (digit > largest) {
                    secLargest = largest;
                    largest = digit;
                }
                
                else if (digit < largest && digit > secLargest)
                    secLargest = digit;
            }
        }

        return secLargest;
    }
};