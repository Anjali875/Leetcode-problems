class Solution {
    public String replaceDigits(String s) {
        char[] arr= s.toCharArray();
        int n= arr.length;
        for(int i=1;i<n;i=i+2){
            int x= arr[i] - '0'; 
            arr[i]= (char) (arr[i-1]+x);
        }
        String result = new String(arr);
        return result;
    }
}