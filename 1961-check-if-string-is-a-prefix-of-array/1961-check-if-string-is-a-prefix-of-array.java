class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        int targetLen = s.length();

        for (String word : words) {
            sb.append(word);

            // Exceeded target length; no prefix of words can form s
            if (sb.length() > targetLen) {
                return false;
            }

            // Exact length match; check equality
            if (sb.length() == targetLen) {
                return sb.toString().equals(s);
            }
        }

        // Ran out of words before reaching s.length()
        return false;
    }
}