class Solution {
    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        StringBuilder result = new StringBuilder();

        int n = s.length();
        int diff = 2 * numRows - 2;

        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j + i < n; j += diff) {
                result.append(s.charAt(j + i));

                int k = j + diff - i;

                if (i != 0 && i != numRows - 1 && k < n) {
                    result.append(s.charAt(k));
                }
            }
        }

        return result.toString();
    }
}