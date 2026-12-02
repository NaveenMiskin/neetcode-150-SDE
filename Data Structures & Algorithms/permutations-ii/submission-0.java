class Solution {
    void swap(int i, int j, int[] nums) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    void solve(int idx, int[] nums, List<Integer> ds, List<List<Integer>> ans) {
        if(idx == nums.length) {
            ds.clear();
            for(int num : nums) {
                ds.add(num);
            }
            ans.add(new ArrayList<>(ds));
            ds.clear();
            return ;
        }
        Set<Integer> hs = new HashSet<>();
        for(int i = idx; i < nums.length; i++) {
            if(hs.contains(nums[i])) {
                continue;
            }

            hs.add(nums[i]);
            swap(i, idx, nums);
            solve(idx + 1, nums, ds, ans);
            swap(i, idx, nums);
        }
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(0, nums, new ArrayList<>(), ans);
        return ans;
    }
}