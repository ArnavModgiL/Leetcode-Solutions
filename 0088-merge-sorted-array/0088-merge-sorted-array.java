class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        List<Integer> ans = new ArrayList<>();

        for(int i = 0; i < m; i++){
            ans.add(nums1[i]);
        }

        for(int i = 0; i < n; i++){
            ans.add(nums2[i]);
        }

        Collections.sort(ans); // (smallest to largest) mein sort karta hai.

        for(int i = 0; i < m + n; i++){
            nums1[i] = ans.get(i); // ArrayList ans ke index i par jo sorted element hai, use nums1 ke same index par copy kar do, taaki final sorted array nums1 mein store ho jaaye.
        }
        
    }
}