class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb=new StringBuilder();
        int start1=0;
        int start2=0;
        int length=Math.max(word1.length(),word2.length());
        for(int i=0;i<length;i++){
            if(start1>=0 && start1<word1.length()){
                sb.append(word1.charAt(start1));
                start1++;
            }
            if(start2>=0 && start2<word2.length()){
                sb.append(word2.charAt(start2));
                start2++;
            }
        }
        return sb.toString();
        
    }
}