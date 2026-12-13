class Solution {
    public int majorityElement(int[] nums) {

        Arrays.sort(nums);

        int count = 0;
        int x = nums[nums.length/2];

        for(int num : nums){
            if(num == x){
                count++;
            }
        }

        if(count > nums.length / 2){
            return x;
        }
        return -1;
    }
}