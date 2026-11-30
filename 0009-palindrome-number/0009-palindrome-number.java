class Solution {
    public boolean isPalindrome(int x) {
      int og=x;  
      int rev = 0;
      while(x>0){
        int digit = x%10;
        rev = rev * 10 + digit;
        x = x/10;
      }
      if(og==rev){
        return true;
      }
      return false;
    }

}