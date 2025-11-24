// Given an integer x, return true if x is a palindrome, and false otherwise.

class PalindromeNumber {
    public boolean isPalindrome(int x) {
        int orig=x;
        int rev=0;
        while(x>0){
            int rem=x%10;
            rev=rev*10+rem;
              x=x/10;
            
        }
      
        return orig==rev;
        
    }
}
