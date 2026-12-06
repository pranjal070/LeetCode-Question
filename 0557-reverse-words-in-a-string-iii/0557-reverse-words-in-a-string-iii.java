class Solution {
    public String reverseWords(String s) {
        String []arr=s.split(" ");
        String ans="";

        for(int i=0;i<arr.length;i++){
            String rev="";
            for(int j=arr[i].length()-1;j>=0;j--){
                rev=rev+arr[i].charAt(j);

            }
            ans=ans+rev;
            if(i<arr.length-1){
                ans=ans+" ";
            }


        }
        return ans;

        
    }
}