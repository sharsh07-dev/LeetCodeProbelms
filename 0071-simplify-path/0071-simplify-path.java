import java.util.Stack;

class Solution {
    public String simplifyPath(String path) {
        Stack<String> st = new Stack<>();

        String[] arr = path.split("/");

        for (int i = 0; i < arr.length; i++) {
            String s = arr[i];

            if (s.equals("") || s.equals(".")) {
                continue;
            }

            if (s.equals("..")) {
                if (!st.isEmpty()) {
                    st.pop();
                }
            } 
            else {
                st.push(s);
            }
        }

        StringBuilder result = new StringBuilder();

        for (String s : st) {
            result.append("/");
            result.append(s);
        }

        if (result.length() == 0) {
            return "/";
        }

        return result.toString();
    }
}