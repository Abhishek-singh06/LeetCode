class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        backtrack(ans, n, new StringBuilder(), 0, 0);
        return ans;
    }

    void backtrack(List<String> ans, int n, StringBuilder temp, int left, int right) {
        if (left == right && left == n) {
            ans.add(temp.toString());
            return;
        }
       
            if (left <n) {
                temp.append("(");
                backtrack(ans, n, temp, left + 1, right);
                temp.deleteCharAt(temp.length()-1);
            } 
             if(left>right ){
                temp.append(")");
                backtrack(ans, n, temp, left, right + 1);
                temp.deleteCharAt(temp.length()-1);
            }
        

    }
}