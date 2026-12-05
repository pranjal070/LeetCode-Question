
class Solution {
    public String reorderSpaces(String text) {
        int count = 0;
        for(int i = 0; i < text.length(); i++) {
            if(text.charAt(i) == ' ') {
                count++;
            }
        }
        String[] words = text.trim().split("\\s+");
        int n = words.length;
        if(n == 1) {
            return words[0] + " ".repeat(count);
        }
        int gap = n - 1;
        int each = count / gap;
        int extra = count % gap;

        String ans = "";
        for(int i = 0; i < n; i++) {

            ans = ans + words[i];

            if(i < gap) {
                ans = ans + " ".repeat(each);
            }
        }
        ans = ans + " ".repeat(extra);
        return ans;
    }
}
