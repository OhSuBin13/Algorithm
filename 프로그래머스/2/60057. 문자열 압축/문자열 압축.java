class Solution {
    public int solution(String s) {
        int n = s.length();
        int minLen = n;

        for (int unit = 1; unit <= n / 2; unit++) {
            minLen = Math.min(minLen, compressLength(s, unit));
        }
        return minLen;
    }

    private int compressLength(String s, int unit) {
        int n = s.length();
        int len = 0;

        String prev = s.substring(0, unit);
        int count = 1;

        for (int i = unit; i < n; i += unit) {
            int end = Math.min(i + unit, n);
            String cur = s.substring(i, end);

            if (prev.equals(cur))
                count++;
            else {
                len += prev.length() + (count > 1 ? digitLength(count) : 0);
                prev = cur;
                count = 1;
            }
        }

        len += prev.length() + (count > 1 ? digitLength(count) : 0);

        return len;
    }

    private int digitLength(int count) {
        if (count < 10)
            return 1;
        if (count < 100)
            return 2;
        if (count < 1000)
            return 3;
        return 4;
    }
}