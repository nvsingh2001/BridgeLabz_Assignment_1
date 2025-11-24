/*Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string "".*/

class LongestCommonPrefix {
    public String longestCommonPrefix(String[] strs) {
        StringBuffer prefix = new StringBuffer(strs[0]);
        for(int i = 1; i < strs.length; i++){
            while(!(strs[i].startsWith(prefix.toString()))){
                prefix.delete(prefix.length() - 1, prefix.length());
                if(prefix.isEmpty()) return "";
            }
        }
        return prefix.toString();
    }
}
