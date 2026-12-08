class Solution {
    public String largestOddNumber(String num) {
        int idx = -1;
        for(int i=0;i < num.length();i++){
           int ch = num.charAt(i) - '0';
            if(ch % 2 == 1){
                
                idx = i;
            }
        }
        return idx == -1 ? "" : num.substring(0 , idx + 1);
        
    }
}