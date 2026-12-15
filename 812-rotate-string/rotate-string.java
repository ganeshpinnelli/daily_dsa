class Solution {
    public boolean rotateString(String s, String goal) {
      StringBuilder sb = new StringBuilder(s);
      if(s.length()!=goal.length()){
        return false;
      }
      for(int i=0;i<s.length();i++){
        sb.append(sb.charAt(0));
        sb.deleteCharAt(0);
      
      if(sb.toString().equals(goal)){
        return true;
      }
      }
      return false;
        
    }
}