
  class Solution {
    public static boolean search(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return false;
        }
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return true;
            }
            if(nums[left]==nums[mid] && nums[mid]==nums[right]){
                left++;
                right--;
                continue;
            }
            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return false;
    
    }

    public static void main(String[] args) {
        int nums1[] = { 2, 5, 6, 0, 0, 1, 2 };
        int target1 = 0;
        System.out.println(search(nums1, target1));
        int nums2[] = { 2, 5, 6, 0, 0, 1, 2 };
        int target2 = 3;
        System.out.println(search(nums2, target2));
        int nums3[]={1,0,1,1,1};
        int target3=0;
        System.out.println(search(nums3,target3));
    }
}