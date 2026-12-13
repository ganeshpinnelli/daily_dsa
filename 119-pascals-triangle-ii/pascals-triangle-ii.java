class Solution {
    public List<Integer> getRow(int rowIndex) {
        int n =rowIndex+1;
        List<Integer> l =new ArrayList<>();
        long ans =1;
        l.add(1);
        for(long i=1;i<n;i++){
            ans=ans*(n-i);
            ans=ans/i;
             l.add((int) ans);
        }
        return l;

        
    }
}