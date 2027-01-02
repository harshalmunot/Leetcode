class Solution {

    public void solve(int idx, int[] arr, int target,
                      List<Integer> ds,
                      List<List<Integer>> ans) {

        // Base case
        if (idx == arr.length) {
            if (target == 0) {
                ans.add(new ArrayList<>(ds));
            }
            return;
        }

        // Pick the element (same index allowed)
        if (arr[idx] <= target) {
            ds.add(arr[idx]);

            solve(idx, arr, target - arr[idx], ds, ans);

            ds.remove(ds.size() - 1);
        }

        // Not pick the element
        solve(idx + 1, arr, target, ds, ans);
    }

    public List<List<Integer>> combinationSum(int[] candidates,
                                               int target) {

        List<List<Integer>> ans = new ArrayList<>();

        solve(0, candidates, target,
              new ArrayList<>(), ans);

        return ans;
    }
}