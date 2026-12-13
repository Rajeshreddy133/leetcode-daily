class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length()-1;i=i+2){
           char ch=s.charAt(i);
           sb.append(ch);
            int k=s.charAt(i+1)-'0';
            for(int j=0;j<k;j++){
                ch++;
            }
            sb.append(ch);
        }
        if(s.length()%2==1){
            sb.append(s.charAt(s.length()-1));
        }
        return sb.toString();
    }
}