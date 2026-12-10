class Solution {
    public int missingNumber(int[] nums) {

          int n=nums.length;
        if(n==0) return -1;
        int total =n* (n+1)/2;
        int sum =0;
        for(int x : nums){
            sum+=x;

        }
        return total-sum;

        
    }
}