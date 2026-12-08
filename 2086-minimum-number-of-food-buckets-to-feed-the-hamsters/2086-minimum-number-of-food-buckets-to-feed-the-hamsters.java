class Solution {
    public int minimumBuckets(String hamsters) {
        int n= hamsters.length();
        int count=0;
        boolean[] check= new boolean[n];
        for(int i=0;i<n;i++){
            if(hamsters.charAt(i)=='H'){
                if(i>0 && check[i-1]){
                    continue;
                }
                else if(i<n-1 && hamsters.charAt(i+1)=='.'){
                    count++;
                    check[i+1]=true;
                }
                else if(i>0 && hamsters.charAt(i-1)=='.' && check[i-1]==false){
                    count++;
                    check[i-1]=true;
                }
                else {
                return -1;
                }
            } 
        }
        return count;
    }
}