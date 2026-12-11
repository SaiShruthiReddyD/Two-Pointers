import java.util.*;
public class LongRepCharReplace {
    static int longRepCharReplace(String s, int k) {
        HashMap<Character, Integer> hm = new HashMap<>();
        int i = 0;        // left pointer
        int maxOcc = 0;  // max frequency in current window
        int maxLen = 0;
        for (int j = 0; j < s.length(); j++) {
            char c = s.charAt(j);
            hm.put(c, hm.getOrDefault(c, 0) + 1);
            maxOcc = Math.max(maxOcc, hm.get(c));
            // shrink window if invalid
            while ((j - i + 1) - maxOcc > k) {
                char leftChar = s.charAt(i);
                hm.put(leftChar, hm.get(leftChar) - 1);
                i++;
            }
            maxLen = Math.max(maxLen, j - i + 1);
        }
        return maxLen;
    }
    public static void main(String[] args) {
        String s = "ABAB";
        int k = 2;
        System.out.println(longRepCharReplace(s, k));
    }
}
