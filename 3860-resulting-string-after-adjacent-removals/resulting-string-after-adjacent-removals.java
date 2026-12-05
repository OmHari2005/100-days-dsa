class Solution {
        public String resultingString(String s) {
                Stack<Character> st = new Stack<>();
                        st.push(s.charAt(0));
                                for (int i = 1; i < s.length(); i++) {
                                            if (st.isEmpty()) {
                                                            st.push(s.charAt(i));
                                                                            continue;
                                                                                        }
                                                                                                    int diff = Math.abs(s.charAt(i) - st.peek());
                                                                                                                diff = Math.min(diff, 26 - diff);
                                                                                                                            if (diff == 1)
                                                                                                                                            st.pop();
                                                                                                                                                        else
                                                                                                                                                                        st.push(s.charAt(i));
                                                                                                                                                                                }
                                                                                                                                                                                        StringBuilder ans = new StringBuilder();

                                                                                                                                                                                                while (!st.isEmpty()) {
                                                                                                                                                                                                            ans.append(st.pop());
                                                                                                                                                                                                                    }

                                                                                                                                                                                                                            return ans.reverse().toString();
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                }
