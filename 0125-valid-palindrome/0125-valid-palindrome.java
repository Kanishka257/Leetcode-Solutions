class Solution {
    public boolean isPalindrome(String s) {
  s=s.toLowerCase();
  String rev="";
  for(int i=s.length()-1;i>=0;i--)
  {
    char ch =s.charAt(i);
  
  if(Character.isLetterOrDigit(ch))
  {
    rev=rev+ch;
  }
  }
  String original="";
  for(int i=0;i<s.length();i++)
  {
    char ch =s.charAt(i);
  
  if(Character.isLetterOrDigit(ch))
  {
    original=original+ch;
  }
  }
  if(original.equals(rev))
  {
    return true;
  }
  else
  {
    return false;
  }

}
}