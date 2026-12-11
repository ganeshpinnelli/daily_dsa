class Solution {
    public int[] rearrangeArray(int[] nums) {
                int[] p=new int[nums.length/2];
         int[] n=new int[nums.length/2];
        int i=0;
        int j=0;
        for(int x:nums){
            if(x>0){
                p[i]=x;
                i++;
            }
            else{
                n[j]=x;
                j++;


            }
            
            
        }
        int u=0;
            int v=0;
        for(int k=0;k<nums.length;k++){
            
            if(k%2==0 ){
                nums[k]=p[u];
                u++;
            }
            else{
                nums[k]=n[v];
                v++;
            }

        }
        return nums;
        
    }
}