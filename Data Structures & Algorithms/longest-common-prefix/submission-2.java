class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        int n = strs.length;
        StringBuffer result = new StringBuffer();
        String firstWord = strs[0];
        
        for (int i = 0; i < firstWord.length(); i++) {
            char charFirst = firstWord.charAt(i);
            
            for (int j = 1; j < n; j++) {
                char aChar = strs[j].charAt(i);
                
                if (charFirst != aChar) {
                    return result.toString();
                }
            }

            result.append(charFirst);
        }

        return result.toString();
    }
}