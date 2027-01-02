class Solution {
    private boolean isValid(String str) {
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == '(') {
                count++;
            } 
            else {
                count--;
            }
            if (count < 0) {
                return false;
            }
        }
        return count == 0;
    }
    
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