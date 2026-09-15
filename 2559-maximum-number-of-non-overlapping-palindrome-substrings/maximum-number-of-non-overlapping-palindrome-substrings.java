class Solution {
    public int maxPalindromes(String s, int k) {
        int n = s.length();
        int ans = 0;
        int lastEnd = -1; // Tracks the end index of the last chosen palindrome

        // We start checking from index k - 1 as that's the earliest a length k string can end
        for (int i = k - 1; i < n; i++) {
            
            // 1. Check if there's a valid palindrome of length k ending at i
            if (i - k + 1 > lastEnd && isPalindrome(s, i - k + 1, i)) {
                ans++;
                lastEnd = i;
            } 
            // 2. Check if there's a valid palindrome of length k + 1 ending at i
            else if (i - k >= 0 && i - k > lastEnd && isPalindrome(s, i - k, i)) {
                ans++;
                lastEnd = i;
            }
        }

        return ans;
    }

    // Helper method to check if a substring is a palindrome
    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}