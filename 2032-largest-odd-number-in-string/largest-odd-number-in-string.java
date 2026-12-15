class Solution {
    public String largestOddNumber(String num) {
        int i =0;
        int j=num.length()-1;
        
        while(j>=0){
            
            if((num.charAt(j)-'0') % 2!=0){
                while(i<=j &&num.charAt(i)=='0'){
                    i++;
                }

                
                return num.substring(i,j+1);
                
            }
            j--;
        }
        return "";
    }
}