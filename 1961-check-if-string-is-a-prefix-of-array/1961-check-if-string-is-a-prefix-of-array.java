class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int sLen = s.length();
        int pos = 0;

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            int wLen = word.length();

            if (pos + wLen > sLen) {
                return false;
            }

            for (int j = 0; j < wLen; j++) {
                if (s.charAt(pos + j) != word.charAt(j)) {
                    return false;
                }
            }

            pos += wLen;
            if (pos == sLen) {
                return true;
            }
        }

        return false;
    }
}