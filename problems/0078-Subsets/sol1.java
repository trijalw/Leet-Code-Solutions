// ==========================================================
// 78. Subsets
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 99%)
// Memory     : 43.8 MB (Beats 18%)
// Link       : https://leetcode.com/problems/subsets/
// ==========================================================

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> current = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        backtrack(current,arr,0,nums);
        return current;
    }
    public void backtrack(List<List<Integer>> current,List<Integer>arr,int index,int[] nums) {
        if (index == nums.length) {
            current.add(new ArrayList(arr));
            return;
        }
        arr.add(nums[index]);
        backtrack(current,arr,index+1,nums);
        arr.remove(arr.size()-1);
        backtrack(current,arr,index+1,nums);
    }
}