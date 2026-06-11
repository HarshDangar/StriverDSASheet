package SlidingWindow;

public class LongestSubstring {
    private static int bruteForce(String s) {
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {
            int[] freq = new int[26];

            for (int j = 0; j < s.length(); j++) {
                if (freq[s.charAt(j) - 'a'] == 1)
                    break;

                freq[s.charAt(j) - 'a'] = 1;

                int len = j - i + 1;
                maxLen = Math.max(maxLen, len);
            }
        }
        return maxLen;
    }

    //Sliding Window
    private static int optimized(String s) {
        int[] freq = new int[26];
        int ans = 0;

        int i = 0;

        for (int j = 0; j < s.length(); j++) {
            char c = s.charAt(j);
            freq[c - 'a']++;

            while (freq[c - 'a'] > 1) {
                char l = s.charAt(i);
                freq[l - 'a']--;
                i++;
            }

            ans = Math.max(ans, j - i + 1);
        }
        return ans;
    }

    public static void main(String[] args) {
        String s = "abcddabac";
        System.out.println(bruteForce(s));

        System.out.println(optimized(s));
    }
}
