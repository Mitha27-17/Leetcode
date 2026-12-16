import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s == null || words == null || words.length == 0) {
            return result;
        }

        int sLen = s.length();
        int wordCount = words.length;
        int wordLen = words[0].length();
        int totalLen = wordCount * wordLen;

        if (sLen < totalLen || wordLen == 0) {
            return result;
        }

        Map<String, Integer> targetFreq = new HashMap<>(wordCount * 2);
        for (int i = 0; i < wordCount; i++) {
            targetFreq.merge(words[i], 1, Integer::sum);
        }

        Map<String, Integer> windowFreq = new HashMap<>(wordCount * 2);

        for (int offset = 0; offset < wordLen; offset++) {
            windowFreq.clear();
            int left = offset;
            int right = offset;
            int matched = 0;

            while (right + wordLen <= sLen) {
                String word = s.substring(right, right + wordLen);
                right += wordLen;

                Integer expected = targetFreq.get(word);
                if (expected == null) {
                    // Invalid word breaks continuity; jump window past it
                    windowFreq.clear();
                    matched = 0;
                    left = right;
                } else {
                    int seen = windowFreq.getOrDefault(word, 0) + 1;
                    windowFreq.put(word, seen);
                    matched++;

                    // Shrink from left while this word exceeds its allowed frequency
                    while (seen > expected) {
                        String drop = s.substring(left, left + wordLen);
                        left += wordLen;
                        int dropCount = windowFreq.get(drop) - 1;
                        if (dropCount == 0) {
                            windowFreq.remove(drop);
                        } else {
                            windowFreq.put(drop, dropCount);
                        }
                        matched--;
                        if (drop.equals(word)) {
                            seen = dropCount;
                        }
                    }

                    if (matched == wordCount) {
                        result.add(left);

                        // Advance left by one word to look for the next match
                        String drop = s.substring(left, left + wordLen);
                        left += wordLen;
                        int dropCount = windowFreq.get(drop) - 1;
                        if (dropCount == 0) {
                            windowFreq.remove(drop);
                        } else {
                            windowFreq.put(drop, dropCount);
                        }
                        matched--;
                    }
                }
            }
        }

        return result;
    }
}