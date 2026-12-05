
class Solution {
    public String resultingString(String s) {

        StringBuilder st = new StringBuilder();

        for (char c : s.toCharArray()) {

            if (st.length() > 0 &&
                (Math.abs(st.charAt(st.length() - 1) - c) == 1 ||
                 Math.abs(st.charAt(st.length() - 1) - c) == 25)) {

                st.deleteCharAt(st.length() - 1);

            } else {
                st.append(c);
            }
        }

        return st.toString();
    }
}
