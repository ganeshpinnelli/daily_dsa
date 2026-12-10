class Solution {
    public void rotate(int[] nums, int k) {
        if(nums.length==0){
            return;
        }
         k=k%nums.length;
           int f=0;
       int d=nums.length-1;
       while(f<d){
        int temp =nums[f];
        nums[f]=nums[d];
        nums[d]=temp;
        f++;
        d--;
       }

       int i=0;
       int j=k-1;
       while(i<j){
        int temp =nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
        i++;
        j--;
       }
       int l=nums.length-1;
       
        while(k<l){
        int temp =nums[k];
        nums[k]=nums[l];
        nums[l]=temp;
        k++;
        l--;
       }
      
        
        
    }
}