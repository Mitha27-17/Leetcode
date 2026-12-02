import java.util.List;

class Solution {
    private int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 1: Union all connected swap indices using primitive array DSU
        for (int i = 0; i < pairs.size(); i++) {
            List<Integer> pair = pairs.get(i);
            union(pair.get(0), pair.get(1));
        }

        // Step 2: Count component sizes and map each node to its root
        int[] root = new int[n];
        int[] compSize = new int[n];
        for (int i = 0; i < n; i++) {
            int r = find(i);
            root[i] = r;
            compSize[r]++;
        }

        // Step 3: Build flat CSR-style index offsets per root to avoid nested lists/maps
        int[] offsets = new int[n + 1];
        for (int i = 0; i < n; i++) {
            offsets[i + 1] = offsets[i] + compSize[i];
        }

        int[] writePos = new int[n];
        System.arraycopy(offsets, 0, writePos, 0, n);

        int[] compIndices = new int[n];
        for (int i = 0; i < n; i++) {
            int r = root[i];
            compIndices[writePos[r]++] = i;
        }

        // Step 4: Sort characters within each component using a primitive frequency table
        char[] result = new char[n];
        int[] freq = new int[26];

        for (int r = 0; r < n; r++) {
            int start = offsets[r];
            int end = offsets[r + 1];
            if (start == end) {
                continue;
            }

            for (int k = start; k < end; k++) {
                freq[s.charAt(compIndices[k]) - 'a']++;
            }

            int pos = start;
            for (int c = 0; c < 26; c++) {
                int count = freq[c];
                char ch = (char) ('a' + c);
                while (count-- > 0) {
                    result[compIndices[pos++]] = ch;
                }
                freq[c] = 0;
            }
        }

        return new String(result);
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra != rb) {
            parent[rb] = ra;
        }
    }
}