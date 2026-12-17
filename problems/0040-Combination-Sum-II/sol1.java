// ==========================================================
// 40. Combination Sum II
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 5 ms (Beats 100%)
// Memory     : 44.8 MB (Beats 48%)
// Link       : https://leetcode.com/problems/combination-sum-ii/
// ==========================================================

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        int total = 0;
        int index = 0;
        backtrack(ans,curr,total,index,candidates,target);
        return ans;
    }
    void backtrack(List<List<Integer>> ans, List<Integer> curr, int total, int index, int[] candidates, int target) {
        if (total==target) {
            ans.add(new ArrayList(curr));
            return;
        }
        for (int i = index;i<candidates.length;i++) {
            if (i>index && candidates[i]==candidates[i-1]) {
                continue;
            }
            if (total+candidates[i]>target) {
                break;
            }
            curr.add(candidates[i]);
            backtrack(ans,curr,total+candidates[i],i+1,candidates,target);
            curr.remove(curr.size()-1);

        }
    }
}