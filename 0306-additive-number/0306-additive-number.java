
class Solution {
    public boolean isAdditiveNumber(String num) {
        int n = num.length();

        for (int i = 1; i <= n / 2; i++) {
            for (int j = i + 1; j < n; j++) {

                String a = num.substring(0, i);
                String b = num.substring(i, j);
                if (a.length() > 1 && a.charAt(0) == '0')
                    break;
                if (b.length() > 1 && b.charAt(0) == '0')
                    break;
                int k = j;
                boolean valid = true;
                while (k < n) {
                    String sum = new java.math.BigInteger(a)
                        .add(new java.math.BigInteger(b))
                        .toString();
                    if (!num.startsWith(sum, k)) {
                        valid = false;
                        break;
                    }
                    k += sum.length();
                    a = b;
                    b = sum;
                }
                if (valid && k == n)
                    return true;
            }
        }
        return false;
    }
}
