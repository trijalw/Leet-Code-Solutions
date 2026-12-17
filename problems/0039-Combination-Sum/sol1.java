// ==========================================================
// 39. Combination Sum
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 3 ms (Beats 54%)
// Memory     : 45.1 MB (Beats 78%)
// Link       : https://leetcode.com/problems/combination-sum/
// ==========================================================

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        int total = 0;
        int index = 0;
        backtrack(index,ans,target,current,candidates,total);
        return ans;
    }
    void backtrack(int index,List<List<Integer>> ans,int target,List<Integer> current,int[] candidates,int total) {
        if (total==target) {
            ans.add(new ArrayList(current));
            return;
        }
        if (index>candidates.length-1 || total>target) {
            return;
        }
        current.add(candidates[index]);
        backtrack(index,ans,target,current,candidates,total+candidates[index]);
        current.remove(current.size()-1);
        backtrack(index+1,ans,target,current,candidates,total);
    }
}