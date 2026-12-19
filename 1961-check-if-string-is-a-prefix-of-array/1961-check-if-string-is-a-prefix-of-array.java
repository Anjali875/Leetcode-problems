class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb= new StringBuilder();
        int n= words.length;
        for(int i=0;i<n;i++){
            sb.append(words[i]);
            if(sb.length()==s.length()){
                return sb.toString().equals(s);
            } else if(sb.length()>s.length()){
                return false;
            }
        }
        return false;
    }
}