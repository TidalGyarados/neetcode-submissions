class Solution {
    public int splitArray(int[] nums, int k) {
        int left = 0;
        int right = 0;
        for(int num: nums) {
            left = Math.max(left, num);
            right += num;
        }

        while(left < right) {
            int mid = left + (right-left)/2;
            if (split(nums,mid) <= k) {
                right = mid;
            } else {
                left = mid+1;
            }
        }
        return left;
    }

    private int split(int[] nums, int sum) {
        int count = 0;
        int tempSum = 0;
        for(int num: nums) {
            if (tempSum + num <= sum) {
                tempSum += num;
            } else {
                count++;
                tempSum = num;
            }
        }
        if (tempSum > 0) {
            count++;
        }
        return count;
    }
}