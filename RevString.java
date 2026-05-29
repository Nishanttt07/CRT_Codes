// User function Template for Java
class RevString {
    String reverseWithSpacesIntact(String S) {
    
        String s="";
        for(int i=S.length()-1;i>=0;i--)
        {
            if(S.charAt(i)!=' ')
            {
                s=s+S.charAt(i);
            }
            
        }
        
        String ans="";
        int ptr=0;
        
        for(int i=0;i<S.length();i++)
        {
            if(S.charAt(i)!=' ')
            {
                ans+=s.charAt(ptr);
                ptr++;
            }
            else
            {
                ans+=' ';
            }
        }
        return ans;
        
        
    }
}