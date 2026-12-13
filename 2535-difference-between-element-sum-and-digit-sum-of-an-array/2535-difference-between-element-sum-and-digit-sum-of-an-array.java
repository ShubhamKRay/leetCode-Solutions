class Solution {
    public int differenceOfSum(int[] nums) {
        int elementSum = 0, digitSum = 0;
        for(int i=0; i<nums.length; i++){
            elementSum = elementSum + nums[i];

            int n = nums[i];
            while(n>0){
                int rem = n%10;
                digitSum = digitSum + rem;
                n = n/10;
            }
        }
        return Math.abs(elementSum - digitSum);
    }
}