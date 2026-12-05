
class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (st.length() > 0) {
                char top = st.charAt(st.length() - 1);

                if (Math.abs(top - c) == 1 || Math.abs(top - c) == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }

            st.append(c);
        }

        return st.toString();
    }
}
