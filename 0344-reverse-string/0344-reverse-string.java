class Solution {
    public void reverseString(char[] s) {
       int m=0;
        int e=s.length-1;
         while(m<e){
            char t=s[m];
            s[m]=s[e];
            s[e]=t;
            m++;
            e--;
       }
    }
}