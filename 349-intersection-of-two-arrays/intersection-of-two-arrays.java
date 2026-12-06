import java.util.*;

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        boolean[] seenInNums1 = new boolean[1001];
        boolean[] added = new boolean[1001];
        List<Integer> result = new ArrayList<>();
        for (int num : nums1) {
            seenInNums1[num] = true;
        }
        for (int num : nums2) {
            if (seenInNums1[num] && !added[num]) {
                added[num] = true;
                result.add(num);
            }
        }
        int[] ans = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }
        return ans;
    }
}