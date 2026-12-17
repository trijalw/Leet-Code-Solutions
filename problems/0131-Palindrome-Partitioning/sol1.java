// ==========================================================
// 131. Palindrome Partitioning
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 11 ms (Beats 12%)
// Memory     : 64.4 MB (Beats 90%)
// Link       : https://leetcode.com/problems/palindrome-partitioning/
// ==========================================================

class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        int start = 0;
        backtrack(ans,new ArrayList(),start,s);
        return ans;
    }
    void backtrack(List<List<String>> ans , List<String> current, int start, String s ) {
        if (start==s.length()) {
            ans.add(new ArrayList(current));
            return;
        }
        for (int end = start;end<s.length();end++) {
            if(isPalindrome(s,start,end)){
                current.add(s.substring(start,end+1));
                backtrack(ans,current,end+1,s);
                current.remove(current.size()-1);
            }
        }
    }
    boolean isPalindrome(String s,int start,int end) {
        while (start<end) {
            if (s.charAt(start)!=s.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}