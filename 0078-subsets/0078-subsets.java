class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();

        for(int i=0; i<(1 << nums.length); i++) {
            List<Integer> curr = new ArrayList<>();

            for(int j=0; j<nums.length; j++) {
                if((i & (1 << j)) != 0) curr.add(nums[j]);
            }
            res.add(curr);
        }
        return res;
    }
}