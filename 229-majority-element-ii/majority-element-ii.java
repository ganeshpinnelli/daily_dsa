class Solution {
    public List<Integer> majorityElement(int[] nums) {
         int count=0;
        
        HashMap<Integer,Integer> map = new HashMap<>();
        List<Integer> l =new ArrayList<>();
        int n = nums.length;
        if(n==0){
            return l;
        }
        for(int x : nums){
            if(map.containsKey(x)){
                map.put(x,map.getOrDefault(x,0)+1);
              

            }
            else{
                map.put(x,1);
            }
        }
        for(int k :map.keySet()){
            if(map.get(k)>n/3){
                l.add(k);
            }
        }
        return l;
        
    }
}