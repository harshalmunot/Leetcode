class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();

        solve(s, 0, "", ans);

        return ans;
    }

    public void solve(String s, int index, String curr,
                      List<String> ans) {

        // Base case
        if (index == s.length()) {
            ans.add(curr);
            return;
        }

        char ch = s.charAt(index);

        // If digit, only one choice
        if (Character.isDigit(ch)) {
            solve(s, index + 1, curr + ch, ans);
        }

        // If letter, two choices
        else {
            solve(s, index + 1, curr + Character.toLowerCase(ch), ans);

            solve(s, index + 1, curr + Character.toUpperCase(ch), ans);
        }
    }
}