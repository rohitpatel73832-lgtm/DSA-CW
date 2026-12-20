class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;

        int zero = 0;
        int one = 0;
        int two = 0;

        for(int i = 0; i < n; i++){
            if(nums[i] == 0) zero++;
            if(nums[i] == 1) one++;
            if(nums[i] == 2) two++;
        }

        int i = 0;
        while(i < zero){
            nums[i] = 0;
            i++;
        }

        int k = zero;
        while(k < zero + one){
            nums[k] = 1;
            k++;
        }

        int j = zero + one;
        while(j < n){
            nums[j] = 2;
            j++;
        }
    }
}