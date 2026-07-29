import java.math.BigInteger;

class Solution {
    public String smallestPalindrome(String s, int k) {
        int n = s.length();
        int[] count = new int[26];
        for (char ch : s.toCharArray()) count[ch - 'a']++;

        int halfLen = n / 2;
        boolean hasMid = (n % 2 == 1);
        char midChar = 0;
        int[] halfCnt = new int[26];
        for (int c = 0; c < 26; c++) {
            if (count[c] % 2 == 1) midChar = (char) ('a' + c);
            halfCnt[c] = count[c] / 2;
        }

        BigInteger[] fact = new BigInteger[halfLen + 1];
        fact[0] = BigInteger.ONE;
        for (int i = 1; i <= halfLen; i++) fact[i] = fact[i - 1].multiply(BigInteger.valueOf(i));

        BigInteger total = fact[halfLen];
        for (int c = 0; c < 26; c++) {
            if (halfCnt[c] > 1) total = total.divide(fact[halfCnt[c]]);
        }

        if (total.compareTo(BigInteger.valueOf(k)) < 0) return "";

        StringBuilder half = new StringBuilder();
        int[] remaining = halfCnt.clone();
        int remainingLen = halfLen;
        BigInteger pCurrent = total;
        long kk = k;

        for (int pos = 0; pos < halfLen; pos++) {
            for (int c = 0; c < 26; c++) {
                if (remaining[c] == 0) continue;
                BigInteger cnt = pCurrent.multiply(BigInteger.valueOf(remaining[c]))
                                          .divide(BigInteger.valueOf(remainingLen));
                if (cnt.compareTo(BigInteger.valueOf(kk)) >= 0) {
                    half.append((char) ('a' + c));
                    remaining[c]--;
                    remainingLen--;
                    pCurrent = cnt;
                    break;
                } else {
                    kk -= cnt.longValueExact();
                }
            }
        }

        StringBuilder result = new StringBuilder();
        result.append(half);
        if (hasMid) result.append(midChar);
        result.append(half.reverse());
        return result.toString();
    }
}
