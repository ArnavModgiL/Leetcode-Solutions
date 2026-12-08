class Solution {
    public int[] getConcatenation(int[] nums) {
        
        List<Integer> ans = new ArrayList<>();

        for(int x : nums){
            ans.add(x);
        }

        for(int x : nums){
            ans.add(x);
        }

        return ans.stream().mapToInt(Integer::intValue).toArray();
    }


}