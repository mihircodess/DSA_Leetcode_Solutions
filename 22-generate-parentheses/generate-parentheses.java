class Solution {
    private boolean isValid(String str) {
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == '(') {
                stack.push(ch);
            } 
            else {
                if (stack.isEmpty()) {
                    return false;
                }
                stack.pop();
            }
        }

        return stack.isEmpty();
    }
    
    // private boolean isValid(String str) {
    //     Stack<Character> stack = new Stack<>();

    //     for (int i = 0; i < str.length(); i++) {
    //         char ch = str.charAt(i);

    //         if (ch == '(') {
    //             stack.push(ch);
    //         } 
    //         else {
    //             // Closing bracket with no matching opening bracket
    //             if (stack.isEmpty()) {
    //                 return false;
    //             }
    //             stack.pop();
    //         }
    //     }

        // Valid only if every opening bracket was matched and popped
    //        return stack.isEmpty();
    //    }
    
    private void solve(StringBuilder curr, int n, List result) {
        if(curr.length() == 2*n) {
            if( isValid( curr.toString() ) ) {
                result.add(curr.toString());
            }
            return;
        }

        // Do: add '('
        curr.append('(');
        // Explore
        solve(curr, n, result);
        // Undo
        curr.deleteCharAt(curr.length() - 1);

        // Do: add ')'
        curr.append(')');
        // Explore
        solve(curr, n, result);
        // Undo
        curr.deleteCharAt(curr.length() - 1);
    }

    public List<String> generateParenthesis(int n) {
        List result = new ArrayList<>();
        StringBuilder curr = new StringBuilder();
        solve(curr, n, result);
        return result;
    }
}