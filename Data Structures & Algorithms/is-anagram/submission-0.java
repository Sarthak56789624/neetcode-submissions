class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        char[] chars=s.toCharArray();
        Arrays.sort(chars);
        String sorted=new String(chars);
        char[] chars1=t.toCharArray();
        Arrays.sort(chars1);
        String sorted1=new String(chars1);
        return sorted.equals(sorted1);
       

    }
}
